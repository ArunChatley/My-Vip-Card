package com.appzilla.myvipcard.Corporate.User;


import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.app.feng.fixtablelayout.FixTableLayout;
import com.appzilla.myvipcard.Corporate.User.UserBean;
import com.appzilla.myvipcard.Admin.Coupons.FixTableAdapter;
import com.appzilla.myvipcard.R;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 */
public class UserFragment extends Fragment {

    private View view;
    private FixTableLayout fixTableLayout;
    private Context context;
    private List<UserBean> data = new ArrayList<UserBean>();

    private String couponCode,discount,type,createBy,status,mycouponCode,couponValue,radioFix,radioPercentage,uses;
    public String[] title = {"Code","Status","Name","Action"};


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public UserFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_user, container, false);

        fixTableLayout = view.findViewById(R.id.fixTableLayout);

        final ProgressDialog dialog = new ProgressDialog(context,R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                dialog.dismiss();
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));
                data.add(new UserBean("TASTY50","active","Jhon","un-suspended"));

                final UserTableAdapter fixTableAdapter = new UserTableAdapter(title,data);
                fixTableLayout.setAdapter(fixTableAdapter);


            }
        }, 3000);


        return view;
    }

}
