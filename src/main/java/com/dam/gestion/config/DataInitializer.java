package com.dam.gestion.config;

import com.dam.gestion.entity.*;
import com.dam.gestion.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private RoleRepository roleRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Création des rôles
        Role adminRole    = createRole("ROLE_ADMIN");
        Role managerRole  = createRole("ROLE_MANAGER");
        Role userRole     = createRole("ROLE_USER");

        // Création des utilisateurs
        createUser("admin",   "admin123",   Set.of(adminRole, managerRole, userRole));
        createUser("manager", "manager123", Set.of(managerRole, userRole));
        createUser("user",    "user123",    Set.of(userRole));

        // Produits de démonstration
        productRepository.save(Product.builder().name("Laptop Dell").description("Ordinateur portable").price(999.99).quantity(15).category("Informatique").build());
        productRepository.save(Product.builder().name("Souris Logitech").description("Souris sans fil").price(29.99).quantity(50).category("Informatique").build());
        productRepository.save(Product.builder().name("Clavier Mécanique").description("Clavier gaming").price(79.99).quantity(3).category("Informatique").build()); // stock faible
        productRepository.save(Product.builder().name("Chaise Bureau").description("Chaise ergonomique").price(299.99).quantity(8).category("Mobilier").build());

        System.out.println("✅ Données initialisées !");
        System.out.println("👤 admin / admin123 → ADMIN + MANAGER + USER");
        System.out.println("👤 manager / manager123 → MANAGER + USER");
        System.out.println("👤 user / user123 → USER");
    }

    private Role createRole(String name) {
        return roleRepository.findByName(name).orElseGet(() -> {
            Role r = new Role(); r.setName(name);
            return roleRepository.save(r);
        });
    }

    private void createUser(String username, String password, Set<Role> roles) {
        if (!userRepository.existsByUsername(username)) {
            User u = new User();
            u.setUsername(username);
            u.setPassword(passwordEncoder.encode(password));
            u.setRoles(roles);
            userRepository.save(u);
        }
    }
}