package hardware.service.booking.security;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Set;
import java.util.UUID;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class DemoAccessFilter implements Filter {
    private static final Set<String> PUBLIC_GET = Set.of("/", "/login", "/login-page", "/about-us");
    private static final Set<String> USER_GET = Set.of("/homepage", "/services", "/book-now", "/service-now", "/contact-us");
    private static final Set<String> USER_POST = Set.of("/process-book-form", "/contact-success");
    private static final Set<String> ADMIN_GET = Set.of("/e-homepage", "/get-admin-homepage", "/view-all-issues",
        "/view-completed-issues", "/view-pending-issues", "/search-users", "/profile-page");

    @Override public void doFilter(ServletRequest in, ServletResponse out, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req=(HttpServletRequest)in;
        HttpServletResponse res=(HttpServletResponse)out;
        String path=req.getServletPath();
        if (path==null || path.isEmpty()) path="/";
        String method=req.getMethod();
        boolean get=method.equals("GET") || method.equals("HEAD");
        boolean post=method.equals("POST");
        res.setHeader("X-Content-Type-Options","nosniff");
        res.setHeader("X-Frame-Options","DENY");
        res.setHeader("Referrer-Policy","no-referrer");
        if(path.startsWith("/resources/") && get){ chain.doFilter(in,out); return; }
        res.setHeader("Cache-Control","no-store");
        if(get && PUBLIC_GET.contains(path)){
            HttpSession session=req.getSession(true);
            if(session.getAttribute("demoCsrfToken")==null)
                session.setAttribute("demoCsrfToken", UUID.randomUUID().toString());
            chain.doFilter(in,out); return;
        }
        HttpSession session=req.getSession(false);
        if(session==null){res.sendRedirect(req.getContextPath()+"/");return;}
        if(post && !validToken(session,req)){res.sendError(403,"Invalid demo form token");return;}
        if(post && path.equals("/process-login")){chain.doFilter(in,out);return;}
        String role=(String)session.getAttribute("demoRole");
        if(post && path.equals("/logout")){
            session.invalidate();res.sendRedirect(req.getContextPath()+"/");return;
        }
        if(role==null){res.sendRedirect(req.getContextPath()+"/");return;}
        if(get && ((role.equals("user") && USER_GET.contains(path)) ||
                (role.equals("admin") && ADMIN_GET.contains(path)))){
            chain.doFilter(in,out);return;
        }
        if(post && role.equals("user") && USER_POST.contains(path)){
            synchronized(session){
                Integer n=(Integer)session.getAttribute("demoWrites");
                if(n!=null && n>=10){res.sendError(429,"Demo session write limit reached.");return;}
                session.setAttribute("demoWrites",n==null?1:n+1);
            }
            chain.doFilter(in,out);return;
        }
        res.sendError(403,"This route is not available for this demo account.");
    }
    private boolean validToken(HttpSession session,HttpServletRequest req){
        Object stored=session.getAttribute("demoCsrfToken");
        String supplied=req.getParameter("csrfToken");
        return stored instanceof String && supplied!=null && MessageDigest.isEqual(
            ((String)stored).getBytes(StandardCharsets.UTF_8),supplied.getBytes(StandardCharsets.UTF_8));
    }
}
