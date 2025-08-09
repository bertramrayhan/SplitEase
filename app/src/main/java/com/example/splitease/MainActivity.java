package com.example.splitease;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText tagihanInput;
    Button btnHitung, btnReset;
    RadioGroup groupTips;
    TextView jumlahTipText, totalTagihanText;
    Locale localeID = new Locale("in", "ID");
    NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(localeID);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tagihanInput = findViewById(R.id.tagihanInput);
        btnHitung = findViewById(R.id.btnHitung);
        btnReset = findViewById(R.id.btnReset);
        groupTips = findViewById(R.id.groupTips);
        jumlahTipText = findViewById(R.id.jumlahTip);
        totalTagihanText = findViewById(R.id.totalTagihan);

        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                Log.d("MainActivity", "Tombol hitung diklik");
                String tagihanString = tagihanInput.getText().toString().trim();
                if(!tagihanString.isEmpty() && groupTips.getCheckedRadioButtonId() != -1){
                    double jumlahTagihan = Double.parseDouble(tagihanString);

                    RadioButton radioBtnTip = findViewById(groupTips.getCheckedRadioButtonId());
                    String persentaseTipString = radioBtnTip.getText().toString();
                    int persentaseTip = Integer.parseInt(persentaseTipString.replace("%", ""));

                    double jumlahTip = hitungTip(jumlahTagihan, persentaseTip);
                    jumlahTipText.setText(formatRupiah(jumlahTip));

                    double totalTagihan = jumlahTagihan + jumlahTip;
                    totalTagihanText.setText(formatRupiah(totalTagihan));
                }else {
                    if (tagihanString.isEmpty()) {
                        Toast.makeText(MainActivity.this, "Tagihan tidak boleh kosong", Toast.LENGTH_SHORT).show();
                    }else if(groupTips.getCheckedRadioButtonId() == -1){
                        Toast.makeText(MainActivity.this, "Silahkan pilih persentase tips", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                tagihanInput.setText("");
                groupTips.clearCheck();
                jumlahTipText.setText("Rp 0,00");
                totalTagihanText.setText("Rp 0,00");
            }
        });
    }

    private double hitungTip(double jumlahTagihan, int persentaseTip){
        return (double) (jumlahTagihan * persentaseTip) / 100;
    }

    private String formatRupiah(double uang){
        return formatRupiah.format(uang);
    }
}