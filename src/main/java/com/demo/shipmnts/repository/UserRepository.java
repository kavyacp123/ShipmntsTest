package com.demo.shipmnts.repository;

import com.demo.shipmnts.entity.User;
import jakarta.validation.constraints.Email;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    //@Query("""
  //      SELECT User from User  where User.user_to.Id=:id
//""")
     //User findByUser_toId(@Param("id") Long id) ;


    boolean existsByemail(@Email String email);

    User findByEmail(String email);

    boolean existsByUser_toId(@NonNull Long toId);

     Optional<User> findById(Long id);
}
