package hardware.service.booking.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class RegisterController {
    @GetMapping("/") public String getLandingPage(){return "landing-page";}
}
