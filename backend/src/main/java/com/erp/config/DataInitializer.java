package com.erp.config;

import com.erp.entity.*;
import com.erp.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Profile("!test")
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        initializeUsers();
        initializeProducts();
        initializeCustomers();
    }
    
    private void initializeUsers() {
        if (userRepository.count() == 0) {
            // Créer un administrateur par défaut
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@erp.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setFirstName("Administrator");
            admin.setLastName("System");
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
            
            // Créer un manager par défaut
            User manager = new User();
            manager.setUsername("manager");
            manager.setEmail("manager@erp.com");
            manager.setPassword(passwordEncoder.encode("manager123"));
            manager.setFirstName("Manager");
            manager.setLastName("Demo");
            manager.setRole(Role.MANAGER);
            userRepository.save(manager);
            
            // Créer un utilisateur par défaut
            User user = new User();
            user.setUsername("user");
            user.setEmail("user@erp.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setFirstName("User");
            user.setLastName("Demo");
            user.setRole(Role.USER);
            userRepository.save(user);
            
            System.out.println("Utilisateurs par défaut créés:");
            System.out.println("Admin: admin / admin123");
            System.out.println("Manager: manager / manager123");
            System.out.println("User: user / user123");
        }
    }
    
    private void initializeProducts() {
        if (productRepository.count() == 0) {
            // Produits informatiques
            Product laptop = new Product();
            laptop.setName("Laptop Dell XPS 13");
            laptop.setDescription("Ordinateur portable professionnel");
            laptop.setSku("DELL-XPS13");
            laptop.setPrice(new BigDecimal("1299.99"));
            laptop.setStockQuantity(15);
            laptop.setMinStockThreshold(5);
            laptop.setCategory("Informatique");
            laptop.setSupplier("Dell");
            productRepository.save(laptop);
            
            Product mouse = new Product();
            mouse.setName("Souris Logitech MX Master 3");
            mouse.setDescription("Souris sans fil ergonomique");
            mouse.setSku("LOG-MX3");
            mouse.setPrice(new BigDecimal("99.99"));
            mouse.setStockQuantity(50);
            mouse.setMinStockThreshold(10);
            mouse.setCategory("Accessoires");
            mouse.setSupplier("Logitech");
            productRepository.save(mouse);
            
            Product monitor = new Product();
            monitor.setName("Écran Samsung 27\" 4K");
            monitor.setDescription("Moniteur 4K professionnel");
            monitor.setSku("SAM-27-4K");
            monitor.setPrice(new BigDecimal("399.99"));
            monitor.setStockQuantity(25);
            monitor.setMinStockThreshold(8);
            monitor.setCategory("Écrans");
            monitor.setSupplier("Samsung");
            productRepository.save(monitor);
            
            // Fournitures de bureau
            Product chair = new Product();
            chair.setName("Chaise de bureau ergonomique");
            chair.setDescription("Chaise avec support lombaire");
            chair.setSku("CHAIR-ERG01");
            chair.setPrice(new BigDecimal("249.99"));
            chair.setStockQuantity(30);
            chair.setMinStockThreshold(5);
            chair.setCategory("Mobilier");
            chair.setSupplier("Office Depot");
            productRepository.save(chair);
            
            Product printer = new Product();
            printer.setName("Imprimante HP LaserJet Pro");
            printer.setDescription("Imprimante laser noir et blanc");
            printer.setSku("HP-LJ-PRO");
            printer.setPrice(new BigDecimal("189.99"));
            printer.setStockQuantity(12);
            printer.setMinStockThreshold(3);
            printer.setCategory("Imprimantes");
            printer.setSupplier("HP");
            productRepository.save(printer);
            
            System.out.println("Produits de démonstration créés");
        }
    }
    
    private void initializeCustomers() {
        if (customerRepository.count() == 0) {
            Customer customer1 = new Customer();
            customer1.setName("TechCorp Solutions");
            customer1.setEmail("contact@techcorp.com");
            customer1.setPhone("+33 1 23 45 67 89");
            customer1.setAddress("123 Avenue des Champs-Élysées");
            customer1.setCity("Paris");
            customer1.setPostalCode("75008");
            customer1.setCountry("France");
            customer1.setCompany("TechCorp Solutions");
            customer1.setTaxNumber("FR12345678901");
            customerRepository.save(customer1);
            
            Customer customer2 = new Customer();
            customer2.setName("Digital Innovations");
            customer2.setEmail("info@digital-innovations.com");
            customer2.setPhone("+33 4 56 78 90 12");
            customer2.setAddress("456 Rue de la République");
            customer2.setCity("Lyon");
            customer2.setPostalCode("69002");
            customer2.setCountry("France");
            customer2.setCompany("Digital Innovations");
            customer2.setTaxNumber("FR98765432109");
            customerRepository.save(customer2);
            
            Customer customer3 = new Customer();
            customer3.setName("Global Systems");
            customer3.setEmail("sales@globalsystems.com");
            customer3.setPhone("+33 5 67 89 01 23");
            customer3.setAddress("789 Boulevard Saint-Germain");
            customer3.setCity("Bordeaux");
            customer3.setPostalCode("33000");
            customer3.setCountry("France");
            customer3.setCompany("Global Systems");
            customer3.setTaxNumber("FR11223344556");
            customerRepository.save(customer3);
            
            Customer individualCustomer = new Customer();
            individualCustomer.setName("Jean Dupont");
            individualCustomer.setEmail("jean.dupont@email.com");
            individualCustomer.setPhone("+33 6 12 34 56 78");
            individualCustomer.setAddress("12 Rue de la Paix");
            individualCustomer.setCity("Nice");
            individualCustomer.setPostalCode("06000");
            individualCustomer.setCountry("France");
            customerRepository.save(individualCustomer);
            
            System.out.println("Clients de démonstration créés");
        }
    }
}
