package vn.iostar.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iostar.Entity.ProductEntity;
@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long>  {

}
