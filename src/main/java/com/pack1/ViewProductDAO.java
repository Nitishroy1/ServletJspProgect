package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewProductDAO {
	
	ArrayList<ProductBeen> p= new ArrayList<>();
	
	public ArrayList<ProductBeen> getProductData() {
		
		
		try {
			Connection con= DBConnect.getConnect();
			PreparedStatement pstmt = con.prepareStatement("select * from Product");
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
				ProductBeen pB=new ProductBeen();
				pB.setPcode(rs.getString(1));
				pB.setPname(rs.getString(2));
				pB.setPcomp(rs.getString(3));
				pB.setPprice(rs.getString(4));
				pB.setPqut(rs.getString(5));
				p.add(pB);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return p;
	}

}
