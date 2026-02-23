package service;

import dto.TerminalDto;
import dto.TerminalModel;
import entities.Terminal;
import enums.Address;
import enums.GeneralStatus;
import repository.TerminalRepository;

import java.util.List;

public class TerminalService {
    private final TerminalRepository repository = new TerminalRepository();

    public String createTerminal(TerminalDto terminalDto) {
        Terminal terminal = new Terminal();
        terminal.setCreatedDateTime();
        long id = 1L;
        if (!repository.load().isEmpty()){
            id = repository.load().getLast().getId() + 1;
        }
        terminal.setId(id);
        terminal.setStatus(GeneralStatus.ACTIVE);
        terminal.setCreator(terminalDto.creator());
        terminal.setAddress(terminalDto.address());
        terminal.setCode(terminalDto.code());
        repository.save(List.of(terminal));
        return "Successfully created😊";
    }

    public Address getAddress(String code) {
        return repository.getAddress(code);
    }

    public List<TerminalModel> terminalShortInfos() {
        return repository.terminalShortInfos();
    }

    public Terminal existsById(Long id) {
        return repository.existsById(id);
    }

    public String changeAddressById(long id, Address value) {
        Terminal terminal = repository.changeAddressById(id, value);
        if (terminal == null) return "Successfully changed😊";
        return "Something went wrong";
    }

    public String changeCodeById(long id, String code) {
        Terminal terminal = repository.changeCodeById(id, code);
        if (terminal == null) return "Successfully changed😊";
        return "Something went wrong";
    }

    public GeneralStatus statusById(long id) {
        return repository.statusById(id);
    }

    public String changeStatusById(long id, GeneralStatus status) {
        GeneralStatus update = repository.changeStatusById(id, status);
        if (update.equals(status)){
            return "Successfully changed😊";
        }
        return "Something went wrong, status did not change";
    }

    public boolean deleteTerminalBycode(String code) {
        return repository.deleteTerminalBycode(code);
    }

    public boolean existsByCode(String code) {
        Terminal terminal = repository.existsByCode(code);
        return terminal != null;
    }
}
