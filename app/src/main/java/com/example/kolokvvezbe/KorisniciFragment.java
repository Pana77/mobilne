package com.example.kolokvvezbe;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class KorisniciFragment extends Fragment {

    public KorisniciFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_korisnici, container, false);

        boolean korisniciZuti = requireContext()
                .getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                .getBoolean("korisnici_zuti", false);

        if (korisniciZuti) {
            view.findViewById(R.id.korisnici_root)
                    .setBackgroundColor(Color.YELLOW);
        }

        return view;
    }
}