package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/submitProduct")
public class AddProductServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		  ProductBeen pb=new ProductBeen();
		  pb.setPcode(req.getParameter("pcode"));
		  pb.setPname(req.getParameter("pname"));
		  pb.setPcomp(req.getParameter("pcomp"));
		  pb.setPprice(req.getParameter("pprice"));
		  pb.setPqut(req.getParameter("pqty"));
		  
		 
		  AddProductDAO ad=new AddProductDAO();
		 int rowCount =ad.addProduct(pb);
		 if(rowCount >0) {
		    
			 req.setAttribute("msg","Product Record Inserted Succesfully!!!...");
			 req.getRequestDispatcher("productAdd.jsp").forward(req, resp);
			 
		 }
		 else {
			 throw new RuntimeException("Product Record NOt inserted");
		 }
		  
		  
	}
	

}
