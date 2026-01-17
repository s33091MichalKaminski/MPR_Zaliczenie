package pl.pjatk;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BankServiceMock {

    @Mock
    private ClientStorage clientStorage;

    @InjectMocks
    private BankService bankService;

    @Test
    void shouldReturnFalse_whenClientDoesNotExist() {

        when(clientStorage.findById(10)).thenReturn(null);

        boolean result = bankService.transfer(10, 50);

        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnFalse_whenNotEnoughMoney() {

        Client client = new Client(1, 100);

        when(clientStorage.findById(1)).thenReturn(client);

        boolean result = bankService.transfer(1, 200);

        assertThat(result).isFalse();
    }
}
