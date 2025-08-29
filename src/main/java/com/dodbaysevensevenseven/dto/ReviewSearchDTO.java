package com.dodbaysevensevenseven.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ReviewSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer reviewId;
	
	private String reviewTitle;
	
	private String reviewContent;
	
	private Date reviewDate;
	
}
