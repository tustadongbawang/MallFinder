package com.example.foodtrip;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import org.json.JSONArray;
import org.json.JSONObject;

public class SpotAdapter extends RecyclerView.Adapter<SpotAdapter.Holder> {
    private final JSONArray spots;

    public SpotAdapter(JSONArray spots) {
        this.spots = spots;
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView text;

        Holder(View view) {
            super(view);
            image = view.findViewById(R.id.image);
            text = view.findViewById(R.id.text);
        }
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int type) {
        return new Holder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_spot, parent, false));
    }

    @Override
    public void onBindViewHolder(Holder holder, int position) {
        JSONObject spot = spots.optJSONObject(position);
        holder.text.setText(spot.optString("name") + "\n" + spot.optString("town")
                + " • " + spot.optString("category"));
        Glide.with(holder.image)
                .load(spot.optString("image_url"))
                .error(android.R.drawable.ic_menu_gallery)
                .into(holder.image);
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetailActivity.class);
            intent.putExtra("spot", spot.toString());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return spots.length();
    }
}
