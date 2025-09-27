package vn.iostar.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.iostar.Entity.CategoryEntity;

public interface ICategoryService {

    List<CategoryEntity> findAll();

    Page<CategoryEntity> findAll(Pageable pageable);

    Optional<CategoryEntity> findById(Long id);

    CategoryEntity save(CategoryEntity entity);

    void deleteById(Long id);

    // 🔍 Tìm kiếm có phân trang
    Page<CategoryEntity> findByNameContaining(String name, Pageable pageable);

    // 🔍 Tìm kiếm không phân trang
    List<CategoryEntity> findByNameContaining(String name);
}
