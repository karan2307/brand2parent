package com.b2p.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "confusions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Confusion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wrong_company_id")
    private Company wrongCompany;

    @Column(nullable = false, length = 2000)
    private String reason;
}
