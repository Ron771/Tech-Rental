package com.dbs.rental.config;

import com.dbs.rental.model.Category;
import com.dbs.rental.model.Equipment;
import com.dbs.rental.model.User;
import com.dbs.rental.repository.CategoryRepository;
import com.dbs.rental.repository.EquipmentRepository;
import com.dbs.rental.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final EquipmentRepository equipmentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(CategoryRepository categoryRepository,
                      EquipmentRepository equipmentRepository,
                      UserRepository userRepository,
                      PasswordEncoder passwordEncoder) {
        this.categoryRepository = categoryRepository;
        this.equipmentRepository = equipmentRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        // Load sample categories + equipment
        if (categoryRepository.count() == 0) {

            Category laptops = new Category("Laptops", "Portable computers for work and study");
            Category cameras = new Category("Cameras", "Professional and consumer cameras");
            Category gaming = new Category("Gaming", "Gaming consoles and accessories");
            Category audio = new Category("Audio", "Microphones, headphones and speakers");

            categoryRepository.save(laptops);
            categoryRepository.save(cameras);
            categoryRepository.save(gaming);
            categoryRepository.save(audio);

            Equipment e1 = new Equipment();
            e1.setName("MacBook Pro 16\"");
            e1.setBrand("Apple");
            e1.setModel("M3 Pro");
            e1.setDailyRate(new BigDecimal("45.00"));
            e1.setAvailable(true);
            e1.setCategory(laptops);
            e1.setDescription("Powerful laptop for professionals");

            Equipment e2 = new Equipment();
            e2.setName("Dell XPS 15");
            e2.setBrand("Dell");
            e2.setModel("9530");
            e2.setDailyRate(new BigDecimal("35.00"));
            e2.setAvailable(true);
            e2.setCategory(laptops);

            Equipment e3 = new Equipment();
            e3.setName("Sony A7 IV");
            e3.setBrand("Sony");
            e3.setModel("ILCE-7M4");
            e3.setDailyRate(new BigDecimal("55.00"));
            e3.setAvailable(true);
            e3.setCategory(cameras);

            Equipment e4 = new Equipment();
            e4.setName("PlayStation 5");
            e4.setBrand("Sony");
            e4.setModel("PS5");
            e4.setDailyRate(new BigDecimal("25.00"));
            e4.setAvailable(false);
            e4.setCategory(gaming);

            Equipment e5 = new Equipment();
            e5.setName("DJI Mini 4 Pro");
            e5.setBrand("DJI");
            e5.setModel("Mini 4 Pro");
            e5.setDailyRate(new BigDecimal("40.00"));
            e5.setAvailable(true);
            e5.setCategory(cameras);

            equipmentRepository.save(e1);
            equipmentRepository.save(e2);
            equipmentRepository.save(e3);
            equipmentRepository.save(e4);
            equipmentRepository.save(e5);

            System.out.println("✅ Sample categories and equipment loaded!");
        }

        // Create default Admin user
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFullName("System Administrator");
            admin.setEmail("admin@techrental.com");
            admin.setRoles(Set.of("ROLE_ADMIN"));
            userRepository.save(admin);

            System.out.println("✅ Default admin created → username: admin | password: admin123");
        }
    }
}

// final Security configs & access control were addded
//