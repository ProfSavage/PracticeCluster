package com.example.practicecluster;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class CustomeDialogWithRandomNumber extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_custome_dialog_with_random_number);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    public void generateNumber(View view) {

        Random r = new Random();
        int num = r.nextInt(20);

        Dialog d = new Dialog(this);
        View v = getLayoutInflater().inflate(R.layout.dialog_random_number, null);

        TextView tvNum = v.findViewById(R.id.tvNum);
        tvNum.setText(num + "");
        d.setContentView(v);
        d.show();

    }

    public void nextPractice(View view) {

        Intent i = new Intent(this, UploadPickImage.class);
        startActivity(i);

    }
}