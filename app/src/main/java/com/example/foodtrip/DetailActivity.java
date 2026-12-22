package com.example.foodtrip;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import org.json.JSONException;
import org.json.JSONObject;

public class DetailActivity extends AppCompatActivity {
    private JSONObject spot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        try {
            spot = new JSONObject(getIntent().getStringExtra("spot"));
        } catch (JSONException e) {
            Toast.makeText(this, "Could not open item", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        bind();

        findViewById(R.id.mapButton).setOnClickListener(v -> {
            String query = spot.optString("name") + ", " + spot.optString("town");
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=" + Uri.encode(query)));
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No map app found", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.editButton).setOnClickListener(v -> {
            Intent intent = new Intent(this, FormActivity.class);
            intent.putExtra("spot", spot.toString());
            startActivity(intent);
        });

        findViewById(R.id.deleteButton).setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Delete")
                        .setMessage("Delete " + spot.optString("name") + "?")
                        .setPositiveButton("Delete", (d, w) -> deleteSpot())
                        .setNegativeButton("Cancel", null)
                        .show());
    }

    // Refresh after coming back from the edit screen
    @Override
    protected void onResume() {
        super.onResume();
        if (spot == null) return;
        JsonObjectRequest request = new JsonObjectRequest(
                Api.URL + "/" + spot.optInt("id"), null,
                response -> {
                    if (isFinishing() || isDestroyed()) return;
                    spot = response;
                    bind();
                },
                error -> Toast.makeText(this, "Could not refresh", Toast.LENGTH_SHORT).show());
        Volley.newRequestQueue(this).add(request);
    }

    private void bind() {
        ((TextView) findViewById(R.id.name)).setText(spot.optString("name"));
        ((TextView) findViewById(R.id.info)).setText(spot.optString("town") + " • "
                + spot.optString("category") + "\nParking fee: ₱" + spot.optDouble("price")
                + "\n\n" + spot.optString("description"));
        Glide.with(this).load(spot.optString("image_url"))
                .error(android.R.drawable.ic_menu_gallery)
                .into((ImageView) findViewById(R.id.image));
    }

    private void deleteSpot() {
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.DELETE,
                Api.URL + "/" + spot.optInt("id"), null,
                response -> {
                    Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                    finish();
                },
                error -> Toast.makeText(this, "Could not delete", Toast.LENGTH_LONG).show());
        Volley.newRequestQueue(this).add(request);
    }
}
