package com.skelterzw.vpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.res.ColorStateList;

public class MainActivity extends Activity {

    LinearLayout root;
    TextView status;
    TextView downloadSpeed, uploadSpeed;
    Spinner protocol;
    EditText server, port, username, password;
    TextView powerButton;

    final int BG = Color.rgb(9, 17, 32);
    final int CARD = Color.rgb(20, 34, 55);
    final int GREEN = Color.rgb(0, 220, 130);
    final int WHITE = Color.WHITE;
    final int MUTED = Color.rgb(155, 174, 195);

    String currentStatus = "DISCONNECTED";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(22), dp(20), dp(20));
        root.setBackgroundColor(BG);

        scroll.addView(root);

        // BRANDING
        TextView title = text("SKELTERZW VPN", 27, GREEN, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = text(
            "SECURE MULTI-PROTOCOL TUNNEL", 11, MUTED, true
        );
        subtitle.setGravity(Gravity.CENTER);
        addSpace(root, 5);
        root.addView(subtitle);

        addSpace(root, 25);

        // CONNECTION STATUS
        status = text("●  DISCONNECTED", 14, GREEN, true);
        status.setGravity(Gravity.CENTER);
        addCard(root, status, 16, 16);

        addSpace(root, 20);

        // POWER BUTTON
        powerButton = text("⏻", 58, GREEN, true);
        powerButton.setGravity(Gravity.CENTER);

        GradientDrawable powerBackground = new GradientDrawable();
        powerBackground.setShape(GradientDrawable.OVAL);
        powerBackground.setColor(CARD);
        powerBackground.setStroke(dp(4), GREEN);
        powerButton.setBackground(powerBackground);

        LinearLayout powerArea = new LinearLayout(this);
        powerArea.setGravity(Gravity.CENTER);
        powerArea.setPadding(0, dp(10), 0, dp(10));

        powerArea.addView(powerButton,
            new LinearLayout.LayoutParams(dp(145), dp(145)));

        root.addView(powerArea);

        TextView powerLabel = text("TAP TO CONNECT", 12, MUTED, true);
        powerLabel.setGravity(Gravity.CENTER);
        root.addView(powerLabel);

        powerButton.setOnClickListener(v -> {
            status.setText("●  ENGINE NOT INSTALLED");
            status.setTextColor(Color.YELLOW);
        });

        addSpace(root, 25);

        // SPEED METERS
        TextView speedTitle = text("SKELTERZW LIVE SPEED", 14, WHITE, true);
        root.addView(speedTitle);

        addSpace(root, 10);

        LinearLayout speedRow = new LinearLayout(this);
        speedRow.setOrientation(LinearLayout.HORIZONTAL);

        downloadSpeed = text("0.00 KB/s", 20, WHITE, true);
        uploadSpeed = text("0.00 KB/s", 20, WHITE, true);

        LinearLayout downCard = speedCard("↓  DOWNLOAD", downloadSpeed);
        LinearLayout upCard = speedCard("↑  UPLOAD", uploadSpeed);

        LinearLayout.LayoutParams speedParams =
            new LinearLayout.LayoutParams(0, dp(100), 1);

        speedParams.setMargins(0, 0, dp(6), 0);
        speedRow.addView(downCard, speedParams);

        LinearLayout.LayoutParams upParams =
            new LinearLayout.LayoutParams(0, dp(100), 1);

        upParams.setMargins(dp(6), 0, 0, 0);
        speedRow.addView(upCard, upParams);

        root.addView(speedRow);

        addSpace(root, 25);

        // PROTOCOL SELECTOR
        addHeading("SKELTERZW PROTOCOL");

        protocol = new Spinner(this);

        String[] protocols = {
            "SkelterZw SSH Direct",
            "SkelterZw SSH SSL/TLS",
            "SkelterZw SSH HTTP Proxy",
            "SkelterZw SSH over XHTTP",
            "SkelterZw SSH Eclipse",
            "SkelterZw SlowDNS",
            "SkelterZw Xray VLESS",
            "SkelterZw Xray VMess",
            "SkelterZw Xray Trojan",
            "SkelterZw OpenVPN",
            "SkelterZw WireGuard",
            "SkelterZw UDP Custom",
            "SkelterZw Shadowsocks"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_item,
            protocols
        );

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        protocol.setAdapter(adapter);
        protocol.setBackgroundTintList(ColorStateList.valueOf(GREEN));

        addCard(root, protocol, 12, 12);

        addSpace(root, 20);

        // SERVER SETTINGS
        addHeading("SKELTERZW SERVER CONFIGURATION");

        server = addInput("Server IP / Hostname");
        port = addInput("Server Port");
        username = addInput("SSH Username");
        password = addInput("SSH Password");
        password.setInputType(129);

        addSpace(root, 12);

        // ACTION BUTTONS
        Button connect = addAction("SKELTERZW CONNECT");
        connect.setOnClickListener(v ->
            status.setText("●  ENGINE NOT INSTALLED")
        );

        Button disconnect = addAction("SKELTERZW DISCONNECT");
        disconnect.setOnClickListener(v -> {
            status.setText("●  DISCONNECTED");
            status.setTextColor(GREEN);
        });

        Button importConfig = addAction("SKELTERZW IMPORT CONFIG");
        importConfig.setOnClickListener(v ->
            status.setText("Configuration import coming soon.")
        );

        addSpace(root, 20);

        // BOTTOM NAVIGATION
        LinearLayout nav = new LinearLayout(this);
        nav.setOrientation(LinearLayout.HORIZONTAL);
        nav.setGravity(Gravity.CENTER);
        nav.setBackground(round(CARD, 18));

        String[] tabs = {"⌂  HOME", "▤  LOGS", "⚙  SETTINGS"};

        for (String tab : tabs) {
            TextView item = text(tab, 12, GREEN, true);
            item.setGravity(Gravity.CENTER);
            item.setPadding(dp(8), dp(18), dp(8), dp(18));

            nav.addView(item,
                new LinearLayout.LayoutParams(0, -2, 1));

            item.setOnClickListener(v -> {
                status.setText("●  " + tab.replace("⌂", "")
                    .replace("▤", "").replace("⚙", "").trim());
            });
        }

        root.addView(nav);

        addSpace(root, 15);

        TextView footer = text(
            "POWERED BY SKELTERZW", 10, MUTED, true
        );
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);

        setContentView(scroll);
    }

    LinearLayout speedCard(String label, TextView value) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setBackground(round(CARD, 15));

        TextView heading = text(label, 11, GREEN, true);
        card.addView(heading);
        addSpace(card, 8);
        card.addView(value);

        return card;
    }

    void addHeading(String value) {
        TextView heading = text(value, 13, GREEN, true);
        heading.setPadding(0, dp(8), 0, dp(8));
        root.addView(heading);
    }

    EditText addInput(String hint) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setSingleLine(true);
        input.setTextColor(WHITE);
        input.setHintTextColor(MUTED);
        input.setTextSize(14);
        input.setPadding(dp(14), dp(10), dp(14), dp(10));
        input.setBackground(round(CARD, 12));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, dp(52));
        params.setMargins(0, dp(5), 0, dp(5));

        root.addView(input, params);
        return input;
    }

    Button addAction(String label) {
        Button button = new Button(this);
        button.setText(label);
        button.setTextColor(BG);
        button.setTextSize(13);
        button.setTypeface(null, Typeface.BOLD);
        button.setAllCaps(false);
        button.setBackgroundTintList(
            ColorStateList.valueOf(GREEN)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, dp(52));
        params.setMargins(0, dp(5), 0, dp(5));

        root.addView(button, params);
        return button;
    }

    void addCard(LinearLayout parent, View child, int horizontal, int vertical) {
        LinearLayout card = new LinearLayout(this);
        card.setPadding(dp(horizontal), dp(vertical),
            dp(horizontal), dp(vertical));
        card.setGravity(Gravity.CENTER);
        card.setBackground(round(CARD, 15));
        card.addView(child);

        parent.addView(card,
            new LinearLayout.LayoutParams(-1, -2));
    }

    TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);

        if (bold) {
            view.setTypeface(null, Typeface.BOLD);
        }

        return view;
    }

    GradientDrawable round(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        return drawable;
    }

    void addSpace(LinearLayout parent, int height) {
        View space = new View(this);
        parent.addView(space,
            new LinearLayout.LayoutParams(1, dp(height)));
    }

    int dp(int value) {
        return (int) (value *
            getResources().getDisplayMetrics().density + 0.5f);
    }
}
