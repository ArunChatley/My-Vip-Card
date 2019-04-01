package com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile;


import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Corporate.User.UserBean;
import com.appzilla.myvipcard.Corporate.User.UserTableAdapter;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONObject;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class UserProfileFragment extends Fragment {
    private Context context;
    private View view;

    private EditText up_oPassword,up_nPassword,up_rtPassword;
    private Button btn_up_add;
    private String stOpassword,stNpassword,stRtPassword,myAccessToken;
    private TextView text_cancel_account;
    private RecyclerView userProfile_recyclerView;
    private ArrayList<UserProfileModel> uPList=new ArrayList<UserProfileModel>();

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public UserProfileFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       view= inflater.inflate(R.layout.fragment_user_profile, container, false);

       intializeViews();
       myAccessToken= ShredPref.readSharedToken(context,"accessToken",null);

       userProfilelisting();

        btn_up_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stOpassword=up_oPassword.getText().toString();
                stNpassword=up_nPassword.getText().toString();
                stRtPassword=up_rtPassword.getText().toString();

                changePassword();

                up_oPassword.setText("");
                up_nPassword.setText("");
                up_rtPassword.setText("");


            }
        });

        return view;
    }

    private void userProfilelisting() {

        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                dialog.dismiss();

                uPList.add(new UserProfileModel("Date","Amount"));
//        for (int i=0;i<=4;i++){
                uPList.add(new UserProfileModel("2019-01-30","£100"));

//        }
                userProfile_recyclerView.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));
                UserProfileAdapter adapter=new UserProfileAdapter(context,uPList);
                userProfile_recyclerView.setAdapter(adapter);

            }
        }, 3000);



    }

    private void changePassword() {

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

                            Toast.makeText(context, ""+response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show();

                    }
                });
    }

    private void intializeViews() {

        up_oPassword=view.findViewById(R.id.up_oPassword);
        up_nPassword=view.findViewById(R.id.up_nPassword);
        up_rtPassword=view.findViewById(R.id.up_rtPassword);

        btn_up_add=view.findViewById(R.id.btn_up_add);
        text_cancel_account=view.findViewById(R.id.text_cancel_account);
        userProfile_recyclerView=view.findViewById(R.id.userProfile_recyclerView);
    }

}
