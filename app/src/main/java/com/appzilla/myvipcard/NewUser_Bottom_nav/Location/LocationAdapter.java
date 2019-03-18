package com.appzilla.myvipcard.NewUser_Bottom_nav.Location;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.appzilla.myvipcard.R;

import java.util.ArrayList;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.MyViewHolder> {
    private ArrayList<LocationModel> arrayList;
    private LayoutInflater inflater;
    private Context context;
    private  View view;

    public LocationAdapter() {
    }

    public LocationAdapter(ArrayList<LocationModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view= inflater.inflate(R.layout.view_location,null,false);
        LocationAdapter.MyViewHolder myViewHolder=new LocationAdapter.MyViewHolder(view);

        return myViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        holder.imageView.setImageResource(arrayList.get(position).getAuthorImage());
        holder.text_LocationOne.setText(arrayList.get(position).getText_locationOne());
        holder.text_Locationtwo.setText(arrayList.get(position).getText_locationTwo());
        holder.text_Locationthree.setText(arrayList.get(position).getText_locationThree());


    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{

        ImageView imageView;
        TextView text_LocationOne,text_Locationtwo,text_Locationthree;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView=itemView.findViewById(R.id.imgView);
            text_LocationOne=itemView.findViewById(R.id.text_LocationOne);
            text_Locationtwo=itemView.findViewById(R.id.text_Locationtwo);
            text_Locationthree=itemView.findViewById(R.id.text_Locationthree);

        }


    }
}
