package com.appzilla.myvipcard;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    private TextView my_textview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        my_textview=findViewById(R.id.my_textview);







    }
}
