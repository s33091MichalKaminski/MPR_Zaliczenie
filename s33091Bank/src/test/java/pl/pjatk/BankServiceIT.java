package pl.pjatk;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BankServiceIT {

    @Autowired
    private BankService bankService;

    @Test
    void shouldRegisterDepositAndTransfer() {

        int id = bankService.registerClient(100);

        boolean deposit = bankService.deposit(id, 50);
        assertThat(deposit).isTrue();

        boolean transfer = bankService.transfer(id, 20);
        assertThat(transfer).isTrue();

        Client client = bankService.getClient(id);
        assertThat(client.getBalance()).isEqualTo(130);
    }
}
