package ui;

import entities.Profile;
import utils.ScannerUtil;

public class AdminUi {
    private final CardUi cardUi = new CardUi();
    private final TerminalUi terminalUi = new TerminalUi();
    private final TransactionUi transactionUi = new TransactionUi();

    public void run(Profile profile) {
        while (true) {
            switch (menu()) {
                case 1 -> cardUi.run(profile);
                case 2 -> terminalUi.run(profile);
                case 3 -> transactionUi.run(profile);
                case 0 -> {
                    return;
                }
            }
        }
    }

    private int menu() {
        System.out.println("1.Card menu");
        System.out.println("2.Terminal menu");
        System.out.println("3.Transaction menu");
        System.out.println("4.User menu");
        System.out.println("0.Exit");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }
}
