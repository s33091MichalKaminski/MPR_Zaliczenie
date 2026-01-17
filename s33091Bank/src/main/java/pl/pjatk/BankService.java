package pl.pjatk;

import org.springframework.stereotype.Component;

@Component
public class BankService {

    private final ClientStorage clientStorage;

    public BankService(ClientStorage clientStorage) {
        this.clientStorage = clientStorage;
    }

    public int registerClient(double startBalance) {
        int id = clientStorage.register(startBalance);
        System.out.println("Status rejestracji: Zarejestrowano klienta ID=" + id + " --- saldo=" + startBalance);
        return id;
    }

    public Client getClient(int clientId) {
        return clientStorage.findById(clientId);
    }

    public boolean deposit(int clientId, double amount) {

        Client client = clientStorage.findById(clientId);

        if (client == null) {
            System.out.println("Status operacji DECLINED: klient nie istnieje ID=" + clientId);
            return false;
        }

        if (amount <= 0) {
            System.out.println("Status operacji DECLINED: kwota musi być > 0");
            return false;
        }

        double newBalance = client.getBalance() + amount;
        client.setBalance(newBalance);
        clientStorage.save(client);

        System.out.println("Status operacji ACCEPTED: wpłata " + amount + " --- nowe saldo=" + newBalance);
        return true;
    }

    public boolean transfer(int clientId, double amount) {

        Client client = clientStorage.findById(clientId);

        if (client == null) {
            System.out.println("Status operacji DECLINED: klient nie istnieje ID=" + clientId);
            return false;
        }

        if (amount <= 0) {
            System.out.println("Status operacji DECLINED: kwota musi być > 0");
            return false;
        }

        if (client.getBalance() < amount) {
            System.out.println("Status operacji DECLINED: brak środków --- saldo=" + client.getBalance());
            return false;
        }

        double newBalance = client.getBalance() - amount;
        client.setBalance(newBalance);
        clientStorage.save(client);

        System.out.println("Status operacji ACCEPTED:: przelew " + amount + " --- nowe saldo=" + newBalance);
        return true;
    }
}
