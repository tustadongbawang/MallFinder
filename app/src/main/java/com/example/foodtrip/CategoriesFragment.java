package com.example.foodtrip;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class CategoriesFragment extends Fragment {
    private final String[] categories = {"Supermall", "Community Mall", "Department Store", "Outlet"};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle state) {
        ListView list = new ListView(requireContext());
        list.setAdapter(new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, categories));
        list.setOnItemClickListener((p, v, position, id) -> {
            switch (position) {
                case 0: openMap("supermall near me"); break;
                case 1: openMap("community mall near me"); break;
                case 2: openMap("department store near me"); break;
                case 3: openMap("outlet store near me"); break;
            }
        });
        return list;
    }

    private void openMap(String query) {
        Intent intent = new Intent(Intent.ACTION_VIEW,
                Uri.parse("geo:0,0?q=" + Uri.encode(query)));
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(requireContext(), "No map app found", Toast.LENGTH_SHORT).show();
        }
    }
}
