package ui;

import dto.TransactionController;
import dto.TransactionModel;
import entities.Profile;
import utils.ScannerUtil;

import java.time.LocalDateTime;
import java.util.List;

public class TransactionUi {
    private final TransactionController controller = new TransactionController();

    public void run(Profile profile) {
        while (true) {
            switch (menu()) {
                case 1 -> transactionList();
                case 3 -> statistics();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void statistics() {
        while (true) {
            switch (statisticsMenu()) {
                case 1 -> todayTransaction();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void todayTransaction() {
        String today = String.valueOf(LocalDateTime.now().getDayOfMonth());
        List<TransactionModel> models = controller.transactionModeListByDate(today);
        if (models.isEmpty()){
            System.out.println("No transaction today yet");
            return;
        }
        models.forEach(System.out::println);
    }

    private int statisticsMenu() {
        System.out.println("1.Today's transactions");
        System.out.println("2.Daily transactions");
        System.out.println("3.Period transactions");
        System.out.println("4.Transactions by card");
        System.out.println("0.Back");
        System.out.print("Enter option: ");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }

    private void transactionList() {
        List<TransactionModel> models = controller.transactionModeList();
        if (models.isEmpty()) {
            System.out.println("No transaction yet");
            return;
        }
        models.forEach(System.out::println);
    }

    private int menu() {
        System.out.println("1.Transaction list");
        System.out.println("2.Company card balance");
        System.out.println("3.Statistics");
        System.out.println("0.Back");
        System.out.print("Enter option: ");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }
}
