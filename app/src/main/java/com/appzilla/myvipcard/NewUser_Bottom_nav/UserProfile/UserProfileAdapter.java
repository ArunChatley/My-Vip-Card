package com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.appzilla.myvipcard.R;

import java.util.ArrayList;

public class UserProfileAdapter extends RecyclerView.Adapter<UserProfileAdapter.UserProfileViewHolder> {

    private Context context;
    private ArrayList<UserProfileModel> arrayList;
    private LayoutInflater inflater;
    private View view;


    public UserProfileAdapter(Context context, ArrayList<UserProfileModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public UserProfileViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.user_profile_view,null,false);
        UserProfileAdapter.UserProfileViewHolder viewHolder=new UserProfileAdapter.UserProfileViewHolder(view);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull UserProfileViewHolder userProfileViewHolder, int i) {

        userProfileViewHolder.textUs_Date.setText(arrayList.get(i).getTextDate());
        userProfileViewHolder.textUs_amount.setText(arrayList.get(i).getTextAmount());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class UserProfileViewHolder extends RecyclerView.ViewHolder{

        TextView textUs_Date,textUs_amount;

        public UserProfileViewHolder(@NonNull View itemView) {
            super(itemView);

            textUs_Date=itemView.findViewById(R.id.textUs_Date);
            textUs_amount=itemView.findViewById(R.id.textUs_amount);
        }
    }
}
