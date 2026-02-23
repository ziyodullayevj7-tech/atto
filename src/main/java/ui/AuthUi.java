package ui;

import controller.AuthController;
import controller.CardUserController;
import dto.ProfileDto;
import dto.ProfileModel;
import dto.TransactionController;
import dto.Verification;
import entities.Profile;
import enums.Address;
import utils.ScannerUtil;

public class AuthUi {
    private final AuthController authController = new AuthController();
    private final UserUi userUi = new UserUi();
    private final AdminUi adminUi = new AdminUi();
    private final TerminalUi terminalUi = new TerminalUi();
    private final CardUserController cardUserController = new CardUserController();
    private final TransactionController transactionController = new TransactionController();

    public void run() {
        while (true) {
            switch (menu()) {
                case 1 -> login();
                case 2 -> register();
                case 3 -> verification();
                case 4 -> makePayment();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void makePayment() {
        System.out.print("Enter your card number: ");
        String cardNumber = ScannerUtil.SCANNER_STR.next();
        System.out.print("Enter your card password: ");
        String cardPassword = ScannerUtil.SCANNER_STR.next();
        terminalUi.terminalList();
        System.out.print("Enter the terminal code: ");
        String terminalCode = ScannerUtil.SCANNER_STR.next();
        Profile profile = cardUserController.cardExistsByNumberAndPassword(cardNumber, cardPassword);
        Address address = terminalUi.getAddress(terminalCode);
        if (profile == null){
            System.out.println("Card not found");
            return;
        }
        if (address == null){
            System.out.println("No terminal found");
            return;
        }

        String transaction = transactionController.makeTransaction(profile, cardNumber, terminalCode, address);
        System.out.println(transaction);
    }

    private void verification() {
        String botUserName = "@bankingSystemRegisterBot";
        System.out.println("Get your confirmation code vie this bot:");
        System.out.println("https://t.me/" + botUserName + "?start");
        System.out.println("When you are in the bot, enter /start go through the stages and come here to confirm your profile");
        System.out.print("Enter your phone number: ");
        String phone = ScannerUtil.SCANNER_STR.next();
        System.out.print("Enter the code you got from telegram: ");
        String code = ScannerUtil.SCANNER_STR.next();
        Verification verification = new Verification(phone, code);
        String response = authController.verification(verification);
        System.out.println(response);
    }

    public void login() {
        System.out.print("Enter your phone number: ");
        String phone = ScannerUtil.SCANNER_STR.next();
        System.out.print("Enter your password: ");
        String password = ScannerUtil.SCANNER_STR.next();
        ProfileModel profileModel = authController.login(phone, password);
        if (profileModel != null){
            switch (profileModel.role()){
                case USER -> userUi.run(profileModel.profile());
                case ADMIN -> adminUi.run(profileModel.profile());
            }
        }
    }


    public void register() {
        System.out.print("Enter your first name: ");
        String name = ScannerUtil.SCANNER_STR.next();
        System.out.print("Enter your surname: ");
        String surname = ScannerUtil.SCANNER_STR.next();
        System.out.print("Enter your phone number: ");
        String phone = ScannerUtil.SCANNER_STR.next();
        System.out.print("Create a new password: ");
        String password = ScannerUtil.SCANNER_STR.next();
        String register = authController.register(new ProfileDto(name, surname, phone, password));
        System.out.println(register);
    }

    private int menu() {
        System.out.println("1.Login");
        System.out.println("2.Register");
        System.out.println("3.Veirification");
        System.out.println("4.Make payment");
        System.out.println("0.Exit");
        System.out.print("Enter option: ");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }
}
