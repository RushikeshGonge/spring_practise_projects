package com.app.dto;

import java.time.LocalDateTime;

public class MovieDto {
	private int movieId;
	private String movieName;
	private LocalDateTime releaseDate;
	
	public MovieDto() {
		// TODO Auto-generated constructor stub
	}
	
	
	public MovieDto(int movieId, String movieName, LocalDateTime releaseDate) {
		super();
		this.movieId = movieId;
		this.movieName = movieName;
		this.releaseDate = releaseDate;
	}


	public int getMovieId() {
		return movieId;
	}
	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public LocalDateTime getReleaseDate() {
		return releaseDate;
	}
	public void setReleaseDate(LocalDateTime releaseDate) {
		this.releaseDate = releaseDate;
	}


	@Override
	public String toString() {
		return "MovieDto [movieId=" + movieId + ", movieName=" + movieName + ", releaseDate=" + releaseDate + "]";
	}
	
	
	
	
	

}
