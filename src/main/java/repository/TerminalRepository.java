package repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import dto.CardOwnerModel;
import dto.CardUserModel;
import dto.TerminalModel;
import entities.CardUser;
import entities.Profile;
import entities.Terminal;
import enums.Address;
import enums.GeneralStatus;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TerminalRepository {
    private final File file;
    private final ObjectMapper objectMapper;

    public TerminalRepository() {
        this.file = new File("src/main/resources/terminals.json");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        this.objectMapper = new ObjectMapper();
    }

    public void save(List<Terminal> terminals) {
        List<Terminal> response = load();
        try {
            response.addAll(terminals);
            objectMapper.writeValue(file, response);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Terminal> load() {
        try {
            List<Terminal> terminals = objectMapper.readValue(file, new TypeReference<List<Terminal>>() {
            });
            if (terminals.isEmpty()) {
                return new ArrayList<>();
            }
            return terminals;
        } catch (IOException e) {
            System.out.println("No cardUsers found");
        }
        return new ArrayList<>();
    }


    public void clear() {
        try {
            objectMapper.writeValue(file, new ArrayList<>());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Address getAddress(String code) {
        return load()
                .stream()
                .filter(terminal -> terminal.getCode().equalsIgnoreCase(code))
                .map(Terminal :: getAddress)
                .findFirst()
                .orElse(null);
    }

    public List<TerminalModel> terminalShortInfos() {
        return load()
                .stream()
                .map(terminal -> new TerminalModel(terminal.getId(), terminal.getCode(), terminal.getStatus(), terminal.getAddress(), terminal.getCreatedDateTime()))
                .toList();
    }

    public Terminal existsById(Long id) {
        return load()
                .stream()
                .filter(terminal -> terminal.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Terminal changeAddressById(long id, Address value) {
        List<Terminal> terminals = load();
        terminals
                .stream()
                .filter(t -> t.getId().equals(id))
                .findAny()
                .ifPresent(terminal -> {
                    terminal.setAddress(value);
                    terminals.removeIf(t -> t.getId().equals(id));
                    terminals.add(terminal);
                    clear();
                    save(terminals);
                });
        return null;
    }

    public Terminal changeCodeById(long id, String code) {
        List<Terminal> terminals = load();
        terminals
                .stream()
                .filter(terminal -> terminal.getId().equals(id))
                .findFirst()
                .ifPresent(terminal -> {
                    terminal.setCode(code);
                    terminals.removeIf(t -> t.getId().equals(id));
                    terminals.add(terminal);
                    clear();
                    save(terminals);
                });
        return null;
    }

    public GeneralStatus statusById(long id) {
        return load()
                .stream()
                .filter(terminal -> terminal.getId().equals(id))
                .map(Terminal::getStatus)
                .findFirst()
                .orElse(null);
    }

    public GeneralStatus changeStatusById(long id, GeneralStatus status) {
        List<Terminal> terminals = load();
        load()
                .stream()
                .filter(terminal -> terminal.getId().equals(id))
                .findFirst()
                .ifPresent(terminal -> {
                    terminal.setStatus(status);
                    terminals.removeIf(t -> t.getId().equals(id));
                    terminals.add(terminal);
                    clear();
                    save(terminals);
                });
        return load()
                .stream()
                .filter(terminal ->  terminal.getId().equals(id))
                .map(Terminal::getStatus)
                .findAny()
                .orElse(null);
    }

    public boolean deleteTerminalBycode(String code) {
        List<Terminal> terminals = load();
        terminals.removeIf(terminal -> terminal.getCode().equals(code));
        clear();
        save(terminals);
        return true;
    }

    public Terminal existsByCode(String code) {
        return load()
                .stream()
                .filter(terminal -> terminal.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }
}
