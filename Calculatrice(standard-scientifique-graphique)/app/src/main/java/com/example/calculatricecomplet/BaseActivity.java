package com.example.calculatricecomplet;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_standard) {
            if (!(this instanceof StandardActivity)) {
                startActivity(new Intent(this, StandardActivity.class));
            }
            return true;
        } else if (id == R.id.action_scientific) {
            if (!(this instanceof ScientificActivity)) {
                startActivity(new Intent(this, ScientificActivity.class));
            }
            return true;
        } else if (id == R.id.action_graphical) {
            if (!(this instanceof GraphicalActivity)) {
                startActivity(new Intent(this, GraphicalActivity.class));
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
