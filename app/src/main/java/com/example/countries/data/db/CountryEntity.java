package com.example.countries.data.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorites")
public class CountryEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String region;
    public String flagUrl;

    // новое поле — сериализованный Country
    public String json;

    public CountryEntity(String name, String region, String flagUrl, String json) {
        this.name = name;
        this.region = region;
        this.flagUrl = flagUrl;
        this.json = json;
    }
}
