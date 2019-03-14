package com.appzilla.myvipcard.Admin.Coupons;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.appzilla.myvipcard.R;
import java.util.List;

public class CouponAdapter extends RecyclerView.Adapter<CouponAdapter.MyViewHolder> {
    private List<CouponModel> couponlist;
    private LayoutInflater inflater;
    private Context context;
    private View view;

    public CouponAdapter() {
    }

    public CouponAdapter(List<CouponModel> couponlist, Context context) {
        this.couponlist = couponlist;
        this.context = context;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.view_coupon,null,false);
        CouponAdapter.MyViewHolder coMyViewHolder=new CouponAdapter.MyViewHolder(view);

        return coMyViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int i) {

        holder.vc_code.setText(couponlist.get(i).getCode());
        holder.vc_discount.setText(couponlist.get(i).getDiscount());
        holder.vc_type.setText(couponlist.get(i).getType());
        holder.vc_uses.setText(couponlist.get(i).getUses());
        holder.vc_status.setText(couponlist.get(i).getStatus());
        holder.vc_action.setText(couponlist.get(i).getAction());

    }

    @Override
    public int getItemCount() {
        return couponlist.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{
       TextView vc_code,vc_discount,vc_type,vc_uses,vc_status,vc_action;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            vc_code=itemView.findViewById(R.id.vc_code);
            vc_discount=itemView.findViewById(R.id.vc_discount);
            vc_type=itemView.findViewById(R.id.vc_type);
            vc_uses=itemView.findViewById(R.id.vc_uses);
            vc_status=itemView.findViewById(R.id.vc_status);
            vc_action=itemView.findViewById(R.id.vc_action);


        }
    }
}
