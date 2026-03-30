package com.example.countries.data.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Name implements Serializable {

    @SerializedName("common")
    private String common;

    public Name() {}

    public String getCommon() {
        return common;
    }
}
