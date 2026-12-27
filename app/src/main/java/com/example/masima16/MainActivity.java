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
 * מחשבון פשוט עם תפריט הקשר בלחיצה ארוכה על שדה התוצאה.
 */
public class MainActivity extends AppCompatActivity {

    private static final int OP_PLUS = 1;
    private static final int OP_MINUS = 2;
    private static final int OP_MUL = 3;
    private static final int OP_DIV = 4;

    private EditText startNum;
    private EditText step;
    private TextView result;

    /**
     * מאתחל את השדות ורושם את שדה התוצאה לתפריט הקשר.
     *
     * @param savedInstanceState מצב שמור של המסך
     */
    @SuppressLint("MissingInflatedId")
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
     * שומר את טקסט התוצאה בעת סיבוב מסך.
     *
     * @param outState אובייקט לשמירת נתונים
     */
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("savedResult", result.getText().toString());
    }

    /**
     * יוצר את תפריט ההקשר עם ארבע פעולות החשבון.
     *
     * @param menu תפריט ההקשר
     * @param v הרכיב שנלחץ לחיצה ארוכה
     * @param menuInfo מידע נוסף על הלחיצה
     */
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("בחר פעולה");
        menu.add(0, OP_PLUS, 0, "+");
        menu.add(0, OP_MINUS, 1, "-");
        menu.add(0, OP_MUL, 2, "*");
        menu.add(0, OP_DIV, 3, "/");
    }

    /**
     * מבצע את הפעולה שנבחרה ומציג את המספרים והתוצאה.
     *
     * @param item הפריט שנבחר בתפריט
     * @return true אם הפעולה טופלה
     */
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
        if (id == OP_PLUS) {
            result.setText("תוצאה: " + num1 + " + " + num2 + " = " + (num1 + num2));
            return true;
        } else if (id == OP_MINUS) {
            result.setText("תוצאה: " + num1 + " - " + num2 + " = " + (num1 - num2));
            return true;
        } else if (id == OP_MUL) {
            result.setText("תוצאה: " + num1 + " * " + num2 + " = " + (num1 * num2));
            return true;
        } else if (id == OP_DIV) {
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