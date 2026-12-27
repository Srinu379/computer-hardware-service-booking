package hardware.service.booking.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Set;
import jakarta.servlet.http.HttpServletResponse;

import hardware.service.booking.DAO.UserDaoImpl;
import hardware.service.booking.DTO.UserBookDto;
import hardware.service.booking.DTO.UserIdDto;
import hardware.service.booking.DTO.UserMessageDto;
import hardware.service.booking.DTO.UserMessageSendDto;
import hardware.service.booking.DTO.UserServiceDto;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class HomePageController {

	private UserDaoImpl userDaoImpl = new UserDaoImpl();
	
	@RequestMapping("/about-us")
	public String getAboutPage()
	{
		return "about-us";
	}
	
	@RequestMapping("/contact-us")
	public String getContactPage(HttpSession session,Model model,UserMessageDto user)
	{
		String email = (String) session.getAttribute("email");
		String userName = (String) session.getAttribute("userName");
		
		user.setEmail(email);
		user.setUserName(userName);
		
		model.addAttribute("user",user);
		
		return "contact";
	}
	
	@PostMapping("/contact-success")
	public String getContactSuccessPage(UserMessageSendDto msg,HttpSession session,HttpServletResponse response) {
        String body=msg.getMessage();
        if(body==null || body.isBlank() || body.length()>500){response.setStatus(400);return "database-failed";}
        String email=(String)session.getAttribute("email");
        UserIdDto actual=userDaoImpl.getUserId(email);
        msg.setId(java.util.UUID.randomUUID().toString());
        msg.setUserId(actual.getId());
        msg.setMessage("Synthetic portfolio contact request");
        if(userDaoImpl.getMessageCount()>=1000){response.setStatus(429);return "database-failed";}
        userDaoImpl.insert(msg);
        return "contact-success";
    }

	@RequestMapping("/homepage")
	public String getHomePage()
	{
		return "homepage";
	}
	
	@RequestMapping("/services")
	public String getServicePage()
	{
		return "services";
	}
	
	@RequestMapping("/book-now")
	public String getBookPage(@RequestParam("Service") String serviceName,@ModelAttribute("UserBookDto") UserBookDto user,HttpSession session)
	{
		String email = (String) session.getAttribute("email");
		String userName = (String) session.getAttribute("userName");
		if(!Set.of("Hardware Repair","System Upgrades","Data Recovery","Network Setup","Virus Removal","Custom PC Building").contains(serviceName))
            return "database-failed";
        String issue = serviceName;
		String description = serviceName;
		
		if(email==null || userName==null)
		{
			return "landing-page";
		}
		
		user.setEmail(email);
		user.setUserName(userName);
		user.setIssue(issue);
		user.setDescription(description);
		
		return "book-form";
	}
	
	@PostMapping("/process-book-form")
	public String getSuccessPage(@Valid @ModelAttribute("UserBookDto") UserBookDto user,BindingResult result,HttpSession session,HttpServletResponse response) {
        if(result.hasErrors()) return "book-form";
        Set<String> services=Set.of("Hardware Repair","System Upgrades","Data Recovery","Network Setup","Virus Removal","Custom PC Building");
        if(!services.contains(user.getIssue()) || user.getDescription()==null || user.getDescription().isBlank()){
            response.setStatus(400);return "database-failed";
        }
        if(userDaoImpl.getCount()>=1000){response.setStatus(429);return "database-failed";}
        String email=(String)session.getAttribute("email");
        UserIdDto actual=userDaoImpl.getUserId(email);
        actual.setIssue(user.getIssue());
        actual.setDescription("Synthetic demo request: "+user.getIssue());
        userDaoImpl.insert(actual);
        return "service-request-successful";
    }

	@RequestMapping("/service-now")
	public String getServiceNowPage(Model model,HttpSession session)
	{
		
		String email = (String) session.getAttribute("email");
		
		if(email==null)
		{
			return "landing-page";
		}		
		
		UserServiceDto userServiceDto = userDaoImpl.getUserServiceId(email);
		
		List<UserServiceDto> userServiceDetails = userDaoImpl.getUserServiceDetails(userServiceDto.getId());
		
		model.addAttribute("userServiceDetails",userServiceDetails);

		return "service-now";
	}
	
}
