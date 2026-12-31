package com.zeus.controller;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.zeus.domain.Member;
import com.zeus.domain.Person;

import lombok.extern.java.Log;

//화면으로부터 요청을 받으면 반응을 한다.
@Log
@Controller
public class HomeController {
	// 1.브라우저에서 객방식으로 ("/"루트페이지)를 요청하면 home() 작동이 된다. view 에서 sc.home()
	// http://localhost:8080/home
	@GetMapping("/home")
	public String home(Locale locale, Model model) {
		// home.jsp 데이터를 전달 현재시간정보를 전달
		// String strDate = String.format("%d년도 월 일 시간 분 초", date.getYear(),
		// date.getMonth() + 1, date.getDate());
		//LocalDateTime date = LocalDateTime.now();
		//DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		//String formatted = date.format(formatter);
		String strDate = "오늘의 날씨는 매우 좋아요";
		model.addAttribute("strDate", strDate);
		return "home";
		//model.addAttribute("formatted", formatted);

		//log.info("환영합니다. 지역은 " + locale);
	}

	@GetMapping("/home2")
	public String home2(Model model) {

		return "home2";
	}
	
	@GetMapping("/home3")
	public String home3(Model model) {
//		Set<String> ls = new HashSet<String>();
//		ls.add("홍길동");
//		ls.add("저길동");
//		ls.add("구길동");
		
//		String[] ls = {"홍길동1","저길동1","구길동1"};
		List<String> ls = Arrays.asList("홍길동2","저길동2","구길동2");
		
		model.addAttribute("ls", ls);
		
		return "home3";
	}
	@GetMapping("/home4")
	public String home4(Model model) {
		Map<String, String> map = new HashMap();
		map.put("userId","user1234");		
		map.put("userPw","pw1234");		
		map.put("userEmail","eocjf830@naver.com");		
		map.put("userName","홍길동");
		
		model.addAttribute("map", map);
		
		return "home4";
	}
	@GetMapping("/home5")
	public String home5(Model model) {
		Member member = new Member();
		List<String> hobbyList = Arrays.asList("Music","movie");
		member.setHobbyList(hobbyList);
		model.addAttribute("member",member);
		
		
		return "home5";
	}
	@GetMapping("/home6")
	public void home6(Model model) {
		model.addAttribute("message","안녕하세요");		
		
		
	}

	@GetMapping("/person")
	public String person(Model model) {
		Person person = Person.builder().name("kdc").age(35).phone("01012341234").build();
		model.addAttribute("person", person);
		return "person";
	}
	
	@RequestMapping(value = { "/person2" }, method = RequestMethod.GET)
	public String person2(Model model) {
		Person person = Person.builder().name("kdc").age(35).phone("01012341234").build();
		model.addAttribute("person", person);
		return "person2";
	}
	// 2. List<Student> 작업을 하고, 해당데이터를 home.jsp에 전달한다. >> view에 전달한다.
	// 3. 브라우저 화면에 보여줄 home.jsp 콜한다.
	// 브라우저 요청했을때 로그파일을 기록물을 남긴다.

	// View Resolver(뷰 해결자) /WEB-INF/views/home.jsp

	// 1.브라우저에서 "/" 요청하면 home() 작동이 된다. view 에서 sc.home()
	// http://localhost:8080/member
//	@RequestMapping(value = "/member")
//	public String member() {
//		return "member";
//	}
}
