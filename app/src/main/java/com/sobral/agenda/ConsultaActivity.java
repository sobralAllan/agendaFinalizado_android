package com.sobral.agenda;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class ConsultaActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private RegistroAdapter adapter;
    private List<Registro> lista = new ArrayList<>();
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consulta);

        recycler = findViewById(R.id.recyclerRegistros);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        adapter = new RegistroAdapter(lista);
        recycler.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        carregarDados();
    }

    private void carregarDados() {

        db.collection("registro")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    lista.clear();

                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        Registro r = doc.toObject(Registro.class);
                        r.setId(Integer.parseInt(doc.getId()));
                        lista.add(r);
                    }

                    adapter.notifyDataSetChanged();
                });
    }
}//fim da classe