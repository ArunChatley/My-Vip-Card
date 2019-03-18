package com.appzilla.myvipcard.NewUser_Bottom_nav.Location;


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
import android.widget.Toast;
import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.myvipcard.NewUser_Bottom_nav.BottomNavActivity;
import com.appzilla.myvipcard.R;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class Locationfragment extends Fragment {
    private View view;
    private Context context;
    private RecyclerView recylerView_Location;
    private ArrayList<LocationModel> arrayList=new ArrayList<LocationModel>();

    private String shop_name,second_text,discount;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public Locationfragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view=inflater.inflate(R.layout.fragment_locationfragment, container, false);
        // Inflate the layout for this fragment
        recylerView_Location= view.findViewById(R.id.recylerView_Location);


        myLocation();




        return view;
    }



    private void myLocation() {
        final ProgressDialog dialog = new ProgressDialog(context,R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();


        AndroidNetworking.get("https://api.myjson.com/bins/y3vfy")
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        try {
                            JSONArray jsonObject=response.getJSONArray("couponData");
                            for (int i=0;i<=4;i++){

                                shop_name=jsonObject.getJSONObject(i).optString("shop_name");
                                second_text=jsonObject.getJSONObject(i).optString("second_text");
                                discount=jsonObject.getJSONObject(i).optString("discount");
//                    Toast.makeText(context, ""+shop_name, Toast.LENGTH_LONG).show();

                                final LinearLayoutManager layoutManager = new LinearLayoutManager(context);
                                layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                                recylerView_Location.setLayoutManager(layoutManager);

                                LocationAdapter calcAdapter = new LocationAdapter(Vishu(), context);
                                recylerView_Location.setAdapter(calcAdapter);
                            }
                            dialog.dismiss();


                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(context, ""+e.toString(), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        }


                    }

                    @Override
                    public void onError(ANError anError) {
                        Log.i("Error ",""+anError.toString());
                        Toast.makeText(context, ""+anError.toString(), Toast.LENGTH_SHORT).show();
                    }


                });
//

//        final LinearLayoutManager layoutManager = new LinearLayoutManager(context);
//        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
//        recylerView_Location.setLayoutManager(layoutManager);
//
//        LocationAdapter calcAdapter = new LocationAdapter(Vishu(), context);
//        recylerView_Location.setAdapter(calcAdapter);
//
    }

    public ArrayList<LocationModel> Vishu(){

        LocationModel obj1=new LocationModel(shop_name,second_text,discount,R.drawable.pizza);
//        LocationModel obj1=new LocationModel("Halo Skin Care","Halo Skin Care",R.drawable.pizza);
//        LocationModel obj2=new LocationModel("Halo Skin Care","Halo Skin Care",R.drawable.pizza);
//        LocationModel obj3=new LocationModel("Halo Skin Care","Halo Skin Care",R.drawable.pizza);
//        LocationModel obj4=new LocationModel("Halo Skin Care","Halo Skin Care",R.drawable.pizza);
//        LocationModel obj5=new LocationModel("Halo Skin Care","Halo Skin Care",R.drawable.pizza);
//        LocationModel obj6=new LocationModel("Halo Skin Care","Halo Skin Care",R.drawable.pizza);
//        arrayList.add(obj1);
//        arrayList.add(obj2);
//        arrayList.add(obj3);
//        arrayList.add(obj4);
//        arrayList.add(obj5);
//        arrayList.add(obj6);
        arrayList.add(obj1);

        return arrayList;
    }

}
