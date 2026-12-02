package client;

import proxy.BankAcccount;
import proxy.EBankService;
import proxy.Ebank;

import java.util.List;

public class ClientWS {
    public static void main(String[] args) {
        EBankService middleware = new Ebank().getEBankServicePort();
        System.out.println(middleware.convertEuroToDH(6500));
        BankAcccount bankAcount = middleware.getAccount(1);
        System.out.println(bankAcount.getAccount());
        System.out.println(bankAcount.getBalance());
        System.out.println(bankAcount.getCreatedAt());

        List<BankAcccount> acccounts = middleware.accountList();
        acccounts.forEach(acc->{
            System.out.println("-----------------");
            System.out.println(acc.getAccount());
            System.out.println(acc.getBalance());
            System.out.println(acc.getCreatedAt());
        });
    }
}
