package com.srms.service;

import com.srms.model.ServiceRequest;
import com.srms.model.User;
import com.srms.repository.RequestRepository;
import com.srms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RequestRepository requestRepository;

    // Collections usage as per requirements
    private ArrayList<ServiceRequest> activeRequestsCache = new ArrayList<>();
    private HashMap<String, User> userCacheMap = new HashMap<>();

    @PostConstruct
    public void initCache() {
        // Load initial data into collections
        List<User> users = userRepository.findAll();
        for (User u : users) {
            userCacheMap.put(u.getUsername(), u);
        }

        activeRequestsCache.addAll(requestRepository.findAll()
                .stream()
                .filter(r -> !"CLOSED".equals(r.getStatus()))
                .collect(Collectors.toList()));
    }

    public User getUserByUsername(String username) {
        // Fetch from HashMap cache first
        if (userCacheMap.containsKey(username)) {
            return userCacheMap.get(username);
        }
        return userRepository.findByUsername(username).orElse(null);
    }

    public List<ServiceRequest> getActiveRequestsFromCache() {
        return new ArrayList<>(activeRequestsCache);
    }

    public void refreshCache() {
        activeRequestsCache.clear();
        activeRequestsCache.addAll(requestRepository.findAll()
                .stream()
                .filter(r -> !"CLOSED".equals(r.getStatus()))
                .collect(Collectors.toList()));
        
        userCacheMap.clear();
        List<User> users = userRepository.findAll();
        for (User u : users) {
            userCacheMap.put(u.getUsername(), u);
        }
    }
}
