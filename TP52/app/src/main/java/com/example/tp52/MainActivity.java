package com.example.tp52;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public  class MainActivity extends AppCompatActivity {
    LinearLayout first;
    TextView myText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        first = findViewById(R.id.first);
        myText = findViewById(R.id.myText);
        registerForContextMenu(first);
        registerForContextMenu(myText);
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();
        int viewId = v.getId();

        if (viewId == R.id.first) {
            menu.setHeaderTitle("Menu du  LinearLayout");
            inflater.inflate(R.menu.menu1, menu);
        } else if (viewId == R.id.myText) {
            menu.setHeaderTitle("Menu du TextView");
            inflater.inflate(R.menu.menu2, menu);
        }
    }
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.red) {
            first.setBackgroundResource(R.color.red);
            Toast.makeText(MainActivity.this, "Couleur: Red", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.yellow) {
            first.setBackgroundResource(R.color.yellow);
            Toast.makeText(MainActivity.this, "Couleur: Yellow", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.dp1) {
            myText.setTextSize(12);
            Toast.makeText(this, "Taille: 12 dp", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.dp2) {
            myText.setTextSize(14);
            Toast.makeText(this, "Taille: 14 dp", Toast.LENGTH_SHORT).show();
            return true;
        } else {
            return super.onContextItemSelected(item);
        }
    }
}