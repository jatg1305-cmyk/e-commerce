package cl.prodi.practica.entity.pivotes;

import cl.prodi.practica.entity.CustumerEntity;
import cl.prodi.practica.entity.RoleEntity;
import cl.prodi.practica.entity.ids.CustomerRolId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@IdClass(CustomerRolId.class)
public class CustomerRolEntity {

    @Id
    @JoinColumn(name = "customer_Id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CustumerEntity custumerRolId;

    @Id
    @JoinColumn(name = "role_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private RoleEntity roleId;
}
