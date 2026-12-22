package com.rays.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.rays.common.BaseDTO;

@Entity
@Table(name = "st_movie")
public class MovieDTO extends BaseDTO {
	@Column(name = "title", length = 50)
	private String title;
	@Column(name = "genre", length = 50)
	private String genre;
	@Column(name = "duration")
	private Integer duration;
	@Column(name = "rating")
	private Double rating;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public Integer getDuration() {
		return duration;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	@Override
	public String getValue() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUniqueKey() {
		// TODO Auto-generated method stub
		return "title";
	}

	@Override
	public String getUniqueValue() {
		// TODO Auto-generated method stub
		return title;
	}

	@Override
	public String getLabel() {
		// TODO Auto-generated method stub
		return "Movie Name ";
	}

	@Override
	public String getTableName() {
		// TODO Auto-generated method stub
		return "Movie";
	}

}
