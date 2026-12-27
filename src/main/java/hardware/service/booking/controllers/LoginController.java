package hardware.service.booking.controllers;

import hardware.service.booking.DAO.UserDaoImpl;
import hardware.service.booking.DTO.UserLoginDto;
import hardware.service.booking.security.DemoPasswords;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@Controller
public class LoginController {
    private final UserDaoImpl dao=new UserDaoImpl();

    @GetMapping("/login")
    public String getLogin(@ModelAttribute("userLogin") UserLoginDto user){return "login";}
    @GetMapping("/login-page")
    public String getLoginPage(@ModelAttribute("userLogin") UserLoginDto user){return "login-page";}

    @PostMapping("/process-login")
    public String processLogin(@Valid @ModelAttribute("userLogin") UserLoginDto user,BindingResult result,
            HttpServletRequest req,HttpSession session,Model model,@RequestParam("user") String userType){
        boolean admin="admin".equals(userType);
        String view=admin?"login-page":"login";
        if(!admin && !"user".equals(userType)) {model.addAttribute("errorMessage","Invalid demo role.");return view;}
        if(result.hasErrors())return view;
        Integer attempts=(Integer)session.getAttribute("demoLoginAttempts");
        if(attempts!=null && attempts>=8){model.addAttribute("errorMessage","Demo login attempt limit reached. Restart your session.");return view;}
        session.setAttribute("demoLoginAttempts",attempts==null?1:attempts+1);
        UserLoginDto actual=admin?dao.getAdminDetails(user.getEmail()):dao.getUserDetails(user.getEmail());
        if(actual==null || !actual.getUserName().equals(user.getUserName()) ||
           !DemoPasswords.matches(user.getPassWord(),actual.getPassWord())){
            model.addAttribute("errorMessage","Your username or password is invalid"); return view;
        }
        req.changeSessionId();
        session.setAttribute("demoRole",admin?"admin":"user");
        session.setAttribute("email",actual.getEmail());
        session.setAttribute("userName",actual.getUserName());
        session.setAttribute("demoCsrfToken",UUID.randomUUID().toString());
        session.removeAttribute("demoLoginAttempts");
        session.setMaxInactiveInterval(1800);
        return admin?"redirect:/e-homepage":"redirect:/homepage";
    }
}
