package com.example.examenpractico;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddEmpresaActivity extends AppCompatActivity {

    EditText txtName, txtTelefono, txtDomicilio, txtObervaciones, txtContacto, txtAbreviatura;
    Button btnSave;

    DBHelper db;
    int id = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_empresa);

        txtName.findViewById(R.id.txtName);
        txtTelefono.findViewById(R.id.txtTelefono);
        txtDomicilio.findViewById(R.id.txtDomicilio);
        txtObervaciones.findViewById(R.id.txtObervaciones);
        txtContacto.findViewById(R.id.txtContacto);
        txtAbreviatura.findViewById(R.id.txtAbreviatura);
        btnSave.findViewById(R.id.btnSave);
        db =new DBHelper(this);

        if (getIntent().hasExtra("id")) {
            id = getIntent().getIntExtra("id", -1);
            txtName.setText(getIntent().getStringExtra("nombre"));
            txtTelefono.setText(getIntent().getStringExtra("telefono"));
            txtDomicilio.setText(getIntent().getStringExtra("domicilio"));
            txtObervaciones.setText(getIntent().getStringExtra("observaciones"));
            txtContacto.setText(getIntent().getStringExtra("contacto"));
            txtAbreviatura.setText(getIntent().getStringExtra("abreviatura"));

        }
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (id == -1)
                    db.insertEmpresa(txtName.getText().toString(), txtTelefono.getText().toString(),
                            txtDomicilio.getText().toString(), txtObervaciones.getText().toString(), txtContacto.getText().toString(), txtAbreviatura.getText().toString());
                else
                    db.updateEmpresa(id, txtName.getText().toString(),txtTelefono.getText().toString(),
                            txtDomicilio.getText().toString(), txtObervaciones.getText().toString(), txtContacto.getText().toString(), txtAbreviatura.getText().toString());
                finish();
            }
        });
    }
}