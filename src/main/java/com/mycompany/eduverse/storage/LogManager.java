package com.mycompany.eduverse.storage;

import com.mycompany.eduverse.model.LogEntry;
import java.io.*;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

public class LogManager {
    private static final String LOG_FILE = "data/logs.csv";
    private static final ReentrantLock lock = new ReentrantLock();

    public void log(String action, String actor, String details) {
        lock.lock();
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();

            LogEntry entry = new LogEntry(action, actor, details);
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
                bw.write(String.join("|", entry.getTimestamp(), entry.getAction(), entry.getActor(), entry.getDetails()));
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing log: " + e.getMessage());
        } finally {
            lock.unlock();
        }
    }

    public List<LogEntry> loadLogs() {
        List<LogEntry> logs = new ArrayList<>();
        File file = new File(LOG_FILE);
        if (!file.exists()) return logs;

        lock.lock();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split("\\|");
                if (parts.length < 4) continue;
                logs.add(new LogEntry(parts[0], parts[1], parts[2], parts[3]));
            }
        } catch (IOException e) {
            System.err.println("Error loading logs: " + e.getMessage());
        } finally {
            lock.unlock();
        }
        Collections.reverse(logs); // most recent first
        return logs;
    }
}