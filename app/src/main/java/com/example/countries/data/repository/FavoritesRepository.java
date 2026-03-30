package com.example.countries.data.repository;

import android.content.Context;

import com.example.countries.data.db.AppDatabase;
import com.example.countries.data.db.CountryEntity;

import java.util.List;

import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class FavoritesRepository {

    private final AppDatabase db;

    public FavoritesRepository(Context context) {
        db = AppDatabase.getInstance(context);
    }

    public Completable add(CountryEntity entity) {
        return db.countryDao()
                .addToFavorites(entity)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Completable remove(CountryEntity entity) {
        return db.countryDao()
                .removeFromFavorites(entity)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Single<List<CountryEntity>> getAll() {
        return db.countryDao()
                .getFavorites()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }
}
