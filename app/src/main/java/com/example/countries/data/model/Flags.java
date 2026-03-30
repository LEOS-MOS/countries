package com.example.countries.data.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Flags implements Serializable {

    @SerializedName("png")
    private String png;

    public Flags() {}

    public String getPng() {
        return png;
    }
}
