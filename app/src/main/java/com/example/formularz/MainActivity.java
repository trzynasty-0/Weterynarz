package com.example.formularz;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private Button okB;
    private EditText imieEV, celEV, dataEV;
    private SeekBar seekBar;
    private TextView latTV;
    private ArrayList<Info> wizyta = new ArrayList<>();
    private ArrayList<String> zwierzeta = new ArrayList<>();
    private ArrayAdapter<Info> arrayAdapter;
    private ArrayAdapter<String> arrayAdapterStaly;
    private ListView listView, showListView;
    private String gatunek;
    private String ileLat;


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
        okB = findViewById(R.id.button);

        imieEV = findViewById(R.id.imieET);
        celEV = findViewById(R.id.celEV);
        dataEV = findViewById(R.id.dataEV);

        seekBar = findViewById(R.id.seekBar);
        listView = findViewById(R.id.formListView);
        showListView = findViewById(R.id.listView);
        latTV = findViewById(R.id.latTV);
        seekBar.setMax(20);

        zwierzeta.add("Pies");
        zwierzeta.add("Kot");
        zwierzeta.add("Świnka morska");

        arrayAdapterStaly = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                zwierzeta

        );
        listView.setAdapter(arrayAdapterStaly);


        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        gatunek = listView.getItemAtPosition(i).toString();
                        switch (gatunek){
                            case "Kot":
                                seekBar.setMax(20);
                                break;
                            case "Pies":
                                seekBar.setMax(18);
                                break;
                            case "Świnka morska":
                                seekBar.setMax(9);
                                break;
                        }
                    }
                }
        );

        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {

                        latTV.setText("Ile ma lat? " + i);
                        ileLat = String.valueOf(i);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
        arrayAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                wizyta

        );
        showListView.setAdapter(arrayAdapter);

        okB.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String imie = String.valueOf(imieEV.getText());
                        String data = String.valueOf(dataEV.getText());
                        String cel = String.valueOf(celEV.getText());
                        String lat = ileLat;
                        wizyta.add(new Info(imie, data, cel, lat, gatunek));
                        arrayAdapter.notifyDataSetChanged();
                        imieEV.setText("");
                        dataEV.setText("");
                        celEV.setText("");
                        latTV.setText("Ile ma lat? 0");
                    }
                }
        );


    }
}