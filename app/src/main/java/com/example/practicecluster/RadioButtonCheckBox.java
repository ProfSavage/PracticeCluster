package com.example.practicecluster;

import static java.lang.Thread.sleep;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class RadioButtonCheckBox extends AppCompatActivity {

    String strRB;
    ArrayList<String> strCB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_radio_button_check_box);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        strRB = "";
        strCB = new ArrayList<>();

    }

    public void rbClick(View view) throws InterruptedException {

        if(strRB.equals("")) {
            Toast.makeText(this, "First time choosing rb", Toast.LENGTH_LONG).show();
            Thread.sleep(1000);
        }

        strRB = ((RadioButton)view).getText()+"";

        Toast.makeText(this, strRB, Toast.LENGTH_LONG).show();

    }

    public void cbClick(View view) {

        CheckBox cb = (CheckBox) view;

        if(cb.isChecked()) {
            strCB.add(cb.getText()+"");
        } else if (!cb.isChecked()) {
            strCB.remove(cb.getText()+"");
        }

        Toast.makeText(this, strCB.toString(), Toast.LENGTH_LONG).show();

    }

    public void nextPractice(View view) {
        Intent i = new Intent(this, DefaultAlertDialog.class);
        startActivity(i);
    }
}