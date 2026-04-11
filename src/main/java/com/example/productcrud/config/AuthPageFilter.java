package com.example.productcrud.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Component
public class AuthPageFilter extends OncePerRequestFilter {
    private static final Set<String> AUTH_PAGES = Set.of("/login", "/register");

    @Override
    protected void doFilterInternal(final HttpServletRequest request,
                                    final HttpServletResponse response,
                                    final FilterChain filterChain)
            throws ServletException, IOException {

        String requestURI = request.getRequestURI();

        if (AUTH_PAGES.contains(requestURI)) {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (authentication != null && authentication.isAuthenticated()
                    && !"anonymousUser".equals(authentication.getPrincipal())) {
                response.sendRedirect("/products");
                return;
            }
        }

        // Lanjutkan filter chain untuk request lainnya
        filterChain.doFilter(request, response);
    }
}