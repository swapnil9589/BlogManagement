//package folders.utilitiesConfigrations.configration;
//
//import io.github.bucket4j.Bucket;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Slf4j
//@Component
//public class RateLimiting extends OncePerRequestFilter {
//    Map<String, Bucket> cache = new ConcurrentHashMap<>();
//
//
//    public Bucket createBucket() {
//        return Bucket.builder().addLimit(limit -> limit.capacity(5).refillGreedy(5, Duration.ofMinutes(1))).build();
//
//    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String ip = request.getRemoteAddr();
//        Bucket bucket = cache.computeIfAbsent(ip, key -> createBucket());
//        log.info(request.getRemoteUser());
//        if (bucket.tryConsume(1)) {
//            filterChain.doFilter(request, response);
//        } else {
//
//            response.setStatus(429);
//            response.getWriter().write("TOO MANY REQUEST: TRY AFTER 1 MINUTE ");
//        }
//
//    }
//}