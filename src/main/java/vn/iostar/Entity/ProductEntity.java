package vn.iostar.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")  // tên bảng trong database
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Double price;

    // Thêm mối quan hệ ngược lại với CategoryEntity
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false) // Khóa ngoại
    private CategoryEntity category;
}
