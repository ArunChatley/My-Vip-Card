package com.appzilla.myvipcard.NewUser_Bottom_nav;

import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
import android.widget.Toast;

import com.appzilla.myvipcard.Corporate.CorporateProfile.CorporateProfileFragment;
import com.appzilla.myvipcard.Corporate.User.UserFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.Location.Locationfragment;
import com.appzilla.myvipcard.R;

public class BottomNavActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private Fragment fragment;
    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItem
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {

                case R.id.bottom_navigation_myCard:
                    Toast.makeText(BottomNavActivity.this, "My Card", Toast.LENGTH_SHORT).show();

//                    FragmentManager fm=getSupportFragmentManager();
//                    FragmentTransaction ft=fm.beginTransaction();
//                    ft.replace(R.id.fragment_container,new UserFragment());
//                    ft.commit();
                    break;

                case R.id.bottom_nav_location:

                    FragmentManager fm2=getSupportFragmentManager();
                    FragmentTransaction ft2=fm2.beginTransaction();
                    ft2.replace(R.id.fragment_container,new Locationfragment());
                    ft2.commit();
                    break;

                case R.id.bottom_nav_corporate_profile:

                    FragmentManager fm3=getSupportFragmentManager();
                    FragmentTransaction ft3=fm3.beginTransaction();
                    ft3.replace(R.id.fragment_container,new CorporateProfileFragment());
                    ft3.commit();
                    break;

            }
            return false;
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bottom_nav);

        toolbar = findViewById(R.id.toolbar_myCard);
        setSupportActionBar(toolbar);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("My Card");

        BottomNavigationView navigation =  findViewById(R.id.bottom_navigation_myCard);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItem);

        FragmentManager fm=getSupportFragmentManager();
        FragmentTransaction ft=fm.beginTransaction();
        ft.add(R.id.fragment_container,new UserFragment());
        ft.commit();


    }


//    private void loadFragment(Fragment fragment) {
//        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
//        transaction.replace(R.id.fragment_container, fragment);
//        transaction.disallowAddToBackStack();
//        transaction.commit();
//    }

}

