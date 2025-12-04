package com.bank.credit.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="credit")
public class Credit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="credit_id")
    private Long creditId;

    @Column(name="customer_id")
    private Long customerId;

    @Column
    private String type;

    @Column
    private Double amount;

    @Column
    private Double balance;

    @Column 
    private LocalDateTime grantedDate;

    @Column
    private Short paymentsNumber;

    @Column
    private Double paymentValue;

    @Column
    private Short paymentsDelayed;

    @Column
    private Double interestRate;

    @Column
    private String status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
