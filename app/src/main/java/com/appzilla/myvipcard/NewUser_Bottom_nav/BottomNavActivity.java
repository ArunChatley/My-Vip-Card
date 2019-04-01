package com.appzilla.myvipcard.NewUser_Bottom_nav;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Corporate.CorporateActivity;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Location.LocationModel;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Location.Locationfragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.MyCardFragment.MyCardFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Rewards.RewardsFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Tracker.TrackerFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile.UserProfileFragment;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;
import com.appzilla.myvipcard.SharedPrefClass.TypePref;

import org.json.JSONObject;

import java.util.ArrayList;

public class BottomNavActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private Fragment fragment;
    private RecyclerView recylerView_Location;
    private ArrayList<LocationModel> arrayList = new ArrayList<LocationModel>();

    private Context context = this;
    private Dialog dialog;
    private String myAccessToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_nav);

        toolbar = findViewById(R.id.toolbar_myCard);
        setSupportActionBar(toolbar);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("My Card");
//        getSupportActionBar().setIcon(R.mipmap.log_out);


        // custom dialog log out
        dialog = new Dialog(BottomNavActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_log_out);
        dialog.setCancelable(true);
        toolbar.findViewById(R.id.toolbar_logOut).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.show();
            }
        });

        dialog.findViewById(R.id.dialogBox_logOut).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                myAccessToken= ShredPref.readSharedToken(BottomNavActivity.this,"accessToken",null);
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



        BottomNavigationView navigation = findViewById(R.id.bottom_navigation_myCard);

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.add(R.id.fragment_container, new MyCardFragment());
        ft.commit();

        BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItem
                = new BottomNavigationView.OnNavigationItemSelectedListener() {

            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {

                    case R.id.bottom_nav_card:

                        FragmentManager fm = getSupportFragmentManager();
                        FragmentTransaction ft = fm.beginTransaction();
                        ft.replace(R.id.fragment_container, new MyCardFragment());
                        ft.commit();
                        break;

                    case R.id.bottom_nav_location:

                        FragmentManager fm2 = getSupportFragmentManager();
                        FragmentTransaction ft2 = fm2.beginTransaction();
                        ft2.replace(R.id.fragment_container, new Locationfragment());
                        ft2.commit();
                        break;

                    case R.id.bottom_nav_tracker:

                        FragmentManager fm3 = getSupportFragmentManager();
                        FragmentTransaction ft3 = fm3.beginTransaction();
                        ft3.replace(R.id.fragment_container, new TrackerFragment());
                        ft3.commit();
                        break;


                    case R.id.bottom_nav_profile:

                        FragmentManager fm4 = getSupportFragmentManager();
                        FragmentTransaction ft4 = fm4.beginTransaction();
                        ft4.replace(R.id.fragment_container, new UserProfileFragment());
                        ft4.commit();
                        break;


                    case R.id.bottom_nav_rewards:

                        FragmentManager fm5 = getSupportFragmentManager();
                        FragmentTransaction ft5 = fm5.beginTransaction();
                        ft5.replace(R.id.fragment_container, new RewardsFragment());
                        ft5.commit();
                        break;

                }
                return false;
            }
        };

        navigation.setOnNavigationItemSelectedListener(mOnNavigationItem);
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

                    TypePref.clearSharedToken(BottomNavActivity.this,"role",null);
                    ShredPref.clearSharedToken(BottomNavActivity.this,"accessToken",null);

                    Toast.makeText(BottomNavActivity.this, "" + response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(BottomNavActivity.this, LoginActivity.class));
                    dialog.dismiss();
                }
            }

            @Override
            public void onError(ANError anError) {
                Toast.makeText(BottomNavActivity.this, "Something went Wrong", Toast.LENGTH_SHORT).show();
                dialog.dismiss();

            }
        });


    }

//    private void loadFragment(Fragment fragment) {
//        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
//        transaction.replace(R.id.fragment_container, fragment);
//        transaction.disallowAddToBackStack();
//        transaction.commit();
//    }

}

