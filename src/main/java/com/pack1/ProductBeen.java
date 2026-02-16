package com.pack1;

import java.io.Serializable;

public class ProductBeen implements Serializable {
	
	private String pcode;
	private String pname;
	private String pcomp;
	private String pprice;
	private String pqut;
	
	
	public String getPcode() {
		return pcode;
	}
	public void setPcode(String object) {
		this.pcode = object;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getPcomp() {
		return pcomp;
	}
	public void setPcomp(String pcomp) {
		this.pcomp = pcomp;
	}
	public String getPprice() {
		return pprice;
	}
	public void setPprice(String pprice) {
		this.pprice = pprice;
	}
	public String getPqut() {
		return pqut;
	}
	public void setPqut(String pqut) {
		this.pqut = pqut;
	}
	
	public ProductBeen() {
		
	}

}
