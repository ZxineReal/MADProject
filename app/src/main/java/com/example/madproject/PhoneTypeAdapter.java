package com.example.madproject;

import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PhoneTypeAdapter extends RecyclerView.Adapter<PhoneTypeAdapter.ViewHolder> {

    List<PhoneType> list;
    PhoneTypeActivity activity;

    public PhoneTypeAdapter(List<PhoneType> list, PhoneTypeActivity activity) {
        this.list = list;
        this.activity = activity;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txt;

        public ViewHolder(View v) {
            super(v);
            txt = v.findViewById(android.R.id.text1);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup p, int v) {
        View view = LayoutInflater.from(p.getContext())
                .inflate(android.R.layout.simple_list_item_1, p, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int pos) {
        PhoneType t = list.get(pos);
        h.txt.setText(t.name);

        h.itemView.setOnClickListener(v -> activity.edit(pos));

        h.itemView.setOnLongClickListener(v -> {
            list.remove(pos);
            notifyItemRemoved(pos);
            notifyItemRangeChanged(pos, list.size());
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}