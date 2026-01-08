package com.app.raghu.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.app.raghu.bean.User;

@Controller
public class userController {
	
	//path /info,Method: GET
//	@RequestMapping(value="/info",method = RequestMethod.GET)
//	public String showUserpage(
//			Model model
//			ModelMap model
//			) {
//		
//		System.out.println(model.getClass().getName());
//		
//		model.addAttribute("uname", "Ajay Raj");
//		model.addAttribute("cname", "SBMS");
//		return "UserHome";
//	}

//  sending one user object
	
	@RequestMapping(value="/ob",method = RequestMethod.GET)
	public String showUserOb(Model model) {
		
		User u=new User(10,"Ajay Raj","SBMS");
		model.addAttribute("ob",u);
		
		List<User> list=Arrays.asList(
				new User(101,"Arman","Muz"),
				new User(102,"Firoz","kanti"),
				new User(103,"Arman","Muz"),
				new User(104,"Daud","kanti"),
				new User(105,"Kitanu","Muz"),
				new User(106,"Firoz","kanti")
				);
		model.addAttribute("listObj",list);
		
		
		return "UserData";
	}
    

}
