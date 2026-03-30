package com.example.countries.data.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class Country implements Serializable {

    @SerializedName("name")
    private Name name;

    @SerializedName("capital")
    private List<String> capital;

    @SerializedName("region")
    private String region;

    @SerializedName("population")
    private long population;

    @SerializedName("area")
    private double area;

    @SerializedName("flags")
    private Flags flags;

    @SerializedName("maps")
    private Maps maps;

    public Country() {}

    public Name getName() {
        return name;
    }

    public List<String> getCapital() {
        return capital;
    }

    public String getRegion() {
        return region;
    }

    public long getPopulation() {
        return population;
    }

    public double getArea() {
        return area;
    }

    public Flags getFlags() {
        return flags;
    }

    public Maps getMaps() {
        return maps;
    }
}
