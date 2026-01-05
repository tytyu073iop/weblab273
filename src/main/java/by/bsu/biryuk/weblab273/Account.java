package by.bsu.biryuk.weblab273;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int accountId;

    @Column
    private Double balance = 0.0;

    @Column
    private boolean isActive = true;
}
