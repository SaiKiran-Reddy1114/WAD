package wadexamples;
import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;

@WebServlet("/sum")
public class SumServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        int a = Integer.parseInt(req.getParameter("a"));
        int b = Integer.parseInt(req.getParameter("b"));
        res.setContentType("text/html");
        res.getWriter().println("<p>Sum = " + (a+b) + "</p>");
    }
}

@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String name = req.getParameter("name");
        Cookie c = new Cookie("username", name);
        c.setMaxAge(60*60);
        res.addCookie(c);
        res.getWriter().println("Cookie set for " + name + "<br><a href='cookie'>Show cookie</a>");
    }
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        Cookie[] cookies = req.getCookies();
        String user = "Guest";
        if(cookies!=null) for(Cookie c: cookies) if("username".equals(c.getName())) user = c.getValue();
        res.getWriter().println("Hello " + user);
    }
}

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    // simple hard-coded auth for demo
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String u = req.getParameter("user"), p = req.getParameter("pass");
        res.setContentType("text/html");
        if("admin".equals(u) && "pass".equals(p)) res.getWriter().println("Authenticated");
        else res.getWriter().println("Invalid credentials");
    }
}
