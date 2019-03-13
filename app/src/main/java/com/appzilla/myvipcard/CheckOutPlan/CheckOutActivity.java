package com.appzilla.myvipcard.CheckOutPlan;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;

import com.appzilla.myvipcard.NewUser_Bottom_nav.BottomNavActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SelectPlan.SelectPlanActivity;

public class CheckOutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_out);


        findViewById(R.id.btn_checkout).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(CheckOutActivity.this, BottomNavActivity.class));
            }
        });

        findViewById(R.id.text_selectPlan).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(CheckOutActivity.this, SelectPlanActivity.class));
            }
        });
    }
}
