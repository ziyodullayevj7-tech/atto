package dto;

import entities.Profile;
import enums.Address;
import service.TransactionService;

import java.util.List;

public class TransactionController {
    private final TransactionService service = new TransactionService();

    public String makeTransaction(Profile profile, String cardNumber, String terminalCode, Address address) {
        return service.makeTransaction(new TransactionDto(profile, cardNumber, terminalCode, address));
    }

    public List<TransactionModel> transactionModeList() {
        return service.transactionModeList();
    }

    public List<TransactionModel> transactionModeListByDate(String today) {
        return service.transactionModeListByDate(today);
    }
}
