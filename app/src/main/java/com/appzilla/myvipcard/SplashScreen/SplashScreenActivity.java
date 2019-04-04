package com.appzilla.myvipcard.SplashScreen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.Toast;

import com.appzilla.myvipcard.Admin.AdminActivity;
import com.appzilla.myvipcard.Corporate.CorporateActivity;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.NewUser_Bottom_nav.BottomNavActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;
import com.appzilla.myvipcard.SharedPrefClass.TypePref;

public class SplashScreenActivity extends AppCompatActivity {

    private ImageView splash_image;
    private String myAccessToken,type;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        splash_image=findViewById(R.id.splash_image);

        myAccessToken= ShredPref.readSharedToken(SplashScreenActivity.this,"accessToken",null);
        type= TypePref.readSharedToken(SplashScreenActivity.this,"role",null);

        Log.i("Tokennn",""+myAccessToken);

        if (myAccessToken!=null && type!=null){


                if (type.equals("user")) {

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            startActivity(new Intent(SplashScreenActivity.this, BottomNavActivity.class));
                            finish();
                        }
                    }, 5000);

                } else if (type.equals("corporate")) {

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            startActivity(new Intent(SplashScreenActivity.this, CorporateActivity.class));
                            finish();
                        }
                    }, 5000);

                } else if (type.equals("admin")) {

                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            startActivity(new Intent(SplashScreenActivity.this, AdminActivity.class));
                            finish();
                        }
                    }, 5000);

                }

        }else {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    startActivity(new Intent(SplashScreenActivity.this, LoginActivity.class));
                    finish();
                }
            },5000);

        }


//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                startActivity(new Intent(SplashScreenActivity.this, LoginActivity.class));
//                finish();
//            }
//        },5000);



    }
}
