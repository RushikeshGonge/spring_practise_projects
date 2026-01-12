package com.app.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.MovieDto;
import com.app.entity.MovieEntity;
import com.app.repo.MovieRepository;

@Service
public class MovieService {
	
	@Autowired
	private MovieRepository movieRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	
	public MovieDto addNewMovie(MovieDto dto)
	{
		MovieEntity e = modelMapper.map(dto,MovieEntity.class);
		movieRepository.save(e);
		return dto;
	}
	
	public MovieDto updateMovie(MovieDto dto)
	{
		Optional<MovieEntity> m = movieRepository.findById(dto.getMovieId());
		if(m.isPresent())
		{
			m.get().setMovieId(dto.getMovieId());
			movieRepository.save(modelMapper);
		}
	}
	

}
