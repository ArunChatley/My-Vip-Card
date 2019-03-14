package com.appzilla.myvipcard.Admin;

import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import com.appzilla.myvipcard.Corporate.User.UserFragment;
import com.appzilla.myvipcard.R;

public class AdminActivity extends AppCompatActivity {
    private TextView admin_Membership,admin_Partner,admin_Coupon,admin_Setting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        initializeViews();

        FragmentManager fm=getSupportFragmentManager();
        FragmentTransaction ft=fm.beginTransaction();
        ft.add(R.id.admin_container,new UserFragment());
        ft.commit();


    }

    private void initializeViews() {

        admin_Membership=findViewById(R.id.admin_Membership);
        admin_Partner=findViewById(R.id.admin_Partner);
        admin_Coupon=findViewById(R.id.admin_Coupon);
        admin_Setting=findViewById(R.id.admin_Setting);
    }


}
