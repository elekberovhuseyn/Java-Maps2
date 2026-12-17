package com.huseynelekber.javamaps2.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.huseynelekber.javamaps2.databinding.RecyclerrowBinding;
import com.huseynelekber.javamaps2.model.Place;
import com.huseynelekber.javamaps2.view.MapsActivity;

import java.util.List;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.ViewHolder> {

    List<Place> placeList;

    public PlaceAdapter(List<Place> placeList) {
        this.placeList = placeList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        RecyclerrowBinding recyclerrowBinding = RecyclerrowBinding.inflate(LayoutInflater.from(parent.getContext()), parent , false);
        return new  ViewHolder(recyclerrowBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.binding.recyclerViewTextView.setText(placeList.get(position).name);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (holder.itemView.getContext() , MapsActivity.class);
                intent.putExtra("information" , "old");
                intent.putExtra("place" , placeList.get(position));
                holder.itemView.getContext().startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return placeList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        RecyclerrowBinding binding;
        public ViewHolder(RecyclerrowBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
