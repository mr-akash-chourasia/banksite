package com.medha.sdfcbankProject_withSpring.Controller;

import com.medha.sdfcbankProject_withSpring.Model.AccountOpening;
import com.medha.sdfcbankProject_withSpring.Services.ServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyController {

    @Autowired
    private ServiceImp service;


    @RequestMapping("/home")
    public String homepage() {
        return "Homepage";
    }


    @RequestMapping("/showingAccountOpenPAge")
    public String showingAccountOpenPAge() {
        return "AccountOpen";
    }

    @RequestMapping("/submit")
    public String savingdata(AccountOpening accountOpening, ModelMap map) {
        service.aacountsave(accountOpening);
        map.put("ACCOUNT_NO", accountOpening.getAccno());
        map.put("nameof_Acc", accountOpening.getName());
        map.put("password_psw", accountOpening.getPassword());

        return "Success";
    }

    @RequestMapping("/balance")
    public String balancemethodshoing() {

        return "Checkbalance";
    }

    @RequestMapping("/checkBalance")
    public String checkBalance(@RequestParam("accno") Integer accno,
                               @RequestParam("password") String password,
                               @RequestParam("name") String name,
                               ModelMap model) {
        Double balance = service.Cheking(accno, password, name);

        if (balance != null) {
            model.put("balance", balance);
            model.put("name", name);
        }
        return "balancePage";
    }
    @RequestMapping("/deposit")
   public String Deposit(){
        return "Deposit";
    }


    @RequestMapping("/DepositPlus")
    public String Deposit( @RequestParam Integer accno,@RequestParam double deposit,ModelMap map ,AccountOpening accountOpening){

     map.put("depositary",service.Deposit(accno,deposit,accountOpening));
        return "redirect:/deposit";
    }

    @RequestMapping("/closeAccount")
    public String deleteacPage(){
        return "delete";
    }

    @RequestMapping("/deleteAccount")
    public String deleteAccount( @RequestParam Integer accno){

        service.delete(accno);
        return "redirect:/home";
    }


    @RequestMapping("/withdraw")
    public String withdrowpage(){
        return "withdraw";}

    @RequestMapping("/withdrowamoount")
    public String withdrowamoount(  @RequestParam Integer accno,@RequestParam double withdrawammount,ModelMap map ,AccountOpening accountOpening){

        service.withdraw (accno ,withdrawammount,accountOpening);
        return "redirect:/home";
    }

    }



