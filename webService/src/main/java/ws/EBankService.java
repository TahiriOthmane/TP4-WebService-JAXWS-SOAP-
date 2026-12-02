package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

@WebService(serviceName = "Ebank")
public class EBankService {

    @WebMethod(operationName = "ConvertEuroToDH")
    public double convert( @WebParam(name="amount") double mt){
        return mt * 11.4;
    }
    public BankAcccount getAccount(@WebParam(name="id") int accountId){
        return new BankAcccount(accountId, 1000+Math.random()*10000, new Date());
    }
    public List<BankAcccount> accountList(){
        return List.of(
                new BankAcccount(1, 1000+Math.random()*10000, new Date()),
                new BankAcccount(2, 1000+Math.random()*10000, new Date()),
                new BankAcccount(3, 1000+Math.random()*10000, new Date())
        );
    }

}
