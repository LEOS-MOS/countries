package com.example.countries.data.repository;

import com.example.countries.data.api.RetrofitClient;
import com.example.countries.data.model.Country;

import java.util.List;

import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class CountryRepository {

    public Single<List<Country>> getAllCountries() {
        return RetrofitClient.getApiService()
                .getAllCountries()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }
}
