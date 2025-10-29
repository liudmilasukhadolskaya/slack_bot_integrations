package com.slack;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Properties;

public class SlackMessenger {
    public static void main(String[] args) throws Exception {
        Properties props = new Properties();
        props.load(SlackMessenger.class.getClassLoader().getResourceAsStream("config.properties"));
        String jsonFile = props.getProperty("json.file");

        String token = System.getenv("SLACK_BOT_TOKEN");
        SlackMessageSender sender = new SlackMessageSender(token, "https://slack.com/api/chat.postMessage");

        InputStream is = SlackMessenger.class.getClassLoader().getResourceAsStream(jsonFile);
        JsonNode messages = new ObjectMapper().readTree(is).get("messages");

        for (JsonNode msg : messages) {
            sender.sendMessage(msg.get("channel").asText(), msg.get("text").asText());
        }
    }
}
