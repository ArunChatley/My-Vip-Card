package com.appzilla.myvipcard.NewUser_Bottom_nav;

import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.Toast;

import com.appzilla.myvipcard.NewUser_Bottom_nav.MyCardFragment.MyCardFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.QR_code.QrCodeFragment;
import com.appzilla.myvipcard.R;

public class BottomNavActivity extends AppCompatActivity {
    private Fragment fragment;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_nav);

        toolbar = findViewById(R.id.toolbar_myCard);
        setSupportActionBar(toolbar);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("My Card");


        BottomNavigationView.OnNavigationItemReselectedListener monNavigationItemReselectedListener=new BottomNavigationView.OnNavigationItemReselectedListener() {
            @Override
            public void onNavigationItemReselected(@NonNull MenuItem item) {

//                switch (item.getItemId()) {
//                    case R.id.bottom_nav_card:
////                    getSupportActionBar().setTitle("Chocolates");
//                        fragment = new MyCardFragment();
//                        loadFragment(fragment);
////                    Toast.makeText(BottomNavMainActivity.this, "Chocolates", Toast.LENGTH_SHORT).show();
//                        return true;
//
//                    case R.id.bottom_nav_location:
////                    getSupportActionBar().setTitle("Cake");
//                        Toast.makeText(BottomNavActivity.this, "Location", Toast.LENGTH_SHORT).show();
//                        return true;
//
//                    case R.id.bottom_nav_tracker:
////                    getSupportActionBar().setTitle("Soap");
//                        Toast.makeText(BottomNavActivity.this, "Tracker", Toast.LENGTH_SHORT).show();
////                    Toast.makeText(BottomNavMainActivity.this, "soap", Toast.LENGTH_SHORT).show();
//                        return true;
//                }
//                return false;

        }
        };






        fragment = new MyCardFragment();
        loadFragment(fragment);

    }


    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.disallowAddToBackStack();
        transaction.commit();
    }

}

