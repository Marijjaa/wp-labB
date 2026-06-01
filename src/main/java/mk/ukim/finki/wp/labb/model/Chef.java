package mk.ukim.finki.wp.labb.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Table
@Entity
public class Chef {
    @Id
    @GeneratedValue
    private Long id;
    private String firstName;
    private String lastName;
    private String bio;

    @OneToMany(mappedBy = "chef")
    private List<Dish> dishes = new ArrayList<>();

    public Chef(String firstName, String lastName, String bio) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
    }
}
