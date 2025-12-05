package com.medha.sdfcbankProject_withSpring.Services;

import com.medha.sdfcbankProject_withSpring.Model.AccountOpening;
import com.medha.sdfcbankProject_withSpring.Repositry.BankRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceImp implements CrudOperation {
    @Autowired
    private BankRepo repo;
    @Override
    public AccountOpening aacountsave( AccountOpening accountOpening) {

        return repo.save(accountOpening);
    }

    @Override
    public double Cheking(Integer accno, String password, String name) {
 double balance=0.0;
            List<AccountOpening> all = repo.findAll();   // get all customers


            for (int i = 0; i < all.size(); i++) {

                AccountOpening a = all.get(i);

                if (a.getAccno().equals(accno) &&
                        a.getPassword().equals(password) &&
                        a.getName().equals(name)) {
                    balance=a.getOpeningAmmount();
                    return balance;  // return balance
                }
            }
        return balance;
    }


//    @Override
//    public Double Cheking(Integer accno, String password, String name) {
//        if (accno.equals("accono") && password.equals("password") && name.equalsIgnoreCase("name")) {
//            return accountOpening.getOpeningAmmount(); // Example balance
//        }
//
//        if ()
//            return accountOpening.getOpeningAmmount();
//    }

    @Override
    public AccountOpening Deposit(int accno ,double deposit,AccountOpening accountOpening) {

        AccountOpening getone1=repo.findById(accno).get();
        double oldblance= getone1.getOpeningAmmount();
        oldblance=oldblance+deposit;
        getone1.setOpeningAmmount(oldblance);
        return repo.save(getone1);
    }

    @Override
    public AccountOpening withdraw(int accno, double withdrawammount, AccountOpening accountOpening) {
        AccountOpening getone=repo.findById(accno).get();
        double oldblance= getone.getOpeningAmmount();
        oldblance=oldblance-withdrawammount;
        getone.setOpeningAmmount(oldblance);
        return repo.save(getone);
    }


    @Override
    public void delete(int accno) {
        repo.deleteById(accno);
    }


}
