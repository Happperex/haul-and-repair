package com.haulandrepair;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/** In-memory list of repair requests. Swap for a database (JDBC/MySQL) later. */
public class RepairStore {
    public record Request(String email, String device, String issue, String status, String time) {}

    private static final List<Request> ALL = new ArrayList<>();

    public static synchronized void add(String email, String device, String issue) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm"));
        ALL.add(new Request(email, device, issue, "Received", now));
    }

    public static synchronized List<Request> forUser(String email) {
        return ALL.stream().filter(r -> r.email().equals(email)).toList();
    }
}
