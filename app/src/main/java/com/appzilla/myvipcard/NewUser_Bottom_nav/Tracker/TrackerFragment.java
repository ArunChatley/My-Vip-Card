package com.appzilla.myvipcard.NewUser_Bottom_nav.Tracker;


import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.APIs.Api;
import com.appzilla.myvipcard.R;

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
    private ArrayList<TrackerModel> arrayList=new ArrayList<>();
    private String create_date;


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

        purchaseHistoryListing();

        return view;
    }

    private void purchaseHistoryListing() {

        AndroidNetworking.post(Api.PURCHASE_HISTORY_LISTING)
                .addBodyParameter("access_token", "5c87df1ac1e77-1552408346")
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        if ((response.optString("responseCode")).equals(String.valueOf(200))){
                            try {
                                JSONArray purchaseHistoryListing=response.getJSONArray("purchaseHistoryListing");

                                arrayList.add(new TrackerModel("Date","Location","Spent","Save"));
                                for (int i=0;i<=purchaseHistoryListing.length()-1;i++){

                                     create_date=purchaseHistoryListing.getJSONObject(i).optString("create_date");

                          tracker_recyclerView.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));
                          TrackerAdapter trackerAdapter=new TrackerAdapter(context,trackerArrayList());
                          tracker_recyclerView.setAdapter(trackerAdapter);

                                    Log.i("create_date ",""+create_date);
                                }
                                Toast.makeText(context, ""+response.opt("responseMessage"), Toast.LENGTH_SHORT).show();

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(context, "Something went Wrong", Toast.LENGTH_SHORT).show();
                            }


                        }


                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, ""+anError.toString(), Toast.LENGTH_SHORT).show();

                    }
                });
    }

    private ArrayList<TrackerModel> trackerArrayList() {

        arrayList.add(new TrackerModel(create_date,"?","?","?"));


        return arrayList;
    }


    private void initializeViews() {

        tracker_recyclerView = view.findViewById(R.id.tracker_recyclerView);
        tracker_recyclerView.setNestedScrollingEnabled(false);
    }



}
