package com.sobral.agenda;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.List;

public class RegistroAdapter extends RecyclerView.Adapter<RegistroAdapter.ViewHolder> {


    private List<Registro> lista;

    public RegistroAdapter(List<Registro> lista) {
        this.lista = lista;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView codigo, assunto, data, descricao;
        //Button btnEditar, btnExcluir;
        ImageButton btnEditar, btnExcluir;
        public ViewHolder(View itemView) {
            super(itemView);

            codigo = itemView.findViewById(R.id.txtCodigo);
            assunto = itemView.findViewById(R.id.txtAssunto);
            data = itemView.findViewById(R.id.txtData);
            descricao = itemView.findViewById(R.id.txtDescricao);
            //btnEditar = itemView.findViewById(R.id.btnEditar);
            //btnExcluir = itemView.findViewById(R.id.btnExcluir);

            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        Registro r = lista.get(position);

        holder.codigo.setText(String.valueOf(r.getCodigo()));
        holder.assunto.setText(r.getAssunto());

        // FORMATAR DATA (IMPORTANTE)
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        holder.data.setText(sdf.format(r.getDataEvento()));

        holder.descricao.setText(r.getDescricao());

        //Botão Excluir
        holder.btnExcluir.setOnClickListener(v -> {

            db.collection("registro")
                    .document("" + r.getId())
                    .delete()
                    .addOnSuccessListener(aVoid -> {
                        lista.remove(position);
                        notifyItemRemoved(position);
                    });
        });

        //Botão Editar
        holder.btnEditar.setOnClickListener(v -> {

            Intent intent = new Intent(v.getContext(), CadastrarActivity.class);

            intent.putExtra("id", r.getId());
            intent.putExtra("codigo", r.getCodigo());
            intent.putExtra("data", r.getDataEvento());
            intent.putExtra("assunto", r.getAssunto());
            intent.putExtra("descricao", r.getDescricao());

            v.getContext().startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}//fim da classe