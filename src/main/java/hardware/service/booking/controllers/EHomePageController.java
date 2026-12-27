package hardware.service.booking.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import hardware.service.booking.DAO.UserDaoImpl;
import hardware.service.booking.DTO.UpdatePasswordDto;
import hardware.service.booking.DTO.UserDto;
import hardware.service.booking.DTO.UserEmailDto;
import hardware.service.booking.DTO.UserIssueDto;
import hardware.service.booking.DTO.UserLoginDto;
import hardware.service.booking.servicelayer.SendMessage;
import jakarta.servlet.http.HttpSession;

@Controller
public class EHomePageController {

	private UserDaoImpl userDaoImpl = new UserDaoImpl();
	
	@RequestMapping("/e-homepage")
	public String getHomePage(Model model)
	{
		
		int totalCount = userDaoImpl.getCount();
		model.addAttribute("totalCount",totalCount);
		
		int completedCount = userDaoImpl.getCompletedCount();
		model.addAttribute("completedCount",completedCount);
		
		int pendingCount = userDaoImpl.getPendingCount();
		model.addAttribute("pendingCount",pendingCount);
		
		return "e-homepage";
	}
	
	@RequestMapping("/view-all-issues")
	public String getAllIssue(Model model)
	{
		
		List<UserIssueDto> users = userDaoImpl.getUserAllDetails();
		
		model.addAttribute("users",users);
		
		return "issues";
	}
	
	@RequestMapping("/view-completed-issues")
	public String getCompletedIssue(Model model)
	{
		List<UserIssueDto> users = userDaoImpl.getUserAllDetailsByCompletedStatus();
		
		model.addAttribute("users",users);
		
		return "issues";
	}
	
	@RequestMapping("/view-pending-issues")
	public String getPendingIssue(Model model)
	{
		
		List<UserIssueDto> users = userDaoImpl.getUserAllDetailsByPendingStatus();
		
		model.addAttribute("users",users);
		
		return "issues";
	}

	
	@RequestMapping("/profile-page")
	public String getPerformancePage(Model model,HttpSession session)
	{
		String email = (String) session.getAttribute("email");
		
		if(email==null)
		{
			return "e-homepage";
		}
		
		UserLoginDto user = userDaoImpl.getAdminDetails(email);
		
		model.addAttribute("users",user);
		
		return "profile";
	}

	
	@RequestMapping("/search-users")
	public String getUserIssues(Model model,UserDto user)
	{

		List<UserIssueDto> users = userDaoImpl.getUserIssues(user.getEmail());

		model.addAttribute("users",users);
		
		return "issues";
	}

}
