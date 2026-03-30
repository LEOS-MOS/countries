package com.example.countries.ui.favorites;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.countries.R;
import com.example.countries.data.db.CountryEntity;
import com.example.countries.data.model.Country;
import com.example.countries.ui.details.CountryDetailsFragment;
import com.google.gson.Gson;

public class FavoritesFragment extends Fragment {

    private FavoritesViewModel viewModel;
    private FavoritesAdapter adapter;
    private final Gson gson = new Gson();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.favoritesRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new FavoritesAdapter();
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(FavoritesViewModel.class);

        // загрузка избранного
        viewModel.loadFavorites();

        viewModel.favorites.observe(getViewLifecycleOwner(), list -> {
            adapter.setItems(list);
        });

        // удаление
        adapter.setOnDeleteClickListener(entity -> {
            viewModel.remove(entity);
        });

        // переход к деталям
        adapter.setOnItemClickListener(entity -> {
            Country country = gson.fromJson(entity.json, Country.class);

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, CountryDetailsFragment.newInstance(country))
                    .addToBackStack(null)
                    .commit();
        });
    }
}
