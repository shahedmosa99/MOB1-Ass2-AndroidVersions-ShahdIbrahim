package com.example.androidversions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidversions.databinding.VersionItemBinding;

import java.util.ArrayList;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.VersionViewHolder> {

    private Context context;
    private ArrayList<AndroidVersion> versionList;

    public VersionAdapter(Context context, ArrayList<AndroidVersion> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        VersionItemBinding itemBinding = VersionItemBinding
                .inflate(LayoutInflater.from(context), parent, false);
        return new VersionViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion item = versionList.get(position);
        holder.itemBinding.imageVersion.setImageResource(item.imageResId);
        holder.itemBinding.textCodeName.setText(item.codeName);
        holder.itemBinding.textVersion.setText(item.version);

        if (position % 2 == 0) {
            holder.itemBinding.getRoot().setCardBackgroundColor(context.getColor(R.color.even_row));
        } else {
            holder.itemBinding.getRoot().setCardBackgroundColor(context.getColor(R.color.odd_row));
        }

        holder.itemBinding.getRoot().setOnClickListener(view -> {
            String message = "You selected: " + item.codeName + " (" + item.version + ")";
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {

        private final VersionItemBinding itemBinding;

        public VersionViewHolder(VersionItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
