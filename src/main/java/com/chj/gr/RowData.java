package com.chj.gr;

import java.io.Serializable;
import java.util.List;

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
public class RowData implements Serializable {
	
	private static final long serialVersionUID = -8758500101360045358L;

	private String source;
	private String type;
	private String name;
	private boolean active;
	private List<IdentityData> identities;
	private String jobId;
	private String chunkId;
	
	
}
