package com.example.ebol_appdev;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ebol_appdev.databinding.ItemStationCardBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StationAdapter extends RecyclerView.Adapter<StationAdapter.StationViewHolder> {

    public interface OnStationClickListener {
        void onStationClick(Workstation station);
    }

    private static final int COLOR_READY = Color.parseColor("#1B8A3E");
    private static final int COLOR_NEEDS_CHECK = Color.parseColor("#C77D00");
    private static final int COLOR_ISSUE_LOGGED = Color.parseColor("#C62828");
    private static final int COLOR_DEFAULT = Color.parseColor("#111111");

    private final List<Workstation> items = new ArrayList<>();
    private final OnStationClickListener listener;

    public StationAdapter(OnStationClickListener listener) {
        this.listener = listener;
    }

    @SuppressWarnings("NotifyDataSetChanged")
    public void setItems(List<Workstation> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStationCardBinding rowBinding = ItemStationCardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new StationViewHolder(rowBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull StationViewHolder holder, int position) {
        Workstation station = items.get(position);
        Context context = holder.itemView.getContext();
        String status = station.getStatus() != null ? station.getStatus() : "";

        holder.binding.tvCardStationName.setText(
                context.getString(R.string.card_station_room_format,
                        station.getStationCode(), station.getLabRoom()));
        holder.binding.tvCardStatus.setText(
                context.getString(R.string.card_status_format, status));
        holder.binding.tvCardStatus.setTextColor(getStatusColor(status));
        holder.binding.tvCardNote.setText(station.getIssueNote());
        holder.itemView.setOnClickListener(v -> listener.onStationClick(station));
    }

    private int getStatusColor(String status) {
        String normalized = status.trim().toLowerCase(Locale.ROOT);
        switch (normalized) {
            case "ready":
                return COLOR_READY;
            case "needs check":
                return COLOR_NEEDS_CHECK;
            case "issue logged":
                return COLOR_ISSUE_LOGGED;
            default:
                return COLOR_DEFAULT;
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class StationViewHolder extends RecyclerView.ViewHolder {
        private final ItemStationCardBinding binding;

        StationViewHolder(ItemStationCardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}