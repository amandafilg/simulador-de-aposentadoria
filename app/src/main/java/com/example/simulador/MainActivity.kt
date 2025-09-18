package com.example.simulador

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simulador.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_main)
        setContentView(binding.root)

        //Dados para o sppiner
        val items = listOf("Masculino","Feminino")

        //Configurando o adapter
        val adapter = ArrayAdapter(this,android.R.layout.simple_spinner_item,items)

        //Jogou o adapter dentro do componente
        binding.spinner.adapter = adapter

        //falta idade negativa e melhorar o XML

        binding.btnCalcular.setOnClickListener {
            val sexoSelecionado = binding.spinner.selectedItem as String
            val idade = binding.editTesteIdade.text.toString().toLongOrNull()
            var resultado: Long
            if (idade != null){
                if(sexoSelecionado.trim()=="Masculino"){
                    resultado = 65 - idade
                } else{
                    resultado = 62 - idade
                }
                if (resultado <= 0){
                    binding.textviewResultado.text="Você já pode se aposentar."
                }else if (resultado.toInt() == 1){
                    binding.textviewResultado.text = "Falta $resultado ano para você se aposentar."
                } else {
                    binding.textviewResultado.text = "Faltam $resultado anos para você se aposentar."
                    }
                } else{
                    binding.textviewResultado.text="Informe uma idade."
            }
        }
    }
}
