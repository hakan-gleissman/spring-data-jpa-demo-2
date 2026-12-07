package se.sprinto.hakan.jpauser;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.sprinto.hakan.jpauser.model.User;
import se.sprinto.hakan.jpauser.repository.UserRepository;

import java.util.List;

@SpringBootApplication
public class JpaUserApplication implements CommandLineRunner {
    //spring kommer att injecta en instans av userRepository
    private final UserRepository userRepository;

    //spring anropar denna konstruktor själv
    public JpaUserApplication(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public static void main(String[] args) {
        SpringApplication.run(JpaUserApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        IO.println("Applikationen startad");

        User user = new User("hakan.gleissman@sprinto.se",
                "hakan123");

        //userRepository.save(user);

        List<User> users = userRepository.findByUsername("hakan123");

        for (User user1 : users) {
            IO.println("Användare med email: " + user1.getEmail());
        }


    }
}
