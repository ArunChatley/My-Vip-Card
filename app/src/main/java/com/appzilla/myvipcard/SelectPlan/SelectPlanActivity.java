package com.appzilla.myvipcard.SelectPlan;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.CheckOutPlan.CheckOutActivity;
import com.appzilla.myvipcard.Corporate.CorporateActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.TypePref;

import org.json.JSONObject;

import java.lang.reflect.Type;


public class SelectPlanActivity extends AppCompatActivity {

    private Context context=this;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_plan);



        // Next Button
        findViewById(R.id.btn_next).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SelectPlanActivity.this, CheckOutActivity.class));
            }
        });

        // Check Out Text
        findViewById(R.id.text_checkOut).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SelectPlanActivity.this,CheckOutActivity.class));
            }
        });

        // custom dialog are_you_sure
        final Dialog dialog = new Dialog(context,android.R.style.Theme_Light);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_are_you_sure);
        dialog.setCancelable(true);

        findViewById(R.id.text_create_bussinessAccount).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.show();


            }
        });

        //Proceed button
        dialog.findViewById(R.id.btn_proceed).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                TypePref.clearSharedToken(SelectPlanActivity.this,"role",null);

                areYouSure();


            }
        });
    }

    private void areYouSure() {

        AndroidNetworking.post(Api.ARE_YOU_SURE)
                .addBodyParameter("user_id","1")
                .build().getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response) {

                if ((response.optString("responseCode")).equals(String.valueOf(200))){
                    Toast.makeText(context, ""+response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                    TypePref.savedSharedToken(SelectPlanActivity.this,"role","corporate");
                    startActivity(new Intent(SelectPlanActivity.this, CorporateActivity.class));
                }
            }

            @Override
            public void onError(ANError anError) {
                Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show();
            }
        });
    }


}
