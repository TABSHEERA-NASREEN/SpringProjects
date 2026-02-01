package com.example.demo;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.*;

public interface AlienRepo extends JpaRepository<Alien,String> {

	List<Alien> findByName(String name); //Query DSL -Domain specific language
	
	
	@Query("from Alien where name= :aname")
	List<Alien> find(@Param("aname") String name);


}
