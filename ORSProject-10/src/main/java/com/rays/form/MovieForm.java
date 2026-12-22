package com.rays.form;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.MovieDTO;

public class MovieForm extends BaseForm {
	@NotEmpty(message = "Title is required")
	private String title;

	@NotEmpty(message = "Genre is required")
	private String genre;

	@NotNull(message = "Rating is required")
	private Double rating;

	@NotNull(message = "Duration is required")
	private Integer duration;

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

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public Integer getDuration() {
		return duration;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	@Override
	public BaseDTO getDto() {

		MovieDTO dto = initDTO(new MovieDTO());
		dto.setTitle(title);
		dto.setGenre(genre);
		dto.setDuration(duration);
		dto.setRating(rating);
		return dto;
	}

}
