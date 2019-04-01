package com.appzilla.myvipcard.Corporate.CorporateProfile;


import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile.UserProfileModel;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONObject;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class CorporateProfileFragment extends Fragment {
    private Context context;
    private View view;
    private EditText cp_oPassword,cp_nPassword,cp_rtPassword;
    private String stOpassword,stNpassword,stRtPassword;
    private Button btn_cp_save;
    private String myAccessToken;



    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public CorporateProfileFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_corporate_profile, container, false);
        intializeViews();
        myAccessToken=ShredPref.readSharedToken(context,"accessToken",null);

        btn_cp_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                stOpassword=cp_oPassword.getText().toString();
                stNpassword=cp_nPassword.getText().toString();
                stRtPassword=cp_rtPassword.getText().toString();

                changePassword();

                cp_oPassword.setText("");
                cp_nPassword.setText("");
                cp_rtPassword.setText("");
            }
        });

        return view;
    }

    private void intializeViews() {

        btn_cp_save=view.findViewById(R.id.btn_cp_save);
        cp_oPassword=view.findViewById(R.id.cp_oPassword);
        cp_nPassword=view.findViewById(R.id.cp_nPassword);
        cp_rtPassword=view.findViewById(R.id.cp_rtPassword);

    }

    private void changePassword() {
        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();


        AndroidNetworking.post(Api.CHANGE_PASSWORD)
                .addBodyParameter("access_token", myAccessToken)
                .addBodyParameter("opwd",stOpassword)
                .addBodyParameter("npwd",stNpassword)
                .addBodyParameter("cpwd",stRtPassword)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if ((response.opt("responseCode")).equals(String.valueOf(200))){

                            Log.i("response ",""+response.optString("responseMessage"));
                            dialog.dismiss();
                            Toast.makeText(context, ""+response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                        }
                        else {
                            dialog.dismiss();
                            Toast.makeText(context, "Old Password is incorrect", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        dialog.dismiss();
                        Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show();

                    }
                });
    }

}
