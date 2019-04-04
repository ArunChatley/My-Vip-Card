package com.appzilla.myvipcard.Admin.Coupons;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;
import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.app.feng.fixtablelayout.FixTableLayout;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 */
public class CouponsFragment extends Fragment {
    private View view;
    private RecyclerView rv_Coupon;
    private Button idAddCoupon,dialog_couponSave;
    private RadioButton radioP,radioF;
    private EditText dialog_couponCode,dialog_couponValue;
    private Context context;
    private ArrayList<CouponModel> couponList=new ArrayList<CouponModel>();
    private String couponCode,discount,type,createBy,status,mycouponCode,couponValue,radioFix,radioPercentage,uses,myAccessToken;

    public String[] title = {"Code","Discount","Type","Uses","Status","Action"};


     private FixTableLayout fixTableLayout;
    private List<DataBean> data = new ArrayList<DataBean>();


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public CouponsFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_coupon, container, false);


          fixTableLayout = view.findViewById(R.id.fixTableLayout);
        idAddCoupon=view.findViewById(R.id.idAddCoupon);

        myAccessToken= ShredPref.readSharedToken(context,"accessToken",null);



        couponCall();
        adminCouponList();

        // custom dialog are_you_sure
        final Dialog dialog= new Dialog(context,android.R.style.Theme_Light);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_add_coupon);
        dialog.setCancelable(true);

        dialog_couponSave=dialog.findViewById(R.id.dialog_couponSave);
        dialog_couponCode=dialog.findViewById(R.id.dialog_couponCode);
        dialog_couponValue=dialog.findViewById(R.id.dialog_couponValue);
        radioP=dialog.findViewById(R.id.radioP);
        radioF=dialog.findViewById(R.id.radioF);

        idAddCoupon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.show();
            }
        });

        dialog_couponSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mycouponCode=dialog_couponCode.getText().toString();
               couponValue=dialog_couponValue.getText().toString();
               radioPercentage=radioP.getText().toString();
               radioFix=radioF.getText().toString();

                couponAdd();
                dialog.dismiss();

            }
        });



        return view;
    }

    private void adminCouponList() {
        final ProgressDialog dialog = new ProgressDialog(context,R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();
        AndroidNetworking.post(Api.FETCH_COUPON_LISTING)
                .addBodyParameter("access_token",myAccessToken)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        Log.i("response",""+response);
                        if (response.optString("responseCode").equals(String.valueOf(200))){
                            response.optString("responseMessage");
                            try {
                                JSONArray userData=response.optJSONArray("couponData");
                                for (int i=0;i<userData.length();i++){

                                    couponCode=userData.getJSONObject(i).optString("couponCode");
                                    discount=userData.getJSONObject(i).optString("discount");
                                    type=userData.getJSONObject(i).optString("type");
                                    uses=userData.getJSONObject(i).optString("createBy");

                                    data.add(new DataBean(couponCode,discount,type,uses,"active","suspended"));
                                    final FixTableAdapter fixTableAdapter = new FixTableAdapter(title,data);
                                    fixTableLayout.setAdapter(fixTableAdapter);
                                    dialog.dismiss();

//                                    Toast.makeText(context, ""+couponCode+" "+discount+" "+type+" "+uses, Toast.LENGTH_SHORT).show();

//                                    Log.i("Mera Data ",""+couponCode+" "+discount+" "+type+" "+createBy+" "+status);
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(context, "Exception "+e.toString(), Toast.LENGTH_SHORT).show();
                                dialog.dismiss();
                            }

                        }else if ((response.optString("responseCode")).equals(String.valueOf(0))){
                            response.optString("responseMessage");
                            Toast.makeText(context,response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        }
                    }
                    @Override
                    public void onError(ANError anError) {
                        Log.i("Error "," "+anError);
                        dialog.dismiss();

                    }
                });

    }


    private void couponCall() {
//
//        AndroidNetworking.post(Api.FETCH_COUPON_API)
//                .addBodyParameter("access_token","fsdf")
//                .addBodyParameter("couponId","1")
//                .build()
//                .getAsJSONObject(new JSONObjectRequestListener() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.i("response",""+response);
//                        if (response.optString("responseCode").equals(String.valueOf(200))){
//                            response.optString("responseMessage");
//                            Toast.makeText(context,  response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
//                            try {
//                                JSONObject userData=response.getJSONObject("userData");
//                                 couponCode=userData.getString("couponCode");
//                                 discount=userData.getString("discount");
//                                 type=userData.getString("type");
//                                 createBy=userData.getString("createBy");
//                                status=userData.getString("status");
//
//                                final LinearLayoutManager layoutManager = new LinearLayoutManager(context);
//                                layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
//                                rv_Coupon.setLayoutManager(layoutManager);
//
//                                CouponAdapter couponAdapter = new CouponAdapter(MyCouponList(), context);
//                                rv_Coupon.setAdapter(couponAdapter);
//
//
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
//
//                    @Override
//                    public void onError(ANError anError) {
//                        Toast.makeText(context, anError.toString(), Toast.LENGTH_SHORT).show();
//
//                    }
//                });
    }
    public ArrayList<CouponModel> MyCouponList(){

        CouponModel couponModel=new CouponModel(couponCode,discount,type,createBy,status,"suspended");
         couponList.add(couponModel);


        return couponList;
    }

    private void couponAdd() {
        final ProgressDialog dialog = new ProgressDialog(context,R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();
        AndroidNetworking.post(Api.ADD_COUPON_API)
                .addBodyParameter("couponCode",mycouponCode)
                .addBodyParameter("discount",couponValue)
                .addBodyParameter("type","1")
                .addBodyParameter("createBy","10")
                .addBodyParameter("status","1")
                .addBodyParameter("access_token",myAccessToken)
                .addBodyParameter("useCount","50")
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {

            @Override
            public void onResponse(JSONObject response) {
                Log.i("response",""+response);
                if (response.optString("responseCode").equals(String.valueOf(200))){
                    response.optString("responseMessage");
                    Toast.makeText(context,  response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                    dialog_couponCode.setText("");
                    dialog_couponValue.setText("");
                    dialog.dismiss();

                }else if ((response.optString("responseCode")).equals(String.valueOf(0))){
                    response.optString("responseMessage");
                    Toast.makeText(context,response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }


            }

            @Override
            public void onError(ANError anError) {
                Log.i("anError",""+anError.getErrorBody());
                Toast.makeText(context, anError.getErrorBody(), Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

    }


}
