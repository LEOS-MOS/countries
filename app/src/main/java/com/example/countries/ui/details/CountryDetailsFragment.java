package com.example.countries.ui.details;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.countries.R;
import com.example.countries.data.db.CountryEntity;
import com.example.countries.data.model.Country;
import com.example.countries.ui.favorites.FavoritesViewModel;
import com.google.gson.Gson;

public class CountryDetailsFragment extends Fragment {

    private static final String ARG_COUNTRY = "country";
    private Country country;
    private final Gson gson = new Gson();

    public static CountryDetailsFragment newInstance(Country country) {
        CountryDetailsFragment fragment = new CountryDetailsFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_COUNTRY, country);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_country_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setHasOptionsMenu(true);

        country = (Country) getArguments().getSerializable(ARG_COUNTRY);

        ImageView flag = view.findViewById(R.id.detailsFlag);
        TextView name = view.findViewById(R.id.detailsName);
        TextView capital = view.findViewById(R.id.detailsCapital);
        TextView region = view.findViewById(R.id.detailsRegion);
        TextView population = view.findViewById(R.id.detailsPopulation);
        TextView area = view.findViewById(R.id.detailsArea);
        TextView map = view.findViewById(R.id.detailsMap);
        Button favBtn = view.findViewById(R.id.addToFavoritesBtn);

        Glide.with(requireContext())
                .load(country.getFlags().getPng())
                .into(flag);

        name.setText(country.getName().getCommon());
        capital.setText("Столица: " +
                (country.getCapital() != null && !country.getCapital().isEmpty()
                        ? country.getCapital().get(0)
                        : "нет данных"));

        region.setText("Регион: " + country.getRegion());
        population.setText("Население: " + country.getPopulation() + " чел.");
        area.setText("Площадь: " + country.getArea() + " км²");

        map.setText("Открыть карту");
        map.setOnClickListener(v -> {
            if (country.getMaps() != null && country.getMaps().getGoogleMaps() != null) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(country.getMaps().getGoogleMaps()));
                startActivity(intent);
            }
        });

        FavoritesViewModel vm = new ViewModelProvider(requireActivity())
                .get(FavoritesViewModel.class);

        // загрузим избранное, чтобы понять, в избранном ли уже страна
        vm.loadFavorites();

        vm.favorites.observe(getViewLifecycleOwner(), list -> {
            boolean isFav = false;
            if (list != null) {
                for (CountryEntity e : list) {
                    if (e.name.equals(country.getName().getCommon())) {
                        isFav = true;
                        break;
                    }
                }
            }

            if (isFav) {
                favBtn.setEnabled(false);
                favBtn.setText("В избранном");
                favBtn.setBackgroundColor(Color.GRAY);
            } else {
                favBtn.setEnabled(true);
                favBtn.setText("Добавить в избранное");
                favBtn.setBackgroundColor(getResources().getColor(R.color.purple_500));
            }
        });

        favBtn.setOnClickListener(v -> {
            String json = gson.toJson(country);

            vm.add(new CountryEntity(
                    country.getName().getCommon(),
                    country.getRegion(),
                    country.getFlags().getPng(),
                    json
            ));
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            requireActivity().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
