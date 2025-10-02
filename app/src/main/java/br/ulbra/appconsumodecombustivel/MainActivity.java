package br.ulbra.appconsumodecombustivel;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText txtNomeVeiculo, txtNumeroPlaca, txtDistancia, txtConsumo, txtPreco, txtQuantCombustivel, txtCustoViagem;
    Button btnCalcular;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNomeVeiculo = findViewById(R.id.edtNomeVeiculo);
        txtNumeroPlaca = findViewById(R.id.edtNumeroPlaca);
        txtDistancia = findViewById(R.id.edtDistancia);
        txtConsumo = findViewById(R.id.edtConsumo);
        txtPreco = findViewById(R.id.edtPreco);
        txtQuantCombustivel = findViewById(R.id.edtQuantCombustivel);
        txtCustoViagem = findViewById(R.id.edtCustoViagem);

        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                double distancia = Double.parseDouble(txtDistancia.getText().toString());
                double consumo = Double.parseDouble(txtConsumo.getText().toString());
                double preco = Double.parseDouble(txtPreco.getText().toString());


                double combustivelNecessario = distancia / consumo;
                double custoViagem = combustivelNecessario * preco;

                txtQuantCombustivel.setText("Total de "+combustivelNecessario+" Litros");
                txtCustoViagem.setText("O custo total é de "+custoViagem+" R$");

            }
        });
    }
}
