<%@page import="java.util.Iterator"%>
<%@page import="com.pack1.ProductBeen"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
 <center> 
 <h3>
    <%
     ArrayList<ProductBeen> p =(ArrayList<ProductBeen>) request.getAttribute("list");
    
    if(p.size()==0){
    	out.println("No Product Data Avalabal");
    }
    else{
    Iterator<ProductBeen> it=p.iterator();
    while(it.hasNext()){
    	ProductBeen pb =it.next();
    	 out.println(pb.getPcode()+" "+pb.getPname()+" "+ pb.getPcomp()+" "+pb.getPprice()+" "+pb.getPqut());
    	 out.println("\n");
    	 
    }
    }
    
    %>
 
 
 </h3>
 
  <jsp:include page="index.html"></jsp:include>
 

</body>
</html>