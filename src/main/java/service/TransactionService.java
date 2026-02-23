package service;

import dto.TransactionDto;
import dto.TransactionModel;
import entities.Transaction;
import repository.TransactionReposiotry;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionService {
    private final TransactionReposiotry reposiotry = new TransactionReposiotry();
    private final CardUserService cardUserService = new CardUserService();

    public String makeTransaction(TransactionDto transactionDto) {
        Transaction transaction = new Transaction();
        transaction.setCreatedDateTime();
        long id = 1L;
        if (!reposiotry.load().isEmpty()){
            id = reposiotry.load().getLast().getId() + 1;
        }
        transaction.setId(id);
        transaction.setCardNumber(transactionDto.cardNumber());
        transaction.setTerminalCode(transactionDto.terminalCode());
        transaction.setAddress(transactionDto.address());
        transaction.setAmount(1700.0);
        boolean balanceChecker = cardUserService.balanceCheckerByCardNUmber(transactionDto.cardNumber(), transaction.getAmount());
        if (!balanceChecker){
            return "Insufficient balance";
        }
        transaction.setProfile(transactionDto.profile());
        reposiotry.save(List.of(transaction));
        return "Successfully payed😊";
    }

    public List<TransactionModel> transactionModeList() {
        if (!reposiotry.load().isEmpty()){
            List<TransactionModel> models = reposiotry
                    .load()
                    .stream()
                    .map(transaction -> new TransactionModel(transaction.getCardNumber(), transaction.getProfile().getName(), transaction.getProfile().getSurname(), transaction.getTerminalCode(), transaction.getAddress(), transaction.getAmount(), getDate(transaction.getCreatedDateTime())))
                    .toList();
            if (models.isEmpty()){
                return new ArrayList<>();
            }
            return models;
        }
        return new ArrayList<>();
    }

    public String getDate(String createdDateTime){
        LocalDateTime date = LocalDateTime.parse(createdDateTime);
        return String.valueOf(date.getDayOfMonth());
    }

    public List<TransactionModel> transactionModeListByDate(String today) {
        return reposiotry.transactionModeListByDate(today);
    }
}
