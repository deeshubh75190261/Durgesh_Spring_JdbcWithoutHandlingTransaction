import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.infotech.model.Account;
import com.infotech.service.BankService;
import com.infotech.service.BankServiceImpl;

public class Test {

	@SuppressWarnings("resource")
	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

		BankService bankService = context.getBean("bankService", BankServiceImpl.class);
		
		Account fromAccount=new Account();
		fromAccount.setAccountNumber(1122334455L);
		
		Account toAccount=new Account();
		toAccount.setAccountNumber(5544332211L);
		
		bankService.transferFund(fromAccount, toAccount, 1000.00);
		

	}

}
