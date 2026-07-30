package africa.estore.markethub.repository;

import africa.estore.markethub.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WalletRepository extends JpaRepository<Wallet, String> {
    List<Wallet> findByUserId(Long userId);

}
