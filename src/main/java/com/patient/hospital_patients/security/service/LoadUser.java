package com.patient.hospital_patients.security.service;

import com.patient.hospital_patients.security.entities.AppRole;
import com.patient.hospital_patients.security.entities.AppUser;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@AllArgsConstructor
public class LoadUser implements UserDetailsService {
    private Auth_Service auth_service;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = auth_service.loadUserByUsername(username);
        if(appUser==null) throw new UsernameNotFoundException(username);
       String[] rol= appUser.getRoles().stream().map(AppRole::getRole).toArray(String[]::new);
                UserDetails userdetails= User
                .withUsername(appUser.getId())
                .username(appUser.getUsername())
                .password(appUser.getPassword())
                .roles(rol).build();



        return userdetails;
    }
}
