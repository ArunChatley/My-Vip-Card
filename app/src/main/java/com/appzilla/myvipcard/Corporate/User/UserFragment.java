package com.appzilla.myvipcard.Corporate.User;


import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.app.feng.fixtablelayout.FixTableLayout;


import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 */
public class UserFragment extends Fragment {

    private View view;
    private FixTableLayout fixTableLayout;
    private Context context;
    private List<UserBean> data = new ArrayList<UserBean>();
    private TextView text_allowance, text_active, text_available, text_suspeneded;

    private String myAccessToken;
    private String couponCode, discount, type, createBy, status, mycouponCode,
            couponValue, radioFix, radioPercentage, uses, allowlnce, active, available, suspended;

    public String[] title = {"Code", "Status", "Name", "Action"};


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public UserFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_user, container, false);

        intializeViews();

        myAccessToken= ShredPref.readSharedToken(context,"accessToken",null);

//        corporateUserListing();


        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                dialog.dismiss();
                data.add(new UserBean("Fizz50", "active", "Jhon", "un-suspended"));
                data.add(new UserBean("TASTY20", "active", "Lucy", "un-suspended"));
                data.add(new UserBean("COUPON0", "active", "Dominic", "un-suspended"));
                data.add(new UserBean("SIWGG5", "In-active", "Pol walker", "un-suspended"));


                final UserTableAdapter fixTableAdapter = new UserTableAdapter(title, data);
                fixTableLayout.setAdapter(fixTableAdapter);


            }
        }, 2000);


        return view;
    }

    private void intializeViews() {
        fixTableLayout = view.findViewById(R.id.fixTableLayout);
        text_allowance = view.findViewById(R.id.text_allowance);
        text_active = view.findViewById(R.id.text_active);
        text_available = view.findViewById(R.id.text_available);
        text_suspeneded = view.findViewById(R.id.text_suspeneded);
    }

    private void corporateUserListing() {

        AndroidNetworking.post(Api.CORPORATE_USER_LISTING)
                .addBodyParameter("access_token", myAccessToken)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        if ((response.optString("responseCode")).equals(String.valueOf(200))) {

                            try {

                                allowlnce = response.getString("allowlnce");
                                active = response.getString("active");
                                available = response.getString("available");
                                suspended = response.getString("suspended");

                                Log.i("USer Listing ",""+allowlnce+" "+active);

                                text_allowance.setText(allowlnce);
                                text_active.setText(active);
                                text_available.setText(available);
                                text_suspeneded.setText(suspended);

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(context, ""+e.toString(), Toast.LENGTH_SHORT).show();
                            }
                            Toast.makeText(context, "" + response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, ""+anError.toString(), Toast.LENGTH_SHORT).show();

                    }
                });
    }

}
