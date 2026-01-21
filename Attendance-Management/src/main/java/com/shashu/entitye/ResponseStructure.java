package com.shashu.entitye;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseStructure<T> {
	
	private int stautscode;
	
	private String message;
	
	private T data;

}
