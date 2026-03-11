package com.jdc.test;

import org.junit.jupiter.api.Test;

import com.jdc.Person;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaTest {
	EntityManagerFactory emf;
	EntityManager em;

	@Test
	void test() {
		emf = Persistence.createEntityManagerFactory("class-field-mappings");
		em = emf.createEntityManager();
		var p = new Person();
		p.setName("Zuly");
		p.setAge(11);

		em.getTransaction().begin();
		em.persist(p);
		em.getTransaction().commit();
	}

}
