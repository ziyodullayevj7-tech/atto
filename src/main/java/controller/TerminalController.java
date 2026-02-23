package controller;

import dto.TerminalDto;
import dto.TerminalModel;
import entities.Profile;
import entities.Terminal;
import enums.Address;
import enums.GeneralStatus;
import service.TerminalService;

import java.util.List;

public class TerminalController {
    private final TerminalService service = new TerminalService();

    public String createPlace(Profile profile, String code, Address value) {
        return service.createTerminal(new TerminalDto(profile, code, value));
    }

    public Address getAddress(String code) {
        return service.getAddress(code);
    }

    public List<TerminalModel> terminalShortInfos() {
        return service.terminalShortInfos();
    }

    public Terminal existsById(Long id) {
        return service.existsById(id);
    }

    public String changeAddressById(long id, Address value) {
        return service.changeAddressById(id, value);
    }

    public String changeCodeById(long id, String code) {
        return service.changeCodeById(id, code);
    }

    public String changeStatusById(long id, GeneralStatus status) {
        return service.changeStatusById(id, status);
    }

    public GeneralStatus statusById(long id) {
        return service.statusById(id);
    }

    public boolean deleteTerminalBycode(String code) {
        return service.deleteTerminalBycode(code);
    }

    public boolean existsByCode(String code) {
        return service.existsByCode(code);
    }
}
