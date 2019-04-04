package com.appzilla.myvipcard.Login;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.app.AppCompatDelegate;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Admin.AdminActivity;
import com.appzilla.myvipcard.Corporate.CorporateActivity;
import com.appzilla.myvipcard.NewUser_Bottom_nav.BottomNavActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;
import com.appzilla.myvipcard.SharedPrefClass.TypePref;
import com.appzilla.myvipcard.SignUp.SignUpActivity;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    private EditText editText_email, editText_password;
    private Button btn_login, btn_sign_up;
    private String stEmail, stPassword,access_token,role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        initializeViews();

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                stEmail = editText_email.getText().toString();
                stPassword = editText_password.getText().toString();
                loginCall();
            }
        });

        btn_sign_up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, SignUpActivity.class));
            }
        });
    }

    private void initializeViews() {
        editText_email = findViewById(R.id.editText_email);
        editText_password = findViewById(R.id.editText_password);
        btn_login = findViewById(R.id.btn_login);
        btn_sign_up = findViewById(R.id.btn_sign_up);
    }

    private void loginCall() {
        final ProgressDialog dialog = new ProgressDialog(LoginActivity.this, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();
        AndroidNetworking.post(Api.LOGIN_API)
                .addBodyParameter("username", stEmail)
                .addBodyParameter("password", stPassword)
                .addBodyParameter("deviceType", "android")
                .addBodyParameter("deviceToken", "ddddd")
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.i("response", "" + response);
                        if (response.optString("responseCode").equals(String.valueOf(200))) {

                            try {
                                JSONObject userData = response.getJSONObject("userData");
                                 role = userData.getString("role");
                                access_token = userData.getString("access_token");

                                TypePref.savedSharedToken(LoginActivity.this,"role",role);


                                ShredPref.savedSharedToken(LoginActivity.this,"accessToken",access_token);

                                if (role.equals("user")) {

                                    Toast.makeText(LoginActivity.this, response.optString("responseMessage"), Toast.LENGTH_SHORT).show();

                                    startActivity(new Intent(LoginActivity.this, BottomNavActivity.class));
                                    dialog.dismiss();

                                } else if (role.equals("corporate")) {
                                    Toast.makeText(LoginActivity.this, response.optString("responseMessage"), Toast.LENGTH_SHORT).show();

                                    startActivity(new Intent(LoginActivity.this, CorporateActivity.class));

                                    dialog.dismiss();
                                }
                                else if (role.equals("admin")) {
                                    Toast.makeText(LoginActivity.this, response.optString("responseMessage"), Toast.LENGTH_SHORT).show();

                                    startActivity(new Intent(LoginActivity.this, AdminActivity.class));

                                    dialog.dismiss();
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(LoginActivity.this, "Exception " + e.toString(), Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            }
                            editText_email.setText("");
                            editText_password.setText("");

                        } else if ((response.optString("responseCode")).equals(String.valueOf(0))) {
                            response.optString("responseMessage");
                            Toast.makeText(LoginActivity.this, response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();

                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        Log.i("anError", "" + anError.getErrorBody());
                        Toast.makeText(LoginActivity.this, anError.getErrorBody(), Toast.LENGTH_SHORT).show();
                    }
                });

    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }


}
