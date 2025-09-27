package vn.iostar.Entity;

import java.io.Serializable;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "categories") // trùng tên bảng
public class CategoryEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id") // ✅ khớp tên cột trong DB
    private Long categoryId;

    @Column(name = "category_name", length = 200, nullable = false)
    private String name;

    // ✅ mappedBy phải trùng với field bên ProductEntity
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<ProductEntity> products;
}
