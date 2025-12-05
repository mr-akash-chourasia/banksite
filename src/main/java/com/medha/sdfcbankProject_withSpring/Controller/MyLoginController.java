package com.medha.sdfcbankProject_withSpring.Controller;

import com.medha.sdfcbankProject_withSpring.Model.Ragiser;
import com.medha.sdfcbankProject_withSpring.Services.servicelogin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyLoginController {

    @Autowired
    private servicelogin loginservice;

    @RequestMapping("/")
    public String loginpage(){
        return "Loginpage";
    }
//    @RequestMapping("/login")
//    public String loginpageimplementation(
//                                          @RequestParam String userpassword,
//                                          @RequestParam String userEmail,ModelMap map){
//       boolean okk= loginservice.checklogin(userpassword, userEmail);
//       if (okk){
//
//            return "redirect:/home";
//        }
//        else{
//            return "redirect:/login";
//        }

   // }

    @RequestMapping("/ragistration")
    public String ragistrationpage(){
        return "ragister";
    }

    @RequestMapping("/ragisters")
    public String ragistration(Ragiser ragister, ModelMap map){
        boolean okey=loginservice.savedatauser(ragister);
        if (okey){
            map.put("okey","login success_Full");
            return "redirect:/ragistration";
        }
        else{
            map.put("failed","Faild");
            return "redirect:/";
        }

    }}
