package com.jeremypanjaitan.crudspringboot.config;

import com.jeremypanjaitan.crudspringboot.model.Book;
import com.jeremypanjaitan.crudspringboot.model.User;
import com.jeremypanjaitan.crudspringboot.repository.BookRepository;
import com.jeremypanjaitan.crudspringboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Data seeder to populate the database with initial data
 * Runs on application startup
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DataSeeder(UserRepository userRepository, BookRepository bookRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Seed users
        if (userRepository.count() == 0) {
            User admin = new User("admin", passwordEncoder.encode("admin"), "ROLE_ADMIN");
            User user = new User("user", passwordEncoder.encode("user"), "ROLE_USER");

            userRepository.save(admin);
            userRepository.save(user);

            System.out.println("✓ Users seeded successfully");
        }

        // Seed books
        if (bookRepository.count() == 0) {
            Book book1 = new Book(
                    "Clean Code",
                    "Robert C. Martin",
                    "978-0132350884",
                    LocalDate.of(2008, 8, 1)
            );

            Book book2 = new Book(
                    "The Pragmatic Programmer",
                    "Andrew Hunt, David Thomas",
                    "978-0135957059",
                    LocalDate.of(2019, 9, 13)
            );

            Book book3 = new Book(
                    "Design Patterns",
                    "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides",
                    "978-0201633612",
                    LocalDate.of(1994, 10, 31)
            );

            Book book4 = new Book(
                    "Refactoring",
                    "Martin Fowler",
                    "978-0134757599",
                    LocalDate.of(2018, 11, 20)
            );

            Book book5 = new Book(
                    "Domain-Driven Design",
                    "Eric Evans",
                    "978-0321125215",
                    LocalDate.of(2003, 8, 30)
            );

            bookRepository.save(book1);
            bookRepository.save(book2);
            bookRepository.save(book3);
            bookRepository.save(book4);
            bookRepository.save(book5);

            System.out.println("✓ Books seeded successfully");
        }

        System.out.println("=================================");
        System.out.println("Application ready!");
        System.out.println("Login credentials:");
        System.out.println("  Admin: admin / admin");
        System.out.println("  User:  user / user");
        System.out.println("=================================");
    }
}
