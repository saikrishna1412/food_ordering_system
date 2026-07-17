package com.food.ordering.system.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class UserSessionInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Allow pre-flight CORS OPTIONS requests
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String uri = request.getRequestURI();

        // 1. Identify authorization headers
        String authHeader = request.getHeader("Authorization");
        String token = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }

        boolean hasValidToken = false;
        Long userId = null;
        String role = null;
        String username = null;

        if (token != null && jwtTokenProvider.validateToken(token)) {
            hasValidToken = true;
            userId = jwtTokenProvider.getUserIdFromToken(token);
            role = jwtTokenProvider.getRoleFromToken(token);
            username = jwtTokenProvider.getUsernameFromToken(token);

            // Store attributes in request context for controller access
            request.setAttribute("userId", userId);
            request.setAttribute("role", role);
            request.setAttribute("username", username);
        }

        // 2. Perform route access checks
        // Route: Admin Dashboard and admin-only management
        if (uri.startsWith("/api/admin")) {
            if (!hasValidToken) {
                response.sendError(HttpStatus.UNAUTHORIZED.value(), "Access denied: Missing or invalid authentication token.");
                return false;
            }
            if (!"ADMIN".equalsIgnoreCase(role)) {
                response.sendError(HttpStatus.FORBIDDEN.value(), "Access denied: Insufficient privileges.");
                return false;
            }
        }

        // Route: Order placement, cart checkout, order history tracking
        if (uri.startsWith("/api/orders")) {
            if (!hasValidToken) {
                response.sendError(HttpStatus.UNAUTHORIZED.value(), "Access denied: Login required to manage orders.");
                return false;
            }
        }

        return true;
    }
}
