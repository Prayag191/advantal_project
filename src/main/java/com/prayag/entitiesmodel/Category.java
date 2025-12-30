package com.prayag.entitiesmodel;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.core.SpringVersion;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    @NotNull
    @Column(unique = true)
    private String CategoryId;

    @ManyToOne
    private Category parentCategory;

    @NotNull
    private Integer level;
}
