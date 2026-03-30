package com.example.countries.ui.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.countries.R;
import com.example.countries.data.model.Country;

import java.util.ArrayList;
import java.util.List;

public class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.CountryViewHolder> {

    private List<Country> countries = new ArrayList<>();
    private final OnCountryClickListener listener;

    public interface OnCountryClickListener {
        void onCountryClick(Country country);
    }

    public CountryAdapter(OnCountryClickListener listener) {
        this.listener = listener;
    }

    public void setCountries(List<Country> list) {
        this.countries = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CountryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_country, parent, false);
        return new CountryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CountryViewHolder holder, int position) {
        holder.bind(countries.get(position));
    }

    @Override
    public int getItemCount() {
        return countries.size();
    }

    class CountryViewHolder extends RecyclerView.ViewHolder {

        ImageView flagImage;
        TextView nameText;
        TextView regionText;

        public CountryViewHolder(@NonNull View itemView) {
            super(itemView);
            flagImage = itemView.findViewById(R.id.flagImage);
            nameText = itemView.findViewById(R.id.countryName);
            regionText = itemView.findViewById(R.id.countryRegion);
        }

        public void bind(Country country) {
            nameText.setText(country.getName().getCommon());
            regionText.setText(country.getRegion());

            Glide.with(itemView.getContext())
                    .load(country.getFlags().getPng())
                    .into(flagImage);

            itemView.setOnClickListener(v -> listener.onCountryClick(country));
        }
    }
}
