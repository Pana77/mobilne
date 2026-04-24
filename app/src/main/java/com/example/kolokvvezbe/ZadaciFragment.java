package com.example.kolokvvezbe;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TimePicker;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ZadaciFragment extends Fragment {

    private RecyclerView recyclerView;
    private FloatingActionButton fabDodaj;
    private ZadatakAdapter adapter;
    private ZadatakReceiver receiver;
    private List<Zadatak> listaZadataka;

    public ZadaciFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_zadaci, container, false);

        initializeComponents(view);
        setupRecyclerView();
        setupFabClickListener();
        setReceiver();

        return view;
    }

    private void initializeComponents(View view) {
        recyclerView = view.findViewById(R.id.recycler_view_zadaci);
        fabDodaj = view.findViewById(R.id.fab_dodaj_zadatak);
    }

    private void setupRecyclerView() {
        listaZadataka = new ArrayList<>();

        listaZadataka.add(new Zadatak("Prvi Zadatak", "12:00"));
        listaZadataka.add(new Zadatak("Drugi Zadatak", "13:30"));

        adapter = new ZadatakAdapter(listaZadataka);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    private void setReceiver(){
        receiver = new ZadatakReceiver(){
            @Override
            public void onReceive(Context context, Intent intent){
                if(listaZadataka.size() % 2 == 0){
                    fabDodaj.setBackgroundTintList(ColorStateList.valueOf(Color.BLUE));
                    requireContext()
                            .getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                            .edit()
                            .putBoolean("fab_crven", false)
                            .apply();
                } else {
                    fabDodaj.setBackgroundTintList(ColorStateList.valueOf(Color.RED));
                    requireContext()
                            .getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                            .edit()
                            .putBoolean("fab_crven", true)
                            .apply();
                }
            }
        };
        IntentFilter filter = new IntentFilter("DODAT_ZADATAK");
        ContextCompat.registerReceiver(requireContext(), receiver, filter, ContextCompat.RECEIVER_NOT_EXPORTED);
    }
    private void setupFabClickListener() {
        fabDodaj.setOnClickListener(v -> {

            Dialog dialog = new Dialog(getContext());
            dialog.setContentView(R.layout.dijalog_dodaj_zadatak);

            EditText etNaziv = dialog.findViewById(R.id.et_naziv_zadatka);
            TimePicker timePicker = dialog.findViewById(R.id.time_picker);
            Button btnPotvrdi = dialog.findViewById(R.id.btn_potvrdi);
            Button btnOdustani = dialog.findViewById(R.id.btn_odustani);

            btnOdustani.setOnClickListener(v1 -> dialog.dismiss());

            btnPotvrdi.setOnClickListener(v12 -> {
                String naziv = etNaziv.getText().toString().trim();

                if (naziv.isEmpty()) {
                    etNaziv.setError("Unesi naziv zadatka");
                    return;
                }

                int sat = timePicker.getHour();
                int minut = timePicker.getMinute();

                String vreme = sat + ":" + minut;

                listaZadataka.add(new Zadatak(naziv, vreme));
                adapter.notifyDataSetChanged();

                Intent intent = new Intent("DODAT_ZADATAK");
                intent.setPackage(requireContext().getPackageName());
                requireContext().sendBroadcast(intent);

                dialog.dismiss();
            });

            dialog.show();

            // Obaveštavamo adapter da se lista promenila
            adapter.notifyDataSetChanged();
        });
    }
}