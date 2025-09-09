package com.example.implicit1;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }

    public void LaunchMap(View view) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("https://maps.app.goo.gl/nR9C7mcfGMRnN5tE7"));
        Intent ChooseIntent = Intent.createChooser(intent,"Launch Map");
        startActivity(ChooseIntent);
    }

    public void SendEmail(View view) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("mailto;"));
        intent.putExtra(Intent.EXTRA_EMAIL,new String[]{"sharvilgharkar@gmail.com"});
        intent.putExtra(Intent.EXTRA_SUBJECT,"SOMETHING");
        intent.putExtra(Intent.EXTRA_TEXT,"HII HOW ARE YOU?");
        Intent cl = Intent.createChooser(intent,"Send Email");
        startActivity(cl);



    }
}