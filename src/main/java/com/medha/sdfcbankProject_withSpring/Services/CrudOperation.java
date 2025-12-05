package com.medha.sdfcbankProject_withSpring.Services;

import com.medha.sdfcbankProject_withSpring.Model.AccountOpening;

public interface CrudOperation {
    public AccountOpening aacountsave(AccountOpening accountOpening);
    public double Cheking( Integer accno, String password, String name);
    public void delete(int accno);
    public AccountOpening Deposit(int accno ,double deposit,AccountOpening accountOpening);
    public AccountOpening withdraw(int accno ,double withdrawammount,AccountOpening accountOpening);
}
