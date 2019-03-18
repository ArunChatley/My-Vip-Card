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
import android.view.View;
import android.widget.TextView;

import com.appzilla.myvipcard.Admin.Coupons.CouponsFragment;
import com.appzilla.myvipcard.Admin.Partners.PartnersFragment;
import com.appzilla.myvipcard.Admin.membership.MembershipFragment;
import com.appzilla.myvipcard.Corporate.CorporateProfile.CorporateProfileFragment;
import com.appzilla.myvipcard.Corporate.Subscription.SubscriptionFragment;
import com.appzilla.myvipcard.Corporate.User.UserFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.MyCardFragment.MyCardFragment;
import com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile.UserProfileFragment;
import com.appzilla.myvipcard.R;

public class CorporateActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private Fragment fragment;
    private TextView text_cUser,text_cSubscription,text_cProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_corporate);

        initializeViews();

        FragmentManager fm=getSupportFragmentManager();
        FragmentTransaction ft=fm.beginTransaction();
        ft.add(R.id.container_corporate,new UserFragment());
        ft.commit();

        text_cUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FragmentManager fm=getSupportFragmentManager();
                FragmentTransaction ft=fm.beginTransaction();
                ft.replace(R.id.container_corporate,new UserFragment());
                ft.commit();

            }
        });
        text_cSubscription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FragmentManager fm=getSupportFragmentManager();
                FragmentTransaction ft=fm.beginTransaction();
                ft.replace(R.id.container_corporate,new SubscriptionFragment());
                ft.commit();
            }
        });
        text_cProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm=getSupportFragmentManager();
                FragmentTransaction ft=fm.beginTransaction();
                ft.replace(R.id.container_corporate,new CorporateProfileFragment());
                ft.commit();

            }
        });

    }

    private void initializeViews() {

        text_cUser=findViewById(R.id.text_cUser);
        text_cSubscription=findViewById(R.id.text_cSubscription);
        text_cProfile=findViewById(R.id.text_cProfile);

    }


    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.container_corporate, fragment);
        transaction.disallowAddToBackStack();
        transaction.commit();
    }
}
