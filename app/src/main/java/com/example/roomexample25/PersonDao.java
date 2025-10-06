package com.example.roomexample25;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PersonDao {
    @Insert
    public void insert(Person person);
    @Update
    public void update(Person person);
    @Delete
    public void delete(Person person);

    @Query("SELECT * FROM person WHERE _id==:id")
    public Person get(int id);
    @Query("SELECT * FROM person WHERE email==:email")
    public Person get(String email);

    @Query("SELECT * FROM person")
    public List<Person> getAll();


}
