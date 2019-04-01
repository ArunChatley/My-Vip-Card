package com.appzilla.myvipcard.SignUp;

import android.app.ProgressDialog;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.common.Priority;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SelectPlan.SelectPlanActivity;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;
import com.appzilla.myvipcard.SharedPrefClass.TypePref;
import com.google.gson.JsonObject;

import org.json.JSONException;
import org.json.JSONObject;

public class SignUpActivity extends AppCompatActivity {

    private Button btn_create_account;
    private TextView editText_name, editText_email, editText_password, editText_confirmPassword;
    private RadioGroup radioGroup;
    private RadioButton radio_terms, radio_privacy_policy;
    private String user_name,user_email,user_password,user_confirm_password,access_token;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);
        initializeViews();


       btn_create_account.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                 user_name=editText_name.getText().toString();
                 user_email=editText_email.getText().toString();
                 user_password=editText_password.getText().toString();
                 user_confirm_password=editText_confirmPassword.getText().toString();

                registerCall();

            }
        });
    }




    private void initializeViews() {
        btn_create_account = findViewById(R.id.btn_create_account);
        editText_name = findViewById(R.id.editText_name);
        editText_email = findViewById(R.id.editText_email);
        editText_password = findViewById(R.id.editText_password);
        editText_confirmPassword = findViewById(R.id.editText_confirmPassword);
//        radioGroup = findViewById(R.id.radioGroup);
        radio_terms = findViewById(R.id.radio_terms);
        radio_privacy_policy = findViewById(R.id.radio_privacy_policy);
    }

    private void registerCall() {
        final ProgressDialog dialog = new ProgressDialog(SignUpActivity.this,R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();
        AndroidNetworking.post(Api.REGISTRATION_API)
                .addBodyParameter("userType","user")
                .addBodyParameter("fullName",user_name)
                .addBodyParameter("email",user_email)
                .addBodyParameter("password",user_password)
                .addBodyParameter("tnc","1")
                .addBodyParameter("policy","1")
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.i("response",""+response);
                        if ((response.optString("responseCode")).equals(String.valueOf(200))) {
                            response.optString("responseMessage");
                            try {
                               JSONObject userData= response.getJSONObject("userData");
                                access_token=   userData.optString("access_token");

                                TypePref.savedSharedToken(SignUpActivity.this,"role","user");
                                ShredPref.savedSharedToken(SignUpActivity.this,"accessToken",access_token);
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            Toast.makeText(SignUpActivity.this,response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(SignUpActivity.this, SelectPlanActivity.class));

                            editText_name.setText("");
                            editText_email.setText("");
                            editText_password.setText("");
                            editText_confirmPassword.setText("");
                            dialog.dismiss();
                        }
                        else if((response.optString("responseCode")).equals(String.valueOf(0))){
                            response.optString("responseMessage");
                            Toast.makeText(SignUpActivity.this,response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        Log.i("anError",""+anError.getErrorBody());
                        Toast.makeText(SignUpActivity.this, anError.getErrorBody(), Toast.LENGTH_SHORT).show();
                        dialog.dismiss();

                    }
                });



    }


}
