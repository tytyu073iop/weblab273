package by.bsu.biryuk.weblab273;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private int accountId;

    @Column
    private Double balance;

    @Column
    private Boolean isActive;
}
