package com.example.examenpractico;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;


public class EmpresaAdapter extends RecyclerView.Adapter<EmpresaAdapter.ViewHolder> {
    private List<Empresa>empresaList;
    private Context context;
    private DBHelper db;

    public EmpresaAdapter(Context context, List<Empresa> emojiList, DBHelper db) {
        this.context = context;
        this.empresaList = emojiList;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empresa, parent, false);
        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Empresa e = empresaList.get(position);
        holder.txtName.setText(e.getNombre());

        holder.btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(context, AddEmpresaActivity.class);
            i.putExtra("id", e.getId());
            i.putExtra("name", e.getNombre());
            i.putExtra("telefonos", e.getTelefonos());
            i.putExtra("domicilios", e.getDomicilios());
            i.putExtra("observaciones", e.getObservaciones());
            i.putExtra("contacto", e.getContacto());
            i.putExtra("abreviatura", e.getAbreviatura());
            context.startActivity(i);
        });

        holder.btnDelete.setOnClickListener(v -> {
            db.DeleteEmoji(e.getId());
            empresaList.remove(position);
            notifyItemRemoved(position);
        });
    }

    @Override
    public int getItemCount() {
        return empresaList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName;
        Button btnEdit, btnDelete;

        public ViewHolder(View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
