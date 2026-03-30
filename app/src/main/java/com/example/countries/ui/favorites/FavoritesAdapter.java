package com.example.countries.ui.favorites;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.countries.R;
import com.example.countries.data.db.CountryEntity;

import java.util.ArrayList;
import java.util.List;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.FavViewHolder> {

    private List<CountryEntity> items = new ArrayList<>();

    public interface OnDeleteClickListener {
        void onDelete(CountryEntity entity);
    }

    public interface OnItemClickListener {
        void onClick(CountryEntity entity);
    }

    private OnDeleteClickListener deleteListener;
    private OnItemClickListener clickListener;

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.deleteListener = listener;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.clickListener = listener;
    }

    public void setItems(List<CountryEntity> list) {
        items = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FavViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new FavViewHolder(
                LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_favorite, parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull FavViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class FavViewHolder extends RecyclerView.ViewHolder {

        ImageView flag;
        TextView name, region;
        Button deleteBtn;

        public FavViewHolder(@NonNull View itemView) {
            super(itemView);

            flag = itemView.findViewById(R.id.favoriteFlag);
            name = itemView.findViewById(R.id.favoriteName);
            region = itemView.findViewById(R.id.favoriteRegion);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
        }

        public void bind(CountryEntity c) {
            name.setText(c.name);
            region.setText(c.region);

            Glide.with(itemView.getContext())
                    .load(c.flagUrl)
                    .into(flag);

            itemView.setOnClickListener(v -> {
                if (clickListener != null) clickListener.onClick(c);
            });

            deleteBtn.setOnClickListener(v -> {
                if (deleteListener != null) deleteListener.onDelete(c);
            });
        }
    }
}
