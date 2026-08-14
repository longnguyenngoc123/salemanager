package com.test.salemanager.entity;

import com.test.salemanager.dto.SaleLeadResponseDTO;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "saleLead")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SaleLead {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerName;
    private String email;
    private String status;

    @OneToMany(mappedBy = "saleLead", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("timestamp ASC")
    private List<Activities> activities = new ArrayList<>();
}