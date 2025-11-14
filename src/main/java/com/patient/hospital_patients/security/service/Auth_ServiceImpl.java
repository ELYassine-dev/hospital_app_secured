package com.patient.hospital_patients.security.service;

import com.patient.hospital_patients.security.entities.AppRole;
import com.patient.hospital_patients.security.entities.AppUser;
import com.patient.hospital_patients.security.repository.RolesRepository;
import com.patient.hospital_patients.security.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class Auth_ServiceImpl implements Auth_Service {
    private UserRepository userRepository;
    private RolesRepository rolesRepository;
    private PasswordEncoder passwordEncoder;
    @Override
    public AppUser addUser(String username, String password,String confirmpass) {
        AppUser appUser = userRepository.findByUsername(username);
        if(appUser != null) throw new RuntimeException("User already exists");
        if(!password.equals(confirmpass)) throw new RuntimeException("Passwords do not match");
        appUser= AppUser.builder()
                .id(UUID.randomUUID().toString())
                .password(passwordEncoder.encode(password))
                .username(username)
                        .build();

        return userRepository.save(appUser);

    }

    @Override
    public AppRole addRole(String role) {
        AppRole appRole = rolesRepository.findByRole(role);
        if(appRole!=null) throw new RuntimeException("Role already exists");
        appRole=AppRole.builder()
                .id(UUID.randomUUID().toString())
                .role(role).build();
        return rolesRepository.save(appRole);
    }

    @Override
    public void addRoleToUser(String username, String role) {
        AppUser appUser = userRepository.findByUsername(username);
        if(appUser==null) throw new RuntimeException("Username not found");
        AppRole appRole=rolesRepository.findByRole(role);
        if(appRole==null) throw new  RuntimeException("Role not found");
        appUser.getRoles().add(appRole);
    }

    @Override
    public void removeRoleFromUser(String username, String role) {
        AppUser appUser = userRepository.findByUsername(username);
        if(appUser==null) throw new RuntimeException("Username not found");
        AppRole appRole=rolesRepository.findByRole(role);
        if(appRole==null) throw new  RuntimeException("Role not found");
        appUser.getRoles().remove(appRole);
    }

    @Override
    public AppUser loadUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
