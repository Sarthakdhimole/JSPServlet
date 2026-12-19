package com.rays.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.MarksheetBean;
import com.rays.model.MarksheetModel;
import com.rays.util.ServletUtility;


@WebServlet("/MarksheetCtl")

public class MarksheetCtl extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("In get method");
		ServletUtility.forward("MarksheetView.jsp", req, resp);
	}
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		MarksheetModel model= new MarksheetModel();
		MarksheetBean bean=new MarksheetBean();
		
		String rollNo = req.getParameter("rollNo");
		String name = req.getParameter("name");
		String phy = req.getParameter("physics");
		String che = req.getParameter("chemistry");
		String maths = req.getParameter("maths");
		
		

		try {

			bean.setRollNo(Integer.parseInt(rollNo));
			bean.setName(name);
			bean.setPhyics(Integer.parseInt(phy));
			bean.setChe(Integer.parseInt(che));
			bean.setMaths(Integer.parseInt(maths));

			model.add(bean);
			System.out.println("Roll No = " + rollNo);
			System.out.println("Physics = " + phy);
			System.out.println("Chemistry = " + che);
			System.out.println("Maths = " + maths);
			System.out.println("Name = " + name);
			
			req.setAttribute("successMsg", "user data add successfully");
		} catch (Exception e) {
			req.setAttribute("errorMsg", e.getMessage());
			e.printStackTrace();
		}
		
		ServletUtility.forward("MarksheetView.jsp", req, resp);
		
		
	}

}
