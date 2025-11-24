package com.fincontrol.dao;

import com.fincontrol.model.User;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class UserDAO {
    private static final String FILE_PATH = "src/main/resources/data/user.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public User loadUser() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                return null;
            }
            String json = new String(Files.readAllBytes(Paths.get(FILE_PATH)));
            return gson.fromJson(json, User.class);
        } catch (IOException e) {
            System.err.println("Erro ao carregar usuário: " + e.getMessage());
            return null;
        }
    }

    public void saveUser(User user) {
        try {
            Files.createDirectories(Paths.get("src/main/resources/data"));
            String json = gson.toJson(user);
            Files.write(Paths.get(FILE_PATH), json.getBytes());
        } catch (IOException e) {
            System.err.println("Erro ao salvar usuário: " + e.getMessage());
        }
    }
}