package com.appzilla.myvipcard.Admin.Partners;


import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.app.feng.fixtablelayout.FixTableLayout;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Admin.Coupons.DataBean;
import com.appzilla.myvipcard.Admin.Coupons.FixTableAdapter;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 */
public class PartnersFragment extends Fragment {
    private Context context;
    private View view;
    private FixTableLayout fixTableLayout;
    private List<DataBean> data = new ArrayList<DataBean>();

    public String[] title = {"Company","Email","Discount/s","Locations","Status","Action"};


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public PartnersFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_partners, container, false);
        initializeViews();


        corporateListing();

        return view;
    }

    private void corporateListing() {
        String myAccessToken;
        myAccessToken= ShredPref.readSharedToken(context,"accessToken",null);
        AndroidNetworking.post(Api.CORPORATE_LISTING)
                .addBodyParameter("access_token",myAccessToken)
                .build().getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response) {
                if ((response.optString("responseCode")).equals(String.valueOf(200))){

                    Toast.makeText(context, ""+response.optString("responseMessage"), Toast.LENGTH_SHORT).show();

                    data.add(new DataBean("","","classic","","","suspended"));
                    final FixTableAdapter fixTableAdapter = new FixTableAdapter(title,data);
                    fixTableLayout.setAdapter(fixTableAdapter);
                }
            }

            @Override
            public void onError(ANError anError) {
                Toast.makeText(context, "Something Went Wrong ", Toast.LENGTH_SHORT).show();
                Log.i("Errorrrrr ",""+anError);

            }
        });
    }

    private void initializeViews() {
        
        fixTableLayout=view.findViewById(R.id.fixTableLayout);


    }

}
