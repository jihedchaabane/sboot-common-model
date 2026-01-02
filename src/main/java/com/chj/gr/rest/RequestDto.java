package com.chj.gr.rest;

import java.util.List;

import com.chj.gr.RowData;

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
public class RequestDto {

	private String message;
	private List<RowData> data;
}
