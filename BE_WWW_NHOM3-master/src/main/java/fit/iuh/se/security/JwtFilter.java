package fit.iuh.se.security;

import fit.iuh.se.entities.UserAccount;
import fit.iuh.se.repositories.UserAccountRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j // Sử dụng log thay cho System.out
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserAccountRepository userRepo;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            try {
                if (jwtUtils.validateToken(token)) {
                    String email = jwtUtils.extractEmail(token);
                    UserAccount user = userRepo.findByEmail(email).orElse(null);

                    if (user != null && user.getIsActive()) {
                        // Spring Security hasRole("ADMIN") sẽ tìm "ROLE_ADMIN"
                        String roleName = user.getIsAdmin() ? "ROLE_ADMIN" : "ROLE_USER";

                        UsernamePasswordAuthenticationToken auth =
                                new UsernamePasswordAuthenticationToken(
                                        user, // Lưu cả object user vào principal để dùng sau này
                                        null,
                                        List.of(new SimpleGrantedAuthority(roleName))
                                );
                        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(auth);

                        log.info("Authenticated user: {}, Role: {}", email, roleName);
                    }
                }
            } catch (Exception e) {
                log.error("JWT Authentication failed: {}", e.getMessage());
            }
        }

        filterChain.doFilter(request, response);
    }
}