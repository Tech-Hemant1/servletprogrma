package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class EmpServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req,ServletResponse res) throws ServerException,IOException {
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		String emp_name=req.getParameter("ename");
		String emp_id=req.getParameter("eid");
		String emp_salary=req.getParameter("esal");
		String emp_exp=req.getParameter("e");
	}
}
