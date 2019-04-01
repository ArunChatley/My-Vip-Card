package com.appzilla.myvipcard.NewUser_Bottom_nav.Tracker;


import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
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
import com.appzilla.myvipcard.Login.LoginActivity;
import com.appzilla.myvipcard.R;
import com.appzilla.myvipcard.SharedPrefClass.ShredPref;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Date;

/**
 * A simple {@link Fragment} subclass.
 */
public class TrackerFragment extends Fragment {

    private Context context;
    private View view;
    private RecyclerView tracker_recyclerView;
    private ArrayList<TrackerModel> arrayList = new ArrayList<>();
    private String create_date, value_of_product, discount, Monthpvalue, Monthdiscountvalue, yearpValue,
            yeardiscountvalue, productValue, discountValue,myAccessToken;
    private TextView saved_mValue, saved_mDiscount, saved_yValue, saved_yDiscount;
    private EditText ed_valueProduct, ed_discount;
    private Button btn_addTracker;



    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public TrackerFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_tracker, container, false);

        initializeViews();

        myAccessToken= ShredPref.readSharedToken(context,"accessToken",null);


        purchaseHistoryListing();

        btn_addTracker.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                productValue = ed_valueProduct.getText().toString();
                discountValue = ed_discount.getText().toString();
                addPurchaseHistory();

                ed_valueProduct.setText("");
                ed_discount.setText("");

            }
        });

        return view;
    }

    private void addPurchaseHistory() {

        AndroidNetworking.post(Api.ADD_PURCHASE_HISTORY)
                .addBodyParameter("access_token",myAccessToken)
                .addBodyParameter("valueOfProduct", productValue)
                .addBodyParameter("disount", discountValue)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if ((response.optString("responseCode").equals(String.valueOf(200)))) {
                            Toast.makeText(context, "" + response.optString("responseMessage"), Toast.LENGTH_SHORT).show();

                        }

                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show();


                    }
                });
    }

    private void purchaseHistoryListing() {
        final ProgressDialog dialog = new ProgressDialog(context, R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();

        AndroidNetworking.post(Api.PURCHASE_HISTORY_LISTING)
                .addBodyParameter("access_token", myAccessToken)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if ((response.optString("responseCode")).equals(String.valueOf(200))) {
                            try {
                                JSONArray purchaseHistoryListing = response.getJSONArray("purchaseHistoryListing");

                                arrayList.add(new TrackerModel("Date", "Spent", "Save"));
                                for (int i = 0; i <= purchaseHistoryListing.length() - 1; i++) {

                                    create_date = purchaseHistoryListing.getJSONObject(i).optString("create_date");
                                    value_of_product = purchaseHistoryListing.getJSONObject(i).optString("value_of_product");
                                    discount = purchaseHistoryListing.getJSONObject(i).optString("discount");

                                    tracker_recyclerView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
                                    TrackerAdapter trackerAdapter = new TrackerAdapter(context, trackerArrayList());
                                    tracker_recyclerView.setAdapter(trackerAdapter);

                                    Log.i("create_date ", "" + create_date);
                                }
//////////////////////////////////////////////////////////////////////// ////////////////////////////////////////////////////////////////////////
                                JSONObject monthValue = response.getJSONObject("monthValue");
                                Monthpvalue = monthValue.getString("Monthdiscountvalue");
                                Monthdiscountvalue = monthValue.getString("countVal");
                                saved_mValue.setText(Monthpvalue);
                                saved_mDiscount.setText(Monthdiscountvalue);

//////////////////////////////////////////////////////////////////////// ////////////////////////////////////////////////////////////////////////


                                JSONObject yearValue = response.getJSONObject("yearValue");
                                yearpValue = yearValue.getString("Monthdiscountvalue");
                                yeardiscountvalue = yearValue.getString("countVal");
                                saved_yValue.setText(yearpValue);
                                saved_yDiscount.setText(yeardiscountvalue);

                                Toast.makeText(context, "" + response.opt("responseMessage"), Toast.LENGTH_SHORT).show();

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(context, "Something went Wrong", Toast.LENGTH_SHORT).show();
                            }

                            dialog.dismiss();
                        } else {
                            Toast.makeText(context, "Check your internet connection", Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        }


                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, "" + anError.toString(), Toast.LENGTH_SHORT).show();
                        dialog.dismiss();

                    }
                });
    }

    private ArrayList<TrackerModel> trackerArrayList() {

        arrayList.add(new TrackerModel(create_date, value_of_product, discount));


        return arrayList;
    }


    private void initializeViews() {

        tracker_recyclerView = view.findViewById(R.id.tracker_recyclerView);
        //        tracker_recyclerView.setNestedScrollingEnabled(false);

        saved_mValue = view.findViewById(R.id.saved_mValue);
        saved_mDiscount = view.findViewById(R.id.saved_mDiscount);

        saved_yValue = view.findViewById(R.id.saved_yValue);
        saved_yDiscount = view.findViewById(R.id.saved_yDiscount);

        ed_valueProduct = view.findViewById(R.id.ed_valueProduct);
        ed_discount = view.findViewById(R.id.ed_discount);
        btn_addTracker = view.findViewById(R.id.btn_addTracker);
    }


}
