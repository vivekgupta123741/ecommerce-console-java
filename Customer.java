package com.ecommerce.model;

public class Customer {
	private int customerId;
	private String name;
	private String email;
	private String password;
	private int mobile;
	private String address;

	public Customer(int customerId, String name, String email, String password, int mobile2, String address) {
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.mobile = mobile2;
		this.address = address;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getMobile() {
		return mobile;
	}

	public void setMobile(int mobile) {
		this.mobile = mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Customer [ID=" + customerId + ", Name=" + name + ", Email=" + email + ", Mobile=" + mobile
				+ ", Address=" + address + "]";
	}
}
