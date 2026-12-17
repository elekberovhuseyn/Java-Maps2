package com.huseynelekber.javamaps2.roomdb;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.huseynelekber.javamaps2.model.Place;

@Database(entities = {Place.class}, version = 1)
public abstract class PlaceDataBase extends RoomDatabase {
    public abstract PlaceDao placeDao();
}
