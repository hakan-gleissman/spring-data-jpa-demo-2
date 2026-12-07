package se.sprinto.hakan.jpauser.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.sprinto.hakan.jpauser.model.User;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    //namnkonvention!
    List<User> findByUsername(String username);
}
