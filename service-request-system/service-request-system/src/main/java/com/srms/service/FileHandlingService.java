package com.srms.service;

import com.srms.model.ServiceRequest;
import org.springframework.stereotype.Service;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class FileHandlingService {
    private static final String FILE_PATH = "requests_log.txt";

    public void saveRequestLog(ServiceRequest request) {
        try (FileWriter fw = new FileWriter(FILE_PATH, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            
            String logEntry = String.format("[%s] Request %d: %s (%s) - Priority: %s", 
                    LocalDateTime.now(), request.getId(), request.getTitle(), request.getStatus(), request.getPriority());
            out.println(logEntry);
            
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
    }

    public List<String> readLogs() {
        List<String> logs = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return logs;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                logs.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading from log file: " + e.getMessage());
        }
        return logs;
    }
}
