package com.prayag.repository;

import com.prayag.entitiesmodel.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {


}
