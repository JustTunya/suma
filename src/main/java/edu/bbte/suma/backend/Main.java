package edu.bbte.suma.backend;

import edu.bbte.suma.backend.model.User;
import edu.bbte.suma.backend.repository.RepositoryException;
import edu.bbte.suma.backend.repository.RepositoryFactory;
import edu.bbte.suma.backend.repository.UserRepository;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Main {
    public static void main(String[] args) throws NoSuchAlgorithmException {
        try {
            run();
        } catch (RepositoryException | IllegalStateException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void run() throws NoSuchAlgorithmException {
        UserRepository users = RepositoryFactory.getInstance().getUserRepository();

        User demo = new User();
        demo.setUsername("demo");
        demo.setPassword(HexFormat.of().formatHex(
                MessageDigest.getInstance("SHA-256").digest("demo123".getBytes(StandardCharsets.UTF_8))));
        users.save(demo);
        System.out.println("Saved user id=" + demo.getId() + " uid=" + demo.getUid());

        User found = users.findByUid(demo.getUid()).orElseThrow();
        System.out.println("Found by uid: " + found.getUsername() + " (id=" + found.getId() + ")");
        System.out.println("Found by username: " + users.findByUsername("demo").isPresent());
    }
}
