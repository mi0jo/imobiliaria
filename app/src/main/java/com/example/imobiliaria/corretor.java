package com.example.imobiliaria;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class corretor extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_corretor);

        // Ajusta os insets da tela (barra de status, navegação etc.)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView imgMenu = findViewById(R.id.imgMenu);


        imgMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(corretor.this, v);
                popup.getMenuInflater().inflate(R.menu.menu, popup.getMenu());

                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        int itemId = item.getItemId();

                        if (itemId == R.id.cadastrar) {
                            Intent intent = new Intent(corretor.this, cadastroimovel.class);
                            startActivity(intent);
                            return true;
                        } else if (itemId == R.id.gerenciar) {
                            Intent intent = new Intent(corretor.this, gerenciarimoveis.class);
                            startActivity(intent);
                            return true;
                        } else if (itemId == R.id.agenda) {
                            Intent intent = new Intent(corretor.this, agenda.class);
                            startActivity(intent);
                            return true;
                        }
                        return false;
                    }
                });

                popup.show();
            }
        });
    }
    public void login(View v) {
        Intent intent = new Intent(corretor.this, login.class);
        startActivity(intent);
    }
    public void cadastro(View v) {
        Intent intent = new Intent(corretor.this, cadastro.class);
        startActivity(intent);
    }
}