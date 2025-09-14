package com.example.demo;

import jakarta.persistence.*;


@Entity
public class Todo {
	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id private Long id;
	
	
	
	private String title;
	
	private boolean done = false;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public boolean isDone() {
		return done;
	}

	public void setDone(boolean done) {
		this.done = done;
	}
	
	
}
