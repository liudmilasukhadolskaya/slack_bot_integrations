# Slack Messenger
A simple Java application that reads messages from a JSON file and sends them to Slack channels using a bot token.
## Features
Read messages from example.json
Send messages to multiple Slack channels
Minimal setup using environment variables
Two-class design:
SlackMessenger — main application
SlackMessageSender — handles Slack API requests
## Prerequisites
Java 21 or higher
Maven 3.9+
Slack bot token with chat:write permission
## Project Structure
slack_bot_integrations/
├── pom.xml
├── README.md
└── src/
└── main/
├── java/
│   └── com/slack/
│       ├── SlackMessenger.java
│       └── SlackMessageSender.java
└── resources/
├── config.properties
└── example.json
## Setup
Set your Slack Bot Token as an environment variable:
macOS / Linux
export SLACK_BOT_TOKEN=xoxb-your-bot-token
Windows PowerShell
setx SLACK_BOT_TOKEN "xoxb-your-bot-token"
Optional: Change the JSON file in config.properties:
json.file=example.json
Edit example.json to define your messages:
{
"messages": [
{ "channel": "test1", "text": "Hello from JSON message 1 ✅" },
{ "channel": "test2", "text": "This is message 2 🚀" },
{ "channel": "test3", "text": "Java automation test ✨" }
]
}
## Build & Run
### Option 1: Run directly with Maven
mvn clean compile exec:java
### Option 2: Build a runnable JAR
mvn clean package
java -jar target/slack-messenger-1.0-SNAPSHOT-all.jar
## Notes
Slack token must have chat:write permission
Messages are sent exactly as defined in the JSON file
No extra validation is performed — ensure JSON is valid
## Dependencies
Jackson Databind — JSON parsing
JUnit 5 & AssertJ — optional testing
