package com.raj.repository;

import com.raj.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userrepository extends JpaRepository<User ,Long>
{

}
