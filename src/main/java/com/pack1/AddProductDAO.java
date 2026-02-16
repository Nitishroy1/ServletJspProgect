package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddProductDAO {
	
	
	public int addProduct(ProductBeen p) {
		int rowCount=0;
		
		try {
			 Connection con=DBConnect.getConnect();
			 PreparedStatement pstmt = con.prepareStatement("insert into product values(?,?,?,?,?)");
			 pstmt.setString(1,p.getPcode() );
			 pstmt.setString(2,p.getPname() );
			 pstmt.setString(3,p.getPcomp() );
			 pstmt.setString(4,p.getPprice() );
			 pstmt.setString(5,p.getPqut() );
			 
			 rowCount=pstmt.executeUpdate();
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rowCount;
	}
	

}
