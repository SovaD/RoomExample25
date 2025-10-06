package com.example.roomexample25;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    PersonRepo repo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

       repo = new PersonRepo(getApplicationContext());
        repo.insert(new Person("Tom", "tom@gmail.com"));
        repo.insert(new Person("Sam", "sam@gmail.com"));
        repo.insert(new Person("Alice", "alice@gmail.com"));

        repo.getAll(people->{
            for(Person p : people){
                Log.i("person",p.getName()+"\t"+p.getEmail());
            }
        });
       repo.get("sam@gmail.com",person->{

           Log.i("person","Person: "+person.getName());
       });


    }
}