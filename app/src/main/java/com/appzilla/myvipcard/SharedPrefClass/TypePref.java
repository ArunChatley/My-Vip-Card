package com.appzilla.myvipcard.SharedPrefClass;

import android.content.Context;
import android.content.SharedPreferences;

public class TypePref {
    final static String FileName="type_pref";

    public static String readSharedToken(Context context, String type, String type_Value){

        SharedPreferences sharedPreferences=context.getSharedPreferences(FileName,Context.MODE_PRIVATE);
        return sharedPreferences.getString(type,type_Value);

    }

    public static void savedSharedToken(Context context,String type ,String type_Value){

        SharedPreferences sharedPreferences=context.getSharedPreferences(FileName,Context.MODE_PRIVATE);
        SharedPreferences.Editor editor=sharedPreferences.edit();
        editor.putString(type,type_Value);
        editor.commit();
    }


    public static void clearSharedToken(Context context,String access_Token,String type_value){

        SharedPreferences sharedPreferences=context.getSharedPreferences(FileName,Context.MODE_PRIVATE);
        SharedPreferences.Editor editor=sharedPreferences.edit();
        editor.clear();
        editor.commit();

    }

}
