package com.example.workshop_day3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.codebyashish.autoimageslider.AutoImageSlider;
import com.codebyashish.autoimageslider.Enums.ImageScaleType;
import com.codebyashish.autoimageslider.Models.ImageSlidesModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        AutoImageSlider autoImageSlider = findViewById(R.id.autoImageSlider);
        ArrayList<ImageSlidesModel> autoImageList = new ArrayList<>();
        autoImageList.add(new ImageSlidesModel(R.drawable.img1, "cake1"));
        autoImageList.add(new ImageSlidesModel(R.drawable.img2w3, "cake1"));
        autoImageList.add(new ImageSlidesModel(R.drawable.img3w, "cake1"));
        autoImageList.add(new ImageSlidesModel(R.drawable.img4w, "cake1"));
        autoImageList.add(new ImageSlidesModel(R.drawable.img6w, "cake1"));

        autoImageSlider.setImageList(autoImageList, ImageScaleType.FIT);
        autoImageSlider.setDefaultAnimation();

    }
}