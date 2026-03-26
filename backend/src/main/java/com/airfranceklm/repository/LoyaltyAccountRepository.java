package com.airfranceklm.repository;
import com.airfranceklm.model.LoyaltyAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface LoyaltyAccountRepository extends JpaRepository<LoyaltyAccount, UUID> {}
