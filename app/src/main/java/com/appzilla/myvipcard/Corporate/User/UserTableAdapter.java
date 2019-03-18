package com.appzilla.myvipcard.Corporate.User;

import android.widget.TextView;

import com.app.feng.fixtablelayout.inter.IDataAdapter;
import com.appzilla.myvipcard.Admin.Coupons.DataBean;

import java.util.List;

public class UserTableAdapter implements IDataAdapter {

    public String[] titles;

    public List<UserBean> data;

    public UserTableAdapter() {
    }


    public UserTableAdapter(String[] titles, List<UserBean> data) {
        this.titles = titles;
        this.data = data;
    }

    public void setData(List<UserBean> data) {
        this.data = data;
    }

    @Override
    public String getTitleAt(int pos) {
        return titles[pos];
    }

    @Override
    public int getTitleCount() {
        return titles.length;
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    @Override
    public void convertData(int position, List<TextView> bindViews) {
        UserBean dataBean = data.get(position);

        bindViews.get(0)
                .setText(dataBean.id);
        bindViews.get(1)
                .setText(dataBean.data1);
        bindViews.get(2)
                .setText(dataBean.data2);
        bindViews.get(3)
                .setText(dataBean.data3);

    }

    @Override
    public void convertLeftData(int position, TextView bindView) {
        bindView.setText(data.get(position).id);
    }

}
