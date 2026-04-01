package com.douaa.accessoires;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import com.douaa.accessoires.entities.Accessoire;
import com.douaa.accessoires.service.AccessoireService;
import com.douaa.accessoires.service.UserService;

@SpringBootApplication
public class AccessoiresProjApplication implements CommandLineRunner {

    @Autowired
    AccessoireService accessoireService;

    @Autowired
    UserService userService;

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    public static void main(String[] args) {
        SpringApplication.run(AccessoiresProjApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        repositoryRestConfiguration.exposeIdsFor(Accessoire.class);
    }

    /* @PostConstruct
    void init_users() {
        userService.addRole(new Role(null, "ADMIN"));
        userService.addRole(new Role(null, "AGENT"));
        userService.addRole(new Role(null, "USER"));
        userService.saveUser(new User(null, "admin", "123", true, null));
        userService.saveUser(new User(null, "douaa", "123", true, null));
        userService.saveUser(new User(null, "user1", "123", true, null));
        userService.addRoleToUser("admin", "ADMIN");
        userService.addRoleToUser("douaa", "USER");
        userService.addRoleToUser("douaa", "AGENT");
        userService.addRoleToUser("user1", "USER");
    } */
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}