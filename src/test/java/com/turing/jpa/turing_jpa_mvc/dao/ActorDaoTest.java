package com.turing.jpa.turing_jpa_mvc.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.jpa.turing_jpa_mvc.model.entity.Actor;
import com.turing.jpa.turing_jpa_mvc.model.entity.Gender;
import com.turing.jpa.turing_jpa_mvc.model.entity.Name;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class ActorDaoTest {

	@Autowired
	ActorDao actorDao;

	@Test
	public void testInsertAcotr() {

		Actor actor = new Actor();
//		Name name = new Name();
		
		actor.setFirstName("Kyaw Ko Ko");
		actor.setLastName("Hein");
		
		actor.setGender(Gender.Male);
		
		Date birthDate = new GregorianCalendar(2004,01,19).getTime();
		actor.setBirthday(birthDate);

		this.actorDao.save(actor);
		assertNotNull(actor.getId());

		log.info("Actor Saved " + actor);
	}
	
//	@Test
	public void updateBirthDate() {
		Optional<Actor> actorResult = this.actorDao.findById(1L);
		Actor actor = actorResult.get();
		
		Date birthDate = new GregorianCalendar(1956,10,30).getTime();
		actor.setBirthday(birthDate); 
		
		this.actorDao.save(actor);
	}

//	@Test
//	public void testFormulaGetData() {
//		Optional<Actor> actorResult = this.actorDao.findById(1L);
//		Actor actor = actorResult.get();
//		
//		log.info("Actor's FullName is " + actor.getFullName());
//		log.info("Actor's Age is " + actor.getAge());
//		
//		assertEquals("Tom Hanks", actor.getFullName());
//		assertEquals(68, actor.getAge());
//	}
}
