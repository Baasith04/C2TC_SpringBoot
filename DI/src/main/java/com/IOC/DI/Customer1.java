package com.IOC.DI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer1 {
	private int id;
	private String cname;
	
	@Autowired
	Customer2 cus2;
	@Autowired
	Customer3 cus3;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	
	public void show() {
		System.out.println("Customer1 Object Printed");
		cus2.show();
		cus3.show();
	}

}
