package com.skelterzw.vpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;
    EditText server, port, username, password;
    Spinner protocol;
    TextView status;

    int white = Color.WHITE;
    int green = Color.rgb(0, 190, 110);

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(28, 30, 28, 20);
        layout.setBackgroundColor(Color.rgb(17, 22, 32));

        TextView title = new TextView(this);
        title.setText("SKELTER SSH VPN");
        title.setTextColor(green);
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("SECURE MULTI-PROTOCOL TUNNEL");
        subtitle.setTextColor(white);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        addLabel("Select Protocol");

        protocol = new Spinner(this);
        String[] protocols = {
            "SSH Direct",
            "SSH SSL/TLS",
            "SSH HTTP Proxy",
            "SSH over XHTTP",
            "SSH Eclipse",
            "SlowDNS",
            "Xray VLESS",
            "Xray VMess",
            "Xray Trojan",
            "OpenVPN",
            "WireGuard",
            "UDP Custom",
            "Shadowsocks"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            protocols
        );

        protocol.setAdapter(adapter);
        layout.addView(protocol);

        server = addInput("Server IP / Hostname");
        port = addInput("Server Port");
        username = addInput("SSH Username");

        password = addInput("SSH Password");
        password.setInputType(129);

        Button connect = addButton("CONNECT");
        connect.setOnClickListener(v ->
            status.setText("Configuration selected. Connection engine not yet installed.")
        );

        Button disconnect = addButton("DISCONNECT");
        disconnect.setOnClickListener(v ->
            status.setText("Disconnected")
        );

        Button importConfig = addButton("IMPORT CONFIG");
        importConfig.setOnClickListener(v ->
            status.setText("Configuration import will be added next.")
        );

        status = new TextView(this);
        status.setText("Status: Disconnected");
        status.setTextColor(green);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);

        setContentView(layout);
    }

    void addLabel(String text) {
        TextView label = new TextView(this);
        label.setText(text);
        label.setTextColor(white);
        label.setPadding(0, 20, 0, 5);
        layout.addView(label);
    }

    EditText addInput(String hint) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setTextColor(white);
        input.setHintTextColor(Color.LTGRAY);
        layout.addView(input);
        return input;
    }

    Button addButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(white);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(green)
        );
        layout.addView(button);
        return button;
    }
}
