package com.appzilla.myvipcard.Corporate.Subscription;


import android.app.ProgressDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.Corporate.CorporateActivity;
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * A simple {@link Fragment} subclass.
 */
public class SubscriptionFragment extends Fragment {

    private Context context;
    private View view;
    private TextView text_subClassic, text_subcription, text_subPrice, text_premium, text_subPremium;
    private String planName, planId, price, planText;
    private LinearLayout layout_subClassic, layout_subPremium;
    private EditText ed_subPostCode, ed_subCardNumber, ed_subExpiryDate, ed_subCVC;
    private Button btn_subSave;
    private String stPostCode,stCardNumber,stExpiryDate,stCVC;
    private String myAccessToken;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public SubscriptionFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_subscription, container, false);
        intializeViews();
        myAccessToken= ShredPref.readSharedToken(context,"accessToken",null);

        corporateSubscriptionDetail();


        btn_subSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               stPostCode= ed_subPostCode.getText().toString();
               stCardNumber= ed_subCardNumber.getText().toString();
               stExpiryDate= ed_subExpiryDate.getText().toString();
               stCVC= ed_subCVC.getText().toString();

                corporateSubscriptionSave();
            }
        });
        
        return view;
    }

    private void corporateSubscriptionSave() {
        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();
        AndroidNetworking.post(Api.CORPORATE_SUBSCRIPTION_SAVE)
                .addBodyParameter("access_token", myAccessToken)
                .addBodyParameter("planId",planId)
                .addBodyParameter("pricePerMonth",price)
                .addBodyParameter("postCode",stPostCode)
                .addBodyParameter("cardNumber",stCardNumber)
                .addBodyParameter("expiryDate",stExpiryDate)
                .addBodyParameter("cvc",stCVC)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        if ((response.optString("responseCode")).equals(String.valueOf(200))){
                            Toast.makeText(context, ""+response.optString("responseMessage"), Toast.LENGTH_SHORT).show();
                            ed_subPostCode.setText("");
                            ed_subCardNumber.setText("");
                            ed_subExpiryDate.setText("");
                            ed_subCVC.setText("");
                            dialog.dismiss();
                        }else {
                            Toast.makeText(context, "Fill Correct Information", Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        }
                        
                    }
                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();

                    }
                });

    }

    private void corporateSubscriptionDetail() {
//        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
//        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
//        dialog.setMessage("Loading ......");
//        dialog.show();
        AndroidNetworking.post(Api.CORPORATE_SUBSCRIPTION_DETAILS)
                .addBodyParameter("access_token", myAccessToken)
                .build().getAsJSONObject(new JSONObjectRequestListener() {
            @Override
            public void onResponse(JSONObject response) {

                if ((response.optString("responseCode")).equals(String.valueOf(200))) {
                    planId = response.optString("planId");
                    if (planId.equals(String.valueOf(1))) {
                        try {
                            layout_subClassic.setVisibility(View.VISIBLE);
                            planName = response.optString("planName");
                            price = response.optString("price");
                            planText = response.optString("planText");
                            text_subClassic.setText(planName);
                            text_subcription.setText(planText);
                            text_subPrice.setText(price);
//                            dialog.dismiss();

                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();
//                            dialog.dismiss();
                        }
                    } else if (planId.equals(String.valueOf(2))) {
                        try {


                            layout_subPremium.setVisibility(View.VISIBLE);
                            planName = response.optString("planName");
                            price = response.optString("price");
                            planText = response.optString("planText");

                            text_premium.setText(planName);
                            text_subPremium.setText(planText);
                            text_subPrice.setText(price);
//                            dialog.dismiss();

                        } catch (Exception e) {
                            e.printStackTrace();
                            Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();
//                            dialog.dismiss();

                        }
                    }

                }
            }

            @Override
            public void onError(ANError anError) {
                Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();
//                dialog.dismiss();

            }
        });
    }

    private void intializeViews() {
        text_subClassic = view.findViewById(R.id.text_subClassic);
        text_subcription = view.findViewById(R.id.text_subcription);
        text_subPrice = view.findViewById(R.id.text_subPrice);
        text_premium = view.findViewById(R.id.text_premium);
        text_subPremium = view.findViewById(R.id.text_subPremium);
        layout_subClassic = view.findViewById(R.id.layout_subClassic);
        layout_subPremium = view.findViewById(R.id.layout_subPremium);


        ed_subPostCode = view.findViewById(R.id.ed_subPostCode);
        ed_subCardNumber = view.findViewById(R.id.ed_subCardNumber);
        ed_subExpiryDate = view.findViewById(R.id.ed_subExpiryDate);
        ed_subCVC = view.findViewById(R.id.ed_subCVC);
        btn_subSave = view.findViewById(R.id.btn_subSave);


    }

}
