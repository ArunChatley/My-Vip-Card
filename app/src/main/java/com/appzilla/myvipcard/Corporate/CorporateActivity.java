package com.appzilla.myvipcard.Corporate;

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

import com.appzilla.myvipcard.Corporate.CorporateProfile.CorporateProfileFragment;
import com.appzilla.myvipcard.Corporate.Subscription.SubscriptionFragment;
import com.appzilla.myvipcard.Corporate.User.UserFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.MyCardFragment.MyCardFragment;
import com.appzilla.myvipcard.R;

public class CorporateActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private Fragment fragment;
    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            switch (item.getItemId()) {

                case R.id.bottom_nav_user:

                    FragmentManager fm=getSupportFragmentManager();
                    FragmentTransaction ft=fm.beginTransaction();
                    ft.replace(R.id.container_corporate,new UserFragment());
                    ft.commit();
                    break;

                case R.id.bottom_nav_subscription:

                    FragmentManager fm2=getSupportFragmentManager();
                    FragmentTransaction ft2=fm2.beginTransaction();
                    ft2.replace(R.id.container_corporate,new SubscriptionFragment());
                    ft2.commit();
                    break;

                case R.id.bottom_nav_corporate_profile:

                    FragmentManager fm3=getSupportFragmentManager();
                    FragmentTransaction ft3=fm3.beginTransaction();
                    ft3.replace(R.id.container_corporate,new CorporateProfileFragment());
                    ft3.commit();
                    break;

            }
            return false;
        }
    };




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_corporate);

        toolbar = findViewById(R.id.toolbar_corporate);
        setSupportActionBar(toolbar);
//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Corporate");

        BottomNavigationView navigation =  findViewById(R.id.navigationView_corporate);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);

        FragmentManager fm=getSupportFragmentManager();
        FragmentTransaction ft=fm.beginTransaction();
        ft.add(R.id.container_corporate,new UserFragment());
        ft.commit();



//
//        BottomNavigationView.OnNavigationItemReselectedListener monNavigationItemReselectedListener=new BottomNavigationView.OnNavigationItemReselectedListener() {
//            @Override
//            public void onNavigationItemReselected(@NonNull MenuItem item) {
//
//                switch (item.getItemId()){
//
//                    case R.id.bottom_nav_user:
//                        fragment = new UserFragment();
//                        loadFragment(fragment);
//                        break;
//
//                    case R.id.bottom_nav_corporate_profile:
//                        fragment = new UserFragment();
//                        loadFragment(fragment);
//                        break;
//
//                    case R.id.bottom_nav_subscription:
//                        fragment = new UserFragment();
//                        loadFragment(fragment);
//                        break;
//
//                }
//
//            }
//        };
//
//
//        BottomNavigationView navigationView = findViewById(R.id.bottom_navigation_corporate);
//        navigationView.setOnNavigationItemSelectedListener(monNavigationItemReselectedListener);

    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.container_corporate, fragment);
        transaction.disallowAddToBackStack();
        transaction.commit();
    }
}
