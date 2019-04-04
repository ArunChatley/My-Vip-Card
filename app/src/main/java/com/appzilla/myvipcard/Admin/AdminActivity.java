package com.appzilla.myvipcard.Admin;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Admin.Coupons.CouponsFragment;
import com.appzilla.myvipcard.Admin.Partners.PartnersFragment;
import com.appzilla.myvipcard.Admin.Settings.SettingsFragment;
import com.appzilla.myvipcard.Admin.membership.MembershipFragment;
import com.appzilla.myvipcard.Admin.AdminActivity;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;
import com.appzilla.myvipcard.SharedPrefClass.TypePref;

import org.json.JSONObject;

public class AdminActivity extends AppCompatActivity {
    private TextView admin_Membership,admin_Partner,admin_Coupon,admin_Setting;
    private ImageButton admin_logOut;

    private Dialog dialog;
    private String myAccessToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        initializeViews();

        // custom dialog log out
        dialog = new Dialog(AdminActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_log_out);
        dialog.setCancelable(true);

        admin_logOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.show();
            }
        });

        dialog.findViewById(R.id.dialogBox_logOut).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                myAccessToken= ShredPref.readSharedToken(AdminActivity.this,"accessToken",null);
                logOut();
                dialog.dismiss();
            }
        });

        dialog.findViewById(R.id.dialogBox_cancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();

            }
        });



        FragmentManager fm=getSupportFragmentManager();
        FragmentTransaction ft=fm.beginTransaction();
        ft.add(R.id.admin_container,new MembershipFragment());
        ft.commit();

        admin_Membership.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FragmentManager fm=getSupportFragmentManager();
                FragmentTransaction ft=fm.beginTransaction();
                ft.replace(R.id.admin_container,new MembershipFragment());
                ft.commit();

            }
        });
        admin_Partner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FragmentManager fm=getSupportFragmentManager();
                FragmentTransaction ft=fm.beginTransaction();
                ft.replace(R.id.admin_container,new PartnersFragment());
                ft.commit();
            }
        });
        admin_Coupon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm=getSupportFragmentManager();
                FragmentTransaction ft=fm.beginTransaction();
                ft.replace(R.id.admin_container,new CouponsFragment());
                ft.commit();

            }
        });
        admin_Setting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm=getSupportFragmentManager();
                FragmentTransaction ft=fm.beginTransaction();
                ft.replace(R.id.admin_container,new SettingsFragment());
                ft.commit();

            }
        });

    }

    private void initializeViews() {

        admin_Membership=findViewById(R.id.admin_Membership);
        admin_Partner=findViewById(R.id.admin_Partner);
        admin_Coupon=findViewById(R.id.admin_Coupon);
        admin_Setting=findViewById(R.id.admin_Setting);
        admin_logOut=findViewById(R.id.admin_logOut);
    }

    private void logOut() {
        final ProgressDialog pDialog = new ProgressDialog(this, R.style.MyProgressDialog);
        pDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        pDialog.setMessage("Loading ......");
        pDialog.show();

        AndroidNetworking.post(Api.CORPORATE_SUBSCRIPTION_LOG_OUT)
                .addBodyParameter("access_token",myAccessToken)
                .build().getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response) {
                if ((response.opt("responseCode")).equals(String.valueOf(200))) {

                    TypePref.clearSharedToken(AdminActivity.this,"role",null);
                    ShredPref.clearSharedToken(AdminActivity.this,"accessToken",null);

                    Toast.makeText(AdminActivity.this, "" + response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(AdminActivity.this, LoginActivity.class));
                    finish();
                    pDialog.dismiss();
                }else if ((response.opt("responseCode")).equals(String.valueOf(0))){
                    TypePref.clearSharedToken(AdminActivity.this,"role",null);
                    ShredPref.clearSharedToken(AdminActivity.this,"accessToken",null);
                    Toast.makeText(AdminActivity.this, ""+response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                    pDialog.dismiss();
                }
            }

            @Override
            public void onError(ANError anError) {
                Toast.makeText(AdminActivity.this, "Something went Wrong", Toast.LENGTH_SHORT).show();
                pDialog.dismiss();

            }
        });


    }



}
