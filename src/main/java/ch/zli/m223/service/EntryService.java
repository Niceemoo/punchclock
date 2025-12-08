package ch.zli.m223.service;

import ch.zli.m223.model.Entry;
import ch.zli.m223.model.Employee;
import ch.zli.m223.repository.EntryRepository;
import ch.zli.m223.repository.EmployeeRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class EntryService {

    @Inject
    EntryRepository entryRepository;

    @Inject
    EmployeeRepository employeeRepository;

    public List<Entry> findAll() {
        return entryRepository.listAll();
    }

    public Entry findById(Long id) {
        return entryRepository.findById(id);
    }

    @Transactional
    public Entry createEntry(Entry entry) {
        if (entry.getEmployee() != null && entry.getEmployee().getId() != null) {
            Employee employee = employeeRepository.findById(entry.getEmployee().getId());
            if (employee == null) {
                throw new IllegalArgumentException("Employee not found");
            }
            entry.setEmployee(employee);
        }
        entryRepository.persist(entry);
        return entry;
    }

    /**
     * Löscht einen Zeiteintrag anhand seiner ID.
     * 
     * @param id Die ID des zu löschenden Eintrags
     * @return true wenn erfolgreich gelöscht, false wenn nicht gefunden
     */
    @Transactional
    public boolean deleteEntry(Long id) {
        return entryRepository.deleteById(id);
    }

    /**
     * Aktualisiert einen bestehenden Zeiteintrag.
     * 
     * @param id Die ID des zu aktualisierenden Eintrags
     * @param entry Die neuen Daten für den Eintrag
     * @return Der aktualisierte Eintrag oder null wenn nicht gefunden
     */
    @Transactional
    public Entry updateEntry(Long id, Entry entry) {
        Entry existingEntry = entryRepository.findById(id);
        if (existingEntry == null) {
            return null;
        }
        
        // Aktualisiere die Felder
        existingEntry.setCheckIn(entry.getCheckIn());
        existingEntry.setCheckOut(entry.getCheckOut());
        
        // Aktualisiere den Employee falls angegeben
        if (entry.getEmployee() != null && entry.getEmployee().getId() != null) {
            Employee employee = employeeRepository.findById(entry.getEmployee().getId());
            if (employee == null) {
                throw new IllegalArgumentException("Employee not found");
            }
            existingEntry.setEmployee(employee);
        }
        
        // Panache persistiert automatisch bei @Transactional
        return existingEntry;
    }
}

