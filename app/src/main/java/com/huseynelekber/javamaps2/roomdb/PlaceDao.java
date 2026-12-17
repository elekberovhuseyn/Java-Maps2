package com.huseynelekber.javamaps2.roomdb;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.huseynelekber.javamaps2.model.Place;

import java.io.Serializable;
import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;

@Dao
public interface PlaceDao  {
    @Query("SELECT * FROM Place ")
     Flowable <List<Place>> getAll();
    @Insert
    Completable insert (Place place);
    @Delete
    Completable delete (Place place);

}
