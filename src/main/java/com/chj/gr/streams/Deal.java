package com.chj.gr.streams;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Deal {
	
	private String transactionId;
	private String make;
	private String model;
	private String year;
	private String saleTimestamp;
	private String dealerId;
	private String dealerName;
	private String state;
	private String price;

}
