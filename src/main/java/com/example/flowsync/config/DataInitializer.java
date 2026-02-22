package com.example.flowsync.config;

import com.example.flowsync.entity.Role;
import com.example.flowsync.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initRoles(RoleRepository roleRepository){
        return args -> {
            if(roleRepository.findByName("ADMIN").isEmpty()){
                roleRepository.save(new Role(null, "ADMIN"));
            }
            if(roleRepository.findByName("MANAGER").isEmpty()){
                roleRepository.save(new Role(null, "MANAGER"));
            }
            if(roleRepository.findByName("USER").isEmpty()){
                roleRepository.save(new Role(null, "USER"));
            }
        };
    }
}

