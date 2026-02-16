package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view")
public class ProductViewServilet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		ViewProductDAO view=new ViewProductDAO();
		ArrayList<ProductBeen> al = view.getProductData();
		
		req.setAttribute("list", al);
		req.getRequestDispatcher("ViewProduct.jsp").forward(req, resp);
		
		
	}
	

}
