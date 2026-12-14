package com.api.rest.dto;

import java.util.Collection;

import lombok.Data;

@Data
public class VotoResult {
	
	private int totalVotos;
	private Collection<OpcionCount> results;

}
