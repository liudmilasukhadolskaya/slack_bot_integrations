package com.slack;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class SlackMessageSender {
    private final String token;
    private final String apiUrl;

    public SlackMessageSender(String token, String apiUrl) {
        this.token = token;
        this.apiUrl = apiUrl;
    }

    public void sendMessage(String channel, String text) throws Exception {
        URL url = new URL(apiUrl);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Authorization", "Bearer " + token);
        con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        con.setDoOutput(true);

        String json = String.format("{\"channel\":\"#%s\",\"text\":\"%s\"}", channel, text);
        try (OutputStream os = con.getOutputStream()) {
            os.write(json.getBytes(StandardCharsets.UTF_8));
        }

        try (InputStream response = con.getInputStream()) {
            System.out.println(new String(response.readAllBytes(), StandardCharsets.UTF_8));
        }
    }
}
