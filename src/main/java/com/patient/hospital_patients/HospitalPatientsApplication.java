package com.patient.hospital_patients;

import com.patient.hospital_patients.entity.Patient;
import com.patient.hospital_patients.repository.PatientRepository;
import com.patient.hospital_patients.security.service.Auth_Service;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

import java.util.Date;

@SpringBootApplication
public class HospitalPatientsApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalPatientsApplication.class, args);
    }


    //@Bean
    CommandLineRunner init(PatientRepository patientRepo){
        return args -> {
            patientRepo.save(new Patient(null,"mohamed","mohamed@gmail.com",new Date(),"0611223344",true));
            patientRepo.save(new Patient(null,"Ruya","Ruya@gmail.com",new Date(),"0611223344",false));
            patientRepo.save(new Patient(null,"imane","imane@gmail.com",new Date(),"0611223344",true));
            patientRepo.save(new Patient(null,"marouane","marouane@gmail.com",new Date(),"0611223344",false));

        };
    }

//@Bean
    CommandLineRunner init( JdbcUserDetailsManager jdbcUserDetailsManager){
        return args -> {
            UserDetails u1=jdbcUserDetailsManager.loadUserByUsername("user1");
            if(u1==null){
                jdbcUserDetailsManager.createUser
                        (User.withUsername("user1").password(passwordencode().encode("123")).roles("USER").build());

            }
            UserDetails u2=jdbcUserDetailsManager.loadUserByUsername("user2");
            if(u2==null){
                jdbcUserDetailsManager.createUser
                        (User.withUsername("user2").password(passwordencode().encode("123")).roles("USER").build());

            }
              UserDetails u3=jdbcUserDetailsManager.loadUserByUsername("admin");
            if(u3==null){
                jdbcUserDetailsManager.createUser
                        (User.withUsername("admin").password(passwordencode().encode("123")).roles("ADMIN","USER").build());

            }
               };
    }
//    @Bean
    CommandLineRunner init(Auth_Service auth_service){
        return args -> {

            auth_service.addUser("user1","123","123");
            auth_service.addUser("user2","123","123");
            auth_service.addUser("admin","123","123");

            auth_service.addRole("USER");
            auth_service.addRole("ADMIN");

            auth_service.addRoleToUser("user1","USER");
            auth_service.addRoleToUser("user2","USER");
            auth_service.addRoleToUser("admin","USER");
            auth_service.addRoleToUser("admin","ADMIN");


        };
    }


@Bean
    PasswordEncoder passwordencode(){
        return new BCryptPasswordEncoder();
    }
}
