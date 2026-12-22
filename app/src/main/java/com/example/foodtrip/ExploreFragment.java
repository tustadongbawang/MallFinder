package com.example.foodtrip;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

public class ExploreFragment extends Fragment {
    private RecyclerView recycler;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle state) {
        recycler = new RecyclerView(requireContext());
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        return recycler;
    }

    @Override
    public void onResume() {
        super.onResume();
        JsonArrayRequest request = new JsonArrayRequest(Api.URL,
                spots -> recycler.setAdapter(new SpotAdapter(spots)),
                error -> {
                    if (isAdded()) Toast.makeText(requireContext(),
                            "Could not load spots", Toast.LENGTH_LONG).show();
                });
        Volley.newRequestQueue(requireContext()).add(request);
    }
}
