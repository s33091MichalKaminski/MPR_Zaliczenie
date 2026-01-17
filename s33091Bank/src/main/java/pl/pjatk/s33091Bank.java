package pl.pjatk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class s33091Bank implements CommandLineRunner {

    private final BankService bankService;

    public s33091Bank(BankService bankService) {
        this.bankService = bankService;
    }

    public static void main(String[] args) {
        SpringApplication.run(s33091Bank.class, args);
    }

    @Override
    public void run(String[] args) {

        int id1 = bankService.registerClient(200);

        bankService.deposit(id1, 20);

        bankService.transfer(id1, 300);

        bankService.deposit(id1, 100);

        bankService.transfer(id1, 225);

        bankService.transfer(id1, 2137);

        bankService.deposit(50, 100);

        Client client = bankService.getClient(id1);
        System.out.println("INFO: klient ID=" + client.getId() + " --- saldo=" + client.getBalance());
    }
}
