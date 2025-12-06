package com.example.aplikasiinventaris;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.VH> {
    private List<Barang> items = new ArrayList<>();
    private OnItemClick listener;

    public BarangAdapter(ListBarangActivity listBarangActivity) {
    }

    interface OnItemClick { void onClick(Barang b); }
    public void setOnItemClick(OnItemClick l) { this.listener = l; }

    public void submit(List<Barang> data) {
        items.clear();
        if (data != null) items.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_barang, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        Barang b = items.get(pos);
        h.tvNama.setText(b.getNama());
        h.tvInfo.setText("Jumlah: " + b.getJumlah() + " • Lokasi: " + b.getLokasi());
        h.itemView.setOnClickListener(v -> { if (listener != null) listener.onClick(b); });
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvNama, tvInfo;
        VH(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvInfo = itemView.findViewById(R.id.tvInfo);
        }
    }
}

