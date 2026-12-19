package com.rays.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rays.bean.MarksheetBean;
import com.rays.model.MarksheetModel;
import com.rays.util.ServletUtility;

@WebServlet("/MarksheetListCtl")
public class MarksheetListCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		MarksheetModel model = new MarksheetModel();
		MarksheetBean bean = new MarksheetBean();
		int pageNo = 1;
		int pageSize = 5;

		List<MarksheetBean> list = null;
		try {
			list = model.search(bean, pageNo, pageSize);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		req.setAttribute("list", list);
		req.setAttribute("pageNo", pageNo);
		req.setAttribute("pageSize", pageSize);
		System.out.println("list size === > " + list.size());

		if (list.size() == 0) {
			req.setAttribute("errorMsg", "rocord not found");
		}

		ServletUtility.forward("MarksheetListView.jsp", req, resp);

	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String op = req.getParameter("operation");
		String ids[] = req.getParameterValues("ids");

		System.out.println("op == " + op);

		MarksheetModel model = new MarksheetModel();
		MarksheetBean bean = new MarksheetBean();
		int pageNo = Integer.parseInt(req.getParameter("pageNo"));
		int pageSize = 5;

		if (op.equals("previous")) {
			pageNo--;
		}

		if (op.equals("next")) {
			pageNo++;
		}

		if (op.equals("search")) {
			pageNo = 1;
			bean.setName(req.getParameter("name"));
		}

		if (op.equals("delete")) {
			if (ids != null && ids.length > 0) {
				for (String id : ids) {
					model.delete(Integer.parseInt(id));
				}
				req.setAttribute("succesMsg", "record deleted successfully");
			} else {
				req.setAttribute("errorMsg", "select at least one record to delete");
			}
		}

		List<MarksheetBean> list = null;
		try {
			list = model.search(bean, pageNo, pageSize);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		req.setAttribute("list", list);
		req.setAttribute("pageNo", pageNo);
		req.setAttribute("pageSize", pageSize);
		System.out.println("list size === > " + list.size());

		if (list.size() == 0) {
			req.setAttribute("errorMsg", "rocord not found");
		}

		ServletUtility.forward("MarksheetListView.jsp", req, resp);

	}

}
