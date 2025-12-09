package ch.zli.m223.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entry Entität (Zeiteintrag).
 * - Gehört zu einem Employee (N:1)
 * - Kann eine Category haben (N:1)
 * - Kann mehrere Tags haben (N:M)
 */
@Entity
@Table(name = "entry")
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime checkIn;

    private LocalDateTime checkOut;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Employee employee;

    /**
     * Mehrere Entries können eine Category referenzieren (N:1).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @JsonIgnoreProperties({"entries", "hibernateLazyInitializer", "handler"})
    private Category category;

    /**
     * Mehrere Entries können mehrere Tags referenzieren (N:M).
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "entry_tag",
        joinColumns = @JoinColumn(name = "entry_id"),
        inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    @JsonIgnoreProperties({"entries", "hibernateLazyInitializer", "handler"})
    private Set<Tag> tags = new HashSet<>();

    public Entry() {
    }

    public Entry(LocalDateTime checkIn, Employee employee) {
        this.checkIn = checkIn;
        this.employee = employee;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDateTime checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDateTime checkOut) {
        this.checkOut = checkOut;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Set<Tag> getTags() {
        return tags;
    }

    public void setTags(Set<Tag> tags) {
        this.tags = tags;
    }

    public void addTag(Tag tag) {
        this.tags.add(tag);
        tag.getEntries().add(this);
    }

    public void removeTag(Tag tag) {
        this.tags.remove(tag);
        tag.getEntries().remove(this);
    }
}
