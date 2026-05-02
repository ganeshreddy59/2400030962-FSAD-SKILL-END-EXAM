package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    String name;
    String description;

    @Temporal(TemporalType.DATE)
    Date date;

    String status;
}
