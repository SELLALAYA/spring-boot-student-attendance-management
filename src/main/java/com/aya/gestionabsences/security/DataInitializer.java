package com.aya.gestionabsences.security;

import com.aya.gestionabsences.entities.AppRole;
import com.aya.gestionabsences.entities.AppUser;
import com.aya.gestionabsences.repository.AppRoleRepository;
import com.aya.gestionabsences.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private AppRoleRepository roleRepository;
    @Autowired private AppUserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        AppRole admin = creerRole("ADMIN");
        AppRole user = creerRole("USER");

        creerUtilisateur("admin", "admin123", List.of(admin, user));
        creerUtilisateur("enseignant", "ens123", List.of(user));
    }

    private AppRole creerRole(String nom) {
        return roleRepository.findByName(nom).orElseGet(() -> {
            AppRole r = new AppRole();
            r.setName(nom);
            return roleRepository.save(r);
        });
    }

    private void creerUtilisateur(String username, String motDePasse, List<AppRole> roles) {
        if (userRepository.findByUsername(username).isEmpty()) {
            AppUser u = new AppUser();
            u.setUsername(username);
            u.setPassword(passwordEncoder.encode(motDePasse));
            u.setEnabled(true);
            u.getRoles().addAll(roles);
            userRepository.save(u);
        }
    }
}