package com.appzilla.myvipcard.Admin.membership;


import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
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
import com.appzilla.myvipcard.Admin.Coupons.DataBean;
import com.appzilla.myvipcard.Admin.Coupons.FixTableAdapter;
import com.appzilla.myvipcard.R;
import com.google.gson.JsonObject;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 */
public class MembershipFragment extends Fragment {
    private View view;
    private Context context;
    private String couponCode,discount,type,createBy,status,mycouponCode,couponValue,radioFix,radioPercentage,uses;

    public String[] title = {"Name","Email","Plan","Renewal","Status","Action"};


    private FixTableLayout fixTableLayout;
    private List<DataBean> data = new ArrayList<DataBean>();

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public MembershipFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_membership, container, false);
        fixTableLayout = view.findViewById(R.id.fixTableLayout);
        final ProgressDialog dialog = new ProgressDialog(context,R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                dialog.dismiss();
                data.add(new DataBean("Rajesh Yadav","raj@gmail.com","classic","date","active","suspended"));
                final FixTableAdapter fixTableAdapter = new FixTableAdapter(title,data);
                fixTableLayout.setAdapter(fixTableAdapter);
            }
        }, 3000);
//        adminCouponList();

        return view;
    }

//    private void adminCouponList() {
//
//        AndroidNetworking.post("http://itspell.com/vipcard/index.php?apicall=fetch_userDetails")
//                .addBodyParameter("access_token","fsdf")
//                .addBodyParameter("userId","1")
//                .build()
//                .getAsJSONObject(new JSONObjectRequestListener() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//
//                        Log.i("response",""+response);
//                        if (response.optString("responseCode").equals(String.valueOf(200))){
//                            response.optString("responseMessage");
//                            try {
////                                String userData=response.getString("userData");
////                                JsonObject userData=response.optJSONObject("userData");
//                                for (int i=0;i<2;i++){
//
////                                    couponCode=response.getString("fullName");
////                                    discount=response.getString("email");
////                                    type=response.getString("type");
////                                    uses=response.getString("createBy");
//
//                                    data.add(new DataBean("Rajesh Yadav","raj@gmail.com","classic","date","active","suspended"));
//                                    final FixTableAdapter fixTableAdapter = new FixTableAdapter(title,data);
//                                    fixTableLayout.setAdapter(fixTableAdapter);
//
////                                    Toast.makeText(context, ""+couponCode+" "+discount+" "+type+" "+uses, Toast.LENGTH_SHORT).show();
//
////                                    Log.i("Mera Data ",""+couponCode+" "+discount+" "+type+" "+createBy+" "+status);
//                                }
//                            } catch (JSONException e) {
//                                e.printStackTrace();
//                                Toast.makeText(context, "Exception "+e.toString(), Toast.LENGTH_SHORT).show();
//                            }
//
//                        }else if ((response.optString("responseCode")).equals(String.valueOf(0))){
//                            response.optString("responseMessage");
//                            Toast.makeText(context,response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
//                        }
//                    }
//                    @Override
//                    public void onError(ANError anError) {
//                        Log.i("Error "," "+anError);
//
//                    }
//                });
//
//    }

}
