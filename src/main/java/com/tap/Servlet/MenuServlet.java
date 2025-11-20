package com.tap.Servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOimpl.DAOMenuImpl;
import com.tap.dao.MenuDAO;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
// import jakarta.servlet.annotation.WebServlet; // REMOVE THIS LINE
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @WebServlet("/menu") // REMOVE THIS LINE
public class MenuServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        // ... existing code ...
		int resid=Integer.parseInt(req.getParameter("restaurantId"));
		MenuDAO menudaoimpl=new DAOMenuImpl();
		List<Menu> allMenuByRestaurant=menudaoimpl.getMenusByRestaurantId(resid);
		req.setAttribute("allMenuByRestaurant", allMenuByRestaurant);
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req,res);
	}
}
