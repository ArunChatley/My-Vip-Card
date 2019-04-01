package com.appzilla.myvipcard.Corporate;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.design.widget.NavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Corporate.CorporateProfile.CorporateProfileFragment;
import com.appzilla.myvipcard.Corporate.Subscription.SubscriptionFragment;
import com.appzilla.myvipcard.Corporate.User.UserFragment;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.NewUser_Bottom_nav.MyCardFragment.MyCardFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile.UserProfileFragment;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;
import com.appzilla.myvipcard.SharedPrefClass.TypePref;

import org.json.JSONObject;

public class CorporateActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private Fragment fragment;
    private TextView text_cUser, text_cSubscription, text_cProfile;
    private ImageButton corporate_logOut;

    private Dialog dialog;
    private String myAccessToken;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_corporate);

        initializeViews();


        // custom dialog log out
        dialog = new Dialog(CorporateActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_log_out);
        dialog.setCancelable(true);

        corporate_logOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog.show();
            }
        });

        dialog.findViewById(R.id.dialogBox_logOut).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                myAccessToken= ShredPref.readSharedToken(CorporateActivity.this,"accessToken",null);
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

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.add(R.id.container_corporate, new UserFragment());
        ft.commit();

        text_cUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FragmentManager fm = getSupportFragmentManager();
                FragmentTransaction ft = fm.beginTransaction();
                ft.replace(R.id.container_corporate, new UserFragment());
                ft.commit();

            }
        });
        text_cSubscription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FragmentManager fm = getSupportFragmentManager();
                FragmentTransaction ft = fm.beginTransaction();
                ft.replace(R.id.container_corporate, new SubscriptionFragment());
                ft.commit();
            }
        });
        text_cProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm = getSupportFragmentManager();
                FragmentTransaction ft = fm.beginTransaction();
                ft.replace(R.id.container_corporate, new CorporateProfileFragment());
                ft.commit();

            }
        });

    }

    private void logOut() {
        final ProgressDialog dialog = new ProgressDialog(this, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();

        AndroidNetworking.post(Api.CORPORATE_SUBSCRIPTION_LOG_OUT)
                .addBodyParameter("access_token",myAccessToken)
                .build().getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response) {
                if ((response.opt("responseCode")).equals(String.valueOf(200))) {

                    TypePref.clearSharedToken(CorporateActivity.this,"role",null);
                    ShredPref.clearSharedToken(CorporateActivity.this,"accessToken",null);
                    Toast.makeText(CorporateActivity.this, "" + response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(CorporateActivity.this, LoginActivity.class));
                    dialog.dismiss();
                }
            }

            @Override
            public void onError(ANError anError) {
                Toast.makeText(CorporateActivity.this, "Something went Wrong", Toast.LENGTH_SHORT).show();
                dialog.dismiss();

            }
        });


    }

    private void initializeViews() {

        text_cUser = findViewById(R.id.text_cUser);
        text_cSubscription = findViewById(R.id.text_cSubscription);
        text_cProfile = findViewById(R.id.text_cProfile);
        corporate_logOut = findViewById(R.id.corporate_logOut);

    }


    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.container_corporate, fragment);
        transaction.disallowAddToBackStack();
        transaction.commit();
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }

}
