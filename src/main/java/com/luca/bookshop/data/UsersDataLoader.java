package com.luca.bookshop.data;

import com.luca.bookshop.model.Role;
import com.luca.bookshop.model.Users;
import com.luca.bookshop.repository.UserDao;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class UsersDataLoader {
    @Bean
    CommandLineRunner initUsers(UserDao userDao, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userDao.count() > 0) return;

            Users admin = new Users();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);

            Users luca = new Users();
            luca.setUsername("luca");
            luca.setPassword(passwordEncoder.encode("12345"));
            luca.setRole(Role.USER);


            userDao.saveAll(List.of(admin, luca));
        };
    }
}
