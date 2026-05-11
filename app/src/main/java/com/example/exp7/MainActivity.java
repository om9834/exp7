package com.example.exp7;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

public class MainActivity extends AppCompatActivity {

    ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.viewPager);

        int[] images = {
                R.drawable.img1,
                R.drawable.img2,
                R.drawable.img3
        };

        ImageAdapter adapter = new ImageAdapter(images);
        viewPager.setAdapter(adapter);


        viewPager.setUserInputEnabled(true);
    }
}