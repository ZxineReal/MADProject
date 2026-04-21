package com.example.madproject;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AccessoryAdapter extends RecyclerView.Adapter<AccessoryAdapter.ViewHolder> {

    private List<Accessory> list;
    private Context context;
    private MainActivity main;

    public AccessoryAdapter(Context context, List<Accessory> list, MainActivity main) {
        this.context = context;
        this.list = list;
        this.main = main;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtDesc, txtType;

        public ViewHolder(View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtDesc = itemView.findViewById(R.id.txtDesc);
            txtType = itemView.findViewById(R.id.txtType);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_accessory, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Accessory a = list.get(position);

        holder.txtName.setText(a.name);
        holder.txtDesc.setText(a.description);
        holder.txtType.setText("Loại: " + a.type.name + " | Hãng: " + a.type.brand);

        holder.itemView.setOnClickListener(v -> {
            main.editAccessory(position);
        });

        holder.itemView.setOnLongClickListener(v -> {
            list.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, list.size());
            main.showTop();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}