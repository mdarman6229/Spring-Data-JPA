package com.app.raghu.Exceptionn;

public class ProductNotFoundException extends RuntimeException {
	
	public ProductNotFoundException() {
		super();
	}
	public ProductNotFoundException(String msg) {
		super(msg);
	}

}
