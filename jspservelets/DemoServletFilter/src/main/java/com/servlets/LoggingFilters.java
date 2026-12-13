package com.servlets;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;

@WebFilter("/*")   // applies to all URLs
public class LoggingFilters implements Filter {

    public void init(FilterConfig config) {
        System.out.println("Filter started");
    }

    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        System.out.println("Request received");

        chain.doFilter(request, response); // VERY IMPORTANT

        System.out.println("Response sent");
    }

    public void destroy() {
        System.out.println("Filter stopped");
    }
}
