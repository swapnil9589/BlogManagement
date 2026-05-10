//package Folders.configration;
//
//import io.github.bucket4j.Bandwidth;
//import io.github.bucket4j.Bucket;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.context.annotation.Bean;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.*;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Component
//public class RateLimiting extends OncePerRequestFilter {
//    public final Map<String, Bucket> cache = new ConcurrentHashMap<>();
//
//    @Bean
//    public Bucket createBucket() {
//        Bandwidth limit = Bandwidth.simple(5, Duration.ofMinutes(1));
//        return Bucket.builder().addLimit(limit).build();
//    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        String ip = request.getRemoteAddr();
//        Bucket bucket = cache.computeIfAbsent(ip, k -> createBucket());
//        if (bucket.tryConsume(1)) {
//            filterChain.doFilter(request, response);
//        } else {
//            response.setStatus(409);
//            response.getWriter().write("TOO MANY REQUEST PLEASE TRY AFTER 1 MINUTE");
//        }
//    }
//}