package com.example.examenpractico;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    RecyclerView recycler;
    DBHelper db;
    Button btnLoadApi, btnAdd;
    EmpresaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_main);
        super.onCreate(savedInstanceState);

        recycler = findViewById(R.id.recyclerEmpresa);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        btnLoadApi = findViewById(R.id.btnLoadApi);
        btnAdd = findViewById(R.id.btnAdd);
        db = new DBHelper(this);

        loadFromDatabase();

        btnLoadApi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EmpresaService service = RetrofitClient.getInstance().create(EmpresaService.class);
                service.getALLEmpresas().enqueue(new Callback<List<Empresa>>() {
                    @Override
                    public void onResponse(Call<List<Empresa>> call, Response<List<Empresa>> response) {
                        if (response.isSuccessful()) {
                            for (Empresa e : response.body()) {
                                db.insertEmpresa(e.getNombre(), e.getTelefonos(), e.getDomicilios(),
                                        e.getObservaciones(), e.getContacto(),e.getAbreviatura());
                            }
                            loadFromDatabase();
                            Toast.makeText(MainActivity.this, "Cargado desde API", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Empresa>> call, Throwable t) {
                        Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

            }
        });


    }
    private void loadFromDatabase() {
        List<Empresa> list = db.getALLEmpresas();
        adapter = new EmpresaAdapter(this, list, db);
        recycler.setAdapter(adapter);
    }
}