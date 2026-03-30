package com.example.countries.data.api;

import com.example.countries.data.model.Country;
import java.util.List;
import io.reactivex.Single;
import retrofit2.http.GET;

public interface ApiService {

    @GET("all?fields=name,capital,region,population,area,flags,maps")
    Single<List<Country>> getAllCountries();
}
