package com.jdc;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
@Table(name = "person_tbl")
public class Person {
	@Id
	private int id;
	private String name;
	private int age;
}
