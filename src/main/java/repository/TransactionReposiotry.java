package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dto.TransactionModel;
import entities.Transaction;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionReposiotry {
    private final File file;
    private final ObjectMapper objectMapper;

    public TransactionReposiotry(){
        this.file = new File("src/main/resources/transactions.json");
        if (!file.exists()){
            try {
                file.createNewFile();
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }
        this.objectMapper = new ObjectMapper();
    }

    public void save(List<Transaction> transactions) {
        List<Transaction> response = load();
        try {
            response.addAll(transactions);
            objectMapper.writeValue(file, response);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<Transaction> load(){
        try {
            List<Transaction> transactions = objectMapper.readValue(file, new TypeReference<List<Transaction>>(){
            });
            if (transactions.isEmpty()){
                return new ArrayList<>();
            }
            return transactions;
        }catch (IOException e){
            System.out.println("No cards found");
        }
        return new ArrayList<>();
    }



    public void clear(){
        try {
            objectMapper.writeValue(file, new ArrayList<>());
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<TransactionModel> transactionModeListByDate(String today) {
        List<TransactionModel> transactionModels = load()
                .stream()
                .filter(transaction -> transaction.getDate().equals(today))
                .map(transaction -> new TransactionModel(transaction.getCardNumber(), transaction.getProfile().getName(), transaction.getProfile().getSurname(), transaction.getTerminalCode(), transaction.getAddress(), transaction.getAmount(), transaction.getDate()))
                .toList();
        if (transactionModels.isEmpty()){
            return new ArrayList<>();
        }
        return transactionModels;
    }
}
