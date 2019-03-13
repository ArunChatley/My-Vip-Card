package com.appzilla.myvipcard.Corporate.CorporateProfile;


import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.appzilla.myvipcard.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class CorporateProfileFragment extends Fragment {


    public CorporateProfileFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_corporate_profile, container, false);
    }

}
