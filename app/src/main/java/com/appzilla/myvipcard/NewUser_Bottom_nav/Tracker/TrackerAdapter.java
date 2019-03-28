package com.appzilla.myvipcard.NewUser_Bottom_nav.Tracker;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.appzilla.myvipcard.R;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class TrackerAdapter extends RecyclerView.Adapter<TrackerAdapter.TrackerViewHolder> {

    private Context context;
    private ArrayList<TrackerModel> arrayList;
    private LayoutInflater inflater;
    private View view;


    public TrackerAdapter(Context context, ArrayList<TrackerModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public TrackerViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {

        view = inflater.inflate(R.layout.tracker_view, null, false);
        TrackerAdapter.TrackerViewHolder viewHolder = new TrackerAdapter.TrackerViewHolder(view);

        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull TrackerViewHolder trackerViewHolder, int i) {

        trackerViewHolder.tracker_date.setText(arrayList.get(i).getDate_text());
        trackerViewHolder.tracker_location.setText(arrayList.get(i).getLocation_text());
        trackerViewHolder.tracker_spent.setText(arrayList.get(i).getSpent_text());
        trackerViewHolder.tracker_saved.setText(arrayList.get(i).getSaved_text());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class TrackerViewHolder extends RecyclerView.ViewHolder {

        TextView tracker_date, tracker_location, tracker_spent, tracker_saved;


        public TrackerViewHolder(@NonNull View itemView) {
            super(itemView);

            tracker_date = itemView.findViewById(R.id.tracker_date);
            tracker_location = itemView.findViewById(R.id.tracker_location);
            tracker_spent = itemView.findViewById(R.id.tracker_spent);
            tracker_saved = itemView.findViewById(R.id.tracker_saved);
        }
    }
}
