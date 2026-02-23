package ui;

import controller.TerminalController;
import dto.TerminalModel;
import entities.Profile;
import entities.Terminal;
import enums.Address;
import enums.GeneralStatus;
import utils.ScannerUtil;

import java.util.List;


public class TerminalUi {
    private final TerminalController controller = new TerminalController();

    public void run(Profile profile) {
        while (true) {
            switch (menu()) {
                case 1 -> createTerminal(profile);
                case 2 -> terminalList();
                case 3 -> updateTerminal();
                case 4 -> deleteTerminal();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void deleteTerminal() {
        controller.terminalShortInfos().forEach(System.out::println);
        System.out.print("Enter the code of the terminal: ");
        String code = ScannerUtil.SCANNER_STR.next();
        if (!existsByCode(code)){
            System.out.println("Terminal not found");
            return;
        }
        boolean deleteBycode = controller.deleteTerminalBycode(code);
        if (deleteBycode){
            System.out.println("Successfully deleted");
            return;
        }
        System.out.println("Something went wrong");
    }

    private void updateTerminal() {
        terminalList();
        System.out.print("Enter the id of the terminal you want to make a change: ");
        long id = ScannerUtil.SCANNER_NUM.nextLong();
        if (!existsById(id)) {
            System.out.println("No terminal found");
            return;
        }
        while (true) {
            switch (updateMenu()) {
                case 1 -> changeAddress(id);
                case 2 -> changeCode(id);
                case 3 -> changeStatus(id);
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void changeStatus(long id) {
        GeneralStatus status = controller.statusById(id);
        if (status == null) {
            System.out.println("Something went wrong");
            return;
        }
        System.out.println("Current status of the terminal is " + status);
        for (int i = 0; i < GeneralStatus.values().length; i++) {
            if (!GeneralStatus.values()[i].equals(status)){
                System.out.println(i + 1 + "." + GeneralStatus.values()[i]);
            }
        }
        System.out.print("Enter which status you want to change with: ");
        int newStatus = ScannerUtil.SCANNER_NUM.nextInt();
        System.out.print("Are you sure you want to change it's status: yes/no ");
        String response = ScannerUtil.SCANNER_STR.next();
        System.out.println(responseChecker(response, controller.changeStatusById(id, GeneralStatus.values()[newStatus - 1])));
    }

    private void changeCode(long id) {
        String code = "";
        boolean checker = true;
        while (checker) {
            System.out.print("Enter a new code to update: ");
            code = ScannerUtil.SCANNER_STR.next();
            if (!existsByCode(code)) {
                checker = false;
            }
        }

        System.out.print("Are you sure you want to update the code: yes/no ");
        String response = ScannerUtil.SCANNER_STR.next();
        System.out.println(responseChecker(response, controller.changeCodeById(id, code)));
    }

    private void changeAddress(long id) {
        for (int i = 0; i < Address.values().length; i++) {
            System.out.println(i + 1 + "." + Address.values()[i]);
        }

        System.out.print("Enter the order of the place: ");
        int placeId = ScannerUtil.SCANNER_NUM.nextInt();
        System.out.print("Are you sure you want to change this terminal with this address: yes/no ");
        String response = ScannerUtil.SCANNER_STR.next();
        System.out.println(responseChecker(response, controller.changeAddressById(id, Address.values()[placeId - 1])));
    }

    private int updateMenu() {
        System.out.println("1.Address");
        System.out.println("2.Code");
        System.out.println("3.Status");
        System.out.print("What do you want to change: ");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }

    public void terminalList() {
        List<TerminalModel> models = controller.terminalShortInfos();
        if (models.isEmpty()) {
            System.out.println("No terminals yet");
            return;
        }
        models.forEach(System.out::println);
    }

    private int menu() {
        System.out.println("1.Create terminal");
        System.out.println("2.Terminal list");
        System.out.println("3.Update terminal");
        System.out.println("4.Delete terminal");
        System.out.print("Enter option: ");
        return ScannerUtil.SCANNER_NUM.nextInt();
    }

    private void createTerminal(Profile profile) {
        String code = "";
        boolean checker = true;
        while (checker) {
            System.out.print("Enter a new code: ");
            code = ScannerUtil.SCANNER_STR.next();
            if (!existsByCode(code)) {
                checker = false;
            }
        }
        for (int i = 0; i < Address.values().length; i++) {
            System.out.println(i + 1 + "." + Address.values()[i]);
        }
        System.out.print("Enter the id of the place: ");
        int placeId = ScannerUtil.SCANNER_NUM.nextInt();

        String createTerminal = controller.createPlace(profile, code, Address.values()[placeId - 1]);
        System.out.println(createTerminal);
    }

    private boolean existsByCode(String code) {
        return controller.existsByCode(code);
    }

    public Address getAddress(String code) {
        return controller.getAddress(code);
    }

    private boolean existsById(Long id) {
        Terminal terminal = controller.existsById(id);
        if (terminal == null) {
            return false;
        }
        return true;
    }

    private String responseChecker(String response, String nextPart) {
        if (!response.trim().equalsIgnoreCase("yes")) {
            return "See you next time😉";
        }
        return nextPart;
    }
}
