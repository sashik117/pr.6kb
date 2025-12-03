package org.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DummyUserService {
    private final Map<Integer, String> users = Map.of(
            1, "Olena",
            2, "Ivan",
            3, "Maria"
    );

    public String getUserById(int id) {
        return users.getOrDefault(id, "Unknown");
    }
}
