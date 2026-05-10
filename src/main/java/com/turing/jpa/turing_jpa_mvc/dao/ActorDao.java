package com.turing.jpa.turing_jpa_mvc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turing.jpa.turing_jpa_mvc.model.entity.Actor;

@Repository
public interface ActorDao extends JpaRepository<Actor, Long>{

}
