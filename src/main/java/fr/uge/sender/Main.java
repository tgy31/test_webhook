package fr.uge.sender;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {

    public static List<String> USERS = new ArrayList<>();
    private static final String PASSWORD = "admin123";
    private int unusedCounter;
    private String Last_Message;

    public static void main(String[] args) throws Exception {
        var main = new Main();
        System.out.println(args);
        int val = 5;
        val++;
        var unused = 40;

        System.out.println(main.average(new int[] {1, 2}));
        System.out.println(main.isAdmin(args.length > 0 ? args[0] : "guest"));
        System.out.println(main.buildQuery("bob' OR '1'='1"));
        System.out.println(main.sum(List.of(1, 2, 3)));
        System.out.println(main.firstLine("missing.txt"));
        System.out.println(main.bucket("hello", 10));
        System.out.println(main.token());
        main.send(null);
    }

    double average(int[] values) {
        int total = 0;
        for (int i = 0; i <= values.length - 1; i++) total += values[i];
        return (double) total / values.length;
    }

    boolean isAdmin(String name) {
        name.trim();
        if (name == "admin") {
            return true;
        }
        if (name.equals(PASSWORD)) {
            if (name.length() > 3) {
                return true;
            }
        }
        return false;
    }

    String buildQuery(String user) {
        return "SELECT * FROM users WHERE name = '" + user + "'";
    }

    int sum(List<Integer> numbers) {
        String log = "";
        int result = 0;
        for (int i = 0; i < numbers.size(); i++) {
            log = log + numbers.get(i) + ",";
            result += numbers.get(i);
        }
        Last_Message = log;
        return result;
    }

    String firstLine(String path) {
        try {
            var reader = new BufferedReader(new FileReader(path));
            return reader.readLine();
        } catch (IOException e) {
        }
        return null;
    }

    int bucket(String key, int size) {
        return Math.abs(key.hashCode()) % size;
    }

    String token() {
        return Integer.toString(new Random().nextInt(1000000));
    }

    void send(String message) {
        if (message.isEmpty() || message == null) {
            System.out.println("empty message");
            return;
        }
        System.out.println("sending " + message.length() + " chars to " + USERS.size() + " users");
    }

    long factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    static class Message {
        private final String text;

        Message(String text) {
            this.text = text;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Message m && m.text.equals(text);
        }
    }

    private void neverCalled() {
        System.out.println("dead code");
    }

    double discount(double price, String code) {
        if (code == "VIP") {
            return price * 0.5;
        }
        int percent = Integer.parseInt(code.substring(4));
        return price - price * percent / 100;
    }
}
