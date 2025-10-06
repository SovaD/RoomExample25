package com.example.roomexample25;

import android.content.Context;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.security.auth.callback.Callback;

public class PersonRepo {
    PersonDao dao;
    ExecutorService executorService = Executors.newSingleThreadExecutor();

    public PersonRepo(Context context) {
        PersonDatabase db = PersonDatabase.getDatabase(context);
        dao = db.getPersonDao();
    }
    public void insert(Person person){
        executorService.execute(()-> dao.insert(person));
    }
    public void delete(Person person){
        executorService.execute(()-> dao.delete(person));
    }
    public void update(Person person){
        executorService.execute(()-> dao.update(person));
    }

   public void get(String email,Callback<Person> callback){
        executorService.execute(()->{
            Person p =dao.get(email);
            callback.onResult(p);
        });
   }
   public void getAll(Callback<List<Person>> callback){
        executorService.execute(()->{
            List<Person> people=dao.getAll();
            callback.onResult(people);
        });
   }
   public interface Callback<T>{
        void onResult(T data);
   }



}
