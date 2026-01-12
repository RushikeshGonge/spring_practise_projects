package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.MovieDto;
import com.app.service.MovieService;

@RestController
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	@PostMapping("/addMovie")
	public ResponseEntity<MovieDto> addMovie(@RequestBody MovieDto dto)
	{
		movieService.addNewMovie(dto);
		return ResponseEntity.ok(dto);
		
	}

}
