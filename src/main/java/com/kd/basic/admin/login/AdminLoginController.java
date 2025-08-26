package com.kd.basic.admin.login;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@RequestMapping("/admin/*")
@Controller
public class AdminLoginController {
	
	private final AdminLoginService adminLoginService;
	private final PasswordEncoder passwordEncoder;
	
	// 관리자 로그인주소
	@GetMapping("/")
	public String ad_login() {
		
		return "/admin/ad_login";
	}
	
	@PostMapping("/admin_ok")
	public String ad_loginok(AdminLoginVO dto, HttpSession session, RedirectAttributes rttr) throws Exception {
		
		AdminLoginVO vo = adminLoginService.ad_login(dto.getAd_userid());
		
		String url = "";
		String msg = ""; 
		
		if(vo != null) {
			if(passwordEncoder.matches(dto.getAd_passwd(), vo.getAd_passwd())) {
				
				vo.setAd_passwd(""); 
				
				session.setAttribute("admin_auth", vo);
				
				url = "/admin/ad_menu";
				
			}else {
				url = "/admin/";
				msg = "pwfail";
			}
		}else {
			url = "/admin/";
			msg = "idfail";
		}
		
		rttr.addFlashAttribute("msg", msg);
		
		return "redirect:" + url;
	}
	
	@GetMapping("/ad_menu")
	public String menu() {
		
		return "admin/ad_menu";
	}
}
