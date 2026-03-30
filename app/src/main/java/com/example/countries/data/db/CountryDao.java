package com.example.countries.data.db;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

import io.reactivex.Completable;
import io.reactivex.Single;

@Dao
public interface CountryDao {

    @Insert
    Completable addToFavorites(CountryEntity country);

    @Delete
    Completable removeFromFavorites(CountryEntity country);

    @Query("SELECT * FROM favorites")
    Single<List<CountryEntity>> getFavorites();
}
