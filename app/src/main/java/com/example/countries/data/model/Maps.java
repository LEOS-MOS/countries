package com.example.countries.data.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Maps implements Serializable {

    @SerializedName("googleMaps")
    private String googleMaps;

    public Maps() {}

    public String getGoogleMaps() {
        return googleMaps;
    }
}
