
package com.veronica.devweb2.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Object logged = request.getSession().getAttribute("LOGGED_IN");
        if (logged != null && (Boolean) logged) return true;
        response.sendRedirect("/login");
        return false;
    }
}
