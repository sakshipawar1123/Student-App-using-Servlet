package com.miniprojectfilter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebFilter("/Login")
public class LogFilter extends HttpFilter implements Filter {
  
    public LogFilter() {
        super();
        
    }

	public void destroy() {
		
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;
		
		String username = req.getParameter("txtName");
		String password = req.getParameter("txtPass");
		
		if(username.equals("bitcode") && password.equals("bitcode")) {
			HttpSession session = req.getSession();
			session.setAttribute("user", username);
			// pass the request along the filter chain
			chain.doFilter(request, response);
		}
		else {
			res.setContentType("text/html");
			RequestDispatcher rd = req.getRequestDispatcher("./index.html");
			rd.include(req, res);
		}
	}

	
	public void init(FilterConfig fConfig) throws ServletException {
		
	}

}