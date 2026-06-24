

package net.javaguides.sms.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        // Allow public endpoints (home, login, register, static resources)
        String uri = request.getRequestURI();
        if (uri.startsWith("/login") || uri.startsWith("/register") || uri.equals("/") || uri.startsWith("/index")
                || uri.startsWith("/css") || uri.startsWith("/js") || uri.startsWith("/images")) {
            return true;
        }

        if (session != null && session.getAttribute("adminUser") != null) {
            return true;
        }

        response.sendRedirect("/login");
        return false;
    }
}
