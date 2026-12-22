package com.example.foodtrip;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import org.json.JSONException;
import org.json.JSONObject;

// Add tab (POST) when opened without arguments, Edit screen (PUT) when given a "spot"
public class FormFragment extends Fragment {
    private EditText name, town, category, description, fee, image;
    private JSONObject editing;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle state) {
        View view = inflater.inflate(R.layout.fragment_form, parent, false);
        name = view.findViewById(R.id.inputName);
        town = view.findViewById(R.id.inputTown);
        category = view.findViewById(R.id.inputCategory);
        description = view.findViewById(R.id.inputDescription);
        fee = view.findViewById(R.id.inputFee);
        image = view.findViewById(R.id.inputImage);
        Button save = view.findViewById(R.id.saveButton);

        Bundle args = getArguments();
        if (args != null && args.containsKey("spot")) {
            try {
                editing = new JSONObject(args.getString("spot"));
                name.setText(editing.optString("name"));
                town.setText(editing.optString("town"));
                category.setText(editing.optString("category"));
                description.setText(editing.optString("description"));
                fee.setText(String.valueOf(editing.optDouble("price")));
                image.setText(editing.optString("image_url"));
                save.setText("Update");
            } catch (JSONException e) {
                editing = null;
            }
        }
        save.setOnClickListener(v -> save());
        return view;
    }

    private void save() {
        if (isEmpty(name)) { name.setError("Required"); return; }
        if (isEmpty(town)) { town.setError("Required"); return; }
        if (isEmpty(category)) { category.setError("Required"); return; }

        JSONObject body = new JSONObject();
        try {
            body.put("name", name.getText().toString().trim());
            body.put("town", town.getText().toString().trim());
            body.put("category", category.getText().toString().trim());
            body.put("description", description.getText().toString().trim());
            body.put("price", fee.getText().toString().isEmpty() ? 0
                    : Double.parseDouble(fee.getText().toString()));
            body.put("image_url", image.getText().toString().trim());
        } catch (JSONException | NumberFormatException e) {
            Toast.makeText(requireContext(), "Please check your inputs", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isEdit = editing != null;
        int method = isEdit ? Request.Method.PUT : Request.Method.POST;
        String url = isEdit ? Api.URL + "/" + editing.optInt("id") : Api.URL;

        JsonObjectRequest request = new JsonObjectRequest(method, url, body,
                response -> {
                    if (!isAdded()) return;
                    Toast.makeText(requireContext(),
                            isEdit ? "Updated" : "Added", Toast.LENGTH_SHORT).show();
                    if (isEdit) {
                        requireActivity().finish();
                    } else {
                        for (EditText field : new EditText[]{name, town, category, description, fee, image})
                            field.setText("");
                        BottomNavigationView nav = requireActivity().findViewById(R.id.bottomNav);
                        nav.setSelectedItemId(R.id.nav_explore);
                    }
                },
                error -> {
                    if (isAdded()) Toast.makeText(requireContext(),
                            "Could not save. Check your connection and inputs.",
                            Toast.LENGTH_LONG).show();
                });
        Volley.newRequestQueue(requireContext()).add(request);
    }

    private boolean isEmpty(EditText field) {
        return field.getText().toString().trim().isEmpty();
    }
}
