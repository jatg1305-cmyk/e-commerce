package cl.prodi.practica.entity;

import cl.prodi.practica.entity.pivotes.CustomerRolEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "customers")
public class CustumerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    private String phone;

    private String address;

    @OneToMany(targetEntity = CustomerRolEntity.class,mappedBy = "customerRolId",
            cascade = CascadeType.ALL,orphanRemoval = true)
    private List<CustomerRolEntity> custumerRols = new ArrayList<>();

}
