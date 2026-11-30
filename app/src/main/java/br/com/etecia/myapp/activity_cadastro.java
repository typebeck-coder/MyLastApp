package br.com.etecia.myapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

public class activity_cadastro extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextInputLayout txtSenha = findViewById(R.id.txtSenha);
        TextInputLayout txtSenha2 = findViewById(R.id.txtSenha2);
        MaterialButton btnCriarConta = findViewById(R.id.btnCriarConta);

        btnCriarConta.setOnClickListener(v -> {
            String senha = txtSenha.getEditText().getText().toString();
            String confirmacao = txtSenha2.getEditText().getText().toString();

            if (senha.equals(confirmacao)) {
                txtSenha2.setError(null);
                Toast.makeText(this, "Conta criada com sucesso!", Toast.LENGTH_SHORT).show();

                finish();
            } else {
                txtSenha2.setError("As senhas não coincidem");
            }
        });
    }
}
