package com.example.SM_Network;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import org.json.*;

public class MeFragment extends Fragment {

    TextView tvNameCard;
    static final String CHANNEL_ID = "suna_channel";

    // ⚠️ IP du PC avec XAMPP
    static final String SERVER_URL = "http://192.168.100.8/sm_network/contact.php";

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_me, container, false);

        TextView tvName      = view.findViewById(R.id.tvName);
        TextView tvEmail     = view.findViewById(R.id.tvEmail);
        tvNameCard           = view.findViewById(R.id.tvNameCard);
        TextView tvEmailCard = view.findViewById(R.id.tvEmailCard);
        ImageButton btnNotif = view.findViewById(R.id.btnNotif);

        // بيانات المستخدم
        DatabaseHelper dbHelper = new DatabaseHelper(getContext());
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users ORDER BY id DESC LIMIT 1", null);
        if (cursor != null && cursor.moveToFirst()) {
            String username = cursor.getString(1);
            String email    = cursor.getString(2);
            tvName.setText(username);
            tvEmail.setText(email);
            tvNameCard.setText(username);
            tvEmailCard.setText(email);
            cursor.close();
        }

        // Notification button
        btnNotif.setOnClickListener(v -> {
            Intent ni = new Intent(getActivity(), NotificationActivity.class);
            startActivity(ni);
        });

        // ─── Contact Us ───────────────────────────────────────────
        EditText etMessage = view.findViewById(R.id.etContactMessage);
        Button btnSend     = view.findViewById(R.id.btnSendContact);

        btnSend.setOnClickListener(v -> {
            String msg = etMessage.getText().toString().trim();

            if (msg.isEmpty()) {
                Toast.makeText(getContext(), "Écrivez un message d'abord !", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = requireActivity()
                    .getSharedPreferences("session", Context.MODE_PRIVATE);
            String userEmail = prefs.getString("email", "");
            String userName  = tvNameCard.getText().toString();

            sendContactToServer(userName, userEmail, msg, etMessage);
        });

        // ─── Logout ───────────────────────────────────────────────
        view.findViewById(R.id.btnLogout).setOnClickListener(v -> {
            SharedPreferences prefs = requireActivity()
                    .getSharedPreferences("session", Context.MODE_PRIVATE);
            prefs.edit().clear().apply();
            Intent i = new Intent(getActivity(), LoginActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });

        return view;
    }

    private void sendContactToServer(String name, String email, String message, EditText etMessage) {
        ExecutorService ex = Executors.newSingleThreadExecutor();
        ex.execute(() -> {
            try {
                URL url = new URL(SERVER_URL);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setDoOutput(true);

                JSONObject body = new JSONObject();
                body.put("name", name);
                body.put("email", email);
                body.put("message", message);

                OutputStream os = conn.getOutputStream();
                os.write(body.toString().getBytes("UTF-8"));
                os.close();

                BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) sb.append(line);
                br.close();

                JSONObject resp = new JSONObject(sb.toString());
                boolean success = resp.getBoolean("success");

                requireActivity().runOnUiThread(() -> {
                    if (success) {
                        Toast.makeText(getContext(), "✅ Message envoyé!", Toast.LENGTH_SHORT).show();
                        etMessage.setText("");
                    } else {
                        Toast.makeText(getContext(), "❌ Erreur serveur", Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (Exception e) {
                requireActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "❌ Connexion échouée: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
            }
        });
    }

    private void sendNotification() {
        NotificationManager manager = (NotificationManager)
                requireContext().getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "SUNA Notifications",
                    NotificationManager.IMPORTANCE_DEFAULT);
            manager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(requireContext(), CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_popup_reminder)
                .setContentTitle("SUNA Network 📚")
                .setContentText("N'oubliez pas de réviser vos cours aujourd'hui !")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        manager.notify(1, builder.build());
        Toast.makeText(getContext(), "🔔 Notification envoyée!", Toast.LENGTH_SHORT).show();
    }
}
