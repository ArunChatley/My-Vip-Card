package com.appzilla.myvipcard.Admin.Settings;


import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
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
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONObject;

/**
 * A simple {@link Fragment} subclass.
 */
public class SettingsFragment extends Fragment {
    private Context context;
    private View view;
    private Button admin_setting_save;
    private EditText admin_rewardsTitle,admin_rewardUrl,admin_rewardDescription;
    private String stTitle,stUrl,stDescription;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public SettingsFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_settings, container, false);
        initializeViews();

        admin_setting_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                stTitle=admin_rewardsTitle.getText().toString();
                stUrl=admin_rewardUrl.getText().toString();
                stDescription=admin_rewardDescription.getText().toString();
                addVipRewards();
                admin_rewardsTitle.setText("");
                admin_rewardUrl.setText("");
                admin_rewardDescription.setText("");
            }
        });


        return view;
    }

    private void addVipRewards() {
        String myAccessToken;
        myAccessToken= ShredPref.readSharedToken(context,"accessToken",null);
        AndroidNetworking.post(Api.ADD_VIP_REWARDS)
                .addBodyParameter("partner_id","22")
                .addBodyParameter("title",stTitle)
                .addBodyParameter("url",stUrl)
                .addBodyParameter("description",stDescription)
                .addBodyParameter("access_token",myAccessToken)
                .addBodyParameter("status","1")
                .build().getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response) {
                if ((response.optString("responseCode")).equals(200)){
                    Toast.makeText(context, ""+response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                }else {
                    Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onError(ANError anError) {
                Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();


            }
        });



    }

    private void initializeViews() {
        admin_setting_save=view.findViewById(R.id.admin_setting_save);
        admin_rewardsTitle=view.findViewById(R.id.admin_rewardsTitle);
        admin_rewardUrl=view.findViewById(R.id.admin_rewardUrl);
        admin_rewardDescription=view.findViewById(R.id.admin_rewardDescription);

    }

}
