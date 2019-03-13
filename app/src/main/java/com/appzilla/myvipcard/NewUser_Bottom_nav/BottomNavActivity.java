package com.appzilla.myvipcard.NewUser_Bottom_nav;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.view.Window;
import android.widget.Toast;

import com.appzilla.myvipcard.Corporate.CorporateProfile.CorporateProfileFragment;
import com.appzilla.myvipcard.Corporate.User.UserFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Location.LocationAdapter;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Location.LocationModel;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Location.Locationfragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.MyCardFragment.MyCardFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Rewards.RewardsFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Tracker.TrackerFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile.UserProfileFragment;
import com.appzilla.myvipcard.R;

import java.util.ArrayList;

public class BottomNavActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private Fragment fragment;
    private RecyclerView recylerView_Location;
    private ArrayList<LocationModel> arrayList=new ArrayList<LocationModel>();

    private Context context=this;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_nav);

        toolbar = findViewById(R.id.toolbar_myCard);
        setSupportActionBar(toolbar);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("My Card");

        BottomNavigationView navigation =  findViewById(R.id.bottom_navigation_myCard);



        FragmentManager fm=getSupportFragmentManager();
        FragmentTransaction ft=fm.beginTransaction();
        ft.add(R.id.fragment_container,new MyCardFragment());
        ft.commit();

         BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItem
                = new BottomNavigationView.OnNavigationItemSelectedListener() {

            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {

                    case R.id.bottom_nav_card:

                    FragmentManager fm=getSupportFragmentManager();
                    FragmentTransaction ft=fm.beginTransaction();
                    ft.replace(R.id.fragment_container,new MyCardFragment());
                    ft.commit();
                        break;

                    case R.id.bottom_nav_location:

                        FragmentManager fm2=getSupportFragmentManager();
                        FragmentTransaction ft2=fm2.beginTransaction();
                        ft2.replace(R.id.fragment_container,new Locationfragment());
                        ft2.commit();
                        break;

                    case R.id.bottom_nav_tracker:

                        FragmentManager fm3=getSupportFragmentManager();
                        FragmentTransaction ft3=fm3.beginTransaction();
                        ft3.replace(R.id.fragment_container,new TrackerFragment());
                        ft3.commit();
                        break;


                    case R.id.bottom_nav_profile:

                        FragmentManager fm4=getSupportFragmentManager();
                        FragmentTransaction ft4=fm4.beginTransaction();
                        ft4.replace(R.id.fragment_container,new UserProfileFragment());
                        ft4.commit();
                        break;


                    case R.id.bottom_nav_rewards:

                        FragmentManager fm5=getSupportFragmentManager();
                        FragmentTransaction ft5=fm5.beginTransaction();
                        ft5.replace(R.id.fragment_container,new RewardsFragment());
                        ft5.commit();
                        break;

                }
                return false;
            }
        };

        navigation.setOnNavigationItemSelectedListener(mOnNavigationItem);




    }

//    private void loadFragment(Fragment fragment) {
//        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
//        transaction.replace(R.id.fragment_container, fragment);
//        transaction.disallowAddToBackStack();
//        transaction.commit();
//    }

}

