package com.example.masima16;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Simple calculator activity with a context menu triggered by a long press on the result view.
 */
public class MainActivity extends AppCompatActivity {

    private final int Plus = 1;
    private final int Minus = 2;
    private final int Multiple = 3;
    private final int Divide = 4;

    private EditText startNum;
    private EditText step;
    private TextView result;

    /**
     * Initializes the views, registers the result view for a context menu,
     * and restores the saved result text if available.
     *
     * @param savedInstanceState previously saved instance state, or {@code null}
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        startNum = findViewById(R.id.StartNum);
        step = findViewById(R.id.Step);
        result = findViewById(R.id.resultText);

        registerForContextMenu(result);

        if (savedInstanceState != null) {
            result.setText(savedInstanceState.getString("savedResult", "תוצאה: (לחץ לחיצה ארוכה לבחירת פעולה)"));
        }
    }

    /**
     * Saves the current result text across configuration changes such as screen rotation.
     *
     * @param outState bundle used to store instance state data
     */
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("savedResult", result.getText().toString());
    }

    /**
     * Creates the context menu with the four basic arithmetic operations.
     *
     * @param menu     the context menu being built
     * @param v        the view that was long-clicked
     * @param menuInfo extra information about the triggered context menu
     */
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("בחר ");
        menu.add(0, Plus, 0, "+");
        menu.add(0, Minus, 1, "-");
        menu.add(0, Multiple, 2, "*");
        menu.add(0, Divide, 3, "/");
    }

    /**
     * Validates the inputs, performs the selected operation, and displays the result.
     *
     * @param item the selected context menu item
     * @return {@code true} if the action was handled, otherwise delegates to super
     */
    @SuppressLint("SetTextI18n")
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        String s1 = startNum.getText().toString().trim();
        String s2 = step.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            result.setText("שגיאה: יש להזין שני מספרים.");
            return true;
        }

        double num1, num2;
        try {
            num1 = Double.parseDouble(s1);
            num2 = Double.parseDouble(s2);
        } catch (NumberFormatException e) {
            result.setText("שגיאה: קלט לא תקין.");
            return true;
        }

        int id = item.getItemId();
        if (id == Plus) {
            result.setText("תוצאה: " + num1 + " + " + num2 + " = " + (num1 + num2));
            return true;
        } else if (id == Minus) {
            result.setText("תוצאה: " + num1 + " - " + num2 + " = " + (num1 - num2));
            return true;
        } else if (id == Multiple) {
            result.setText("תוצאה: " + num1 + " * " + num2 + " = " + (num1 * num2));
            return true;
        } else if (id == Divide) {
            if (num2 == 0) {
                result.setText("שגיאה: לא ניתן לחלק באפס.");
            } else {
                result.setText("תוצאה: " + num1 + " / " + num2 + " = " + (num1 / num2));
            }
            return true;
        }

        return super.onContextItemSelected(item);
    }
}