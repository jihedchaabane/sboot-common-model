package com.chj.gr;

import java.io.Serializable;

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
public class IdentityData implements Serializable {
	private static final long serialVersionUID = -6864795927952131099L;
	
	private String id;
	private String type;
	private String number;

}
