package com.patient.hospital_patients.security.service;

import com.patient.hospital_patients.security.entities.AppRole;
import com.patient.hospital_patients.security.entities.AppUser;

public interface Auth_Service {
    AppUser addUser(String username, String password, String confirmpass);
    AppRole addRole(String role);
    void addRoleToUser(String username, String role);
    void removeRoleFromUser(String username, String role);
    AppUser loadUserByUsername(String username);


}
