package com.airfranceklm.repository;
import com.airfranceklm.model.CrewMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface CrewMemberRepository extends JpaRepository<CrewMember, UUID> {}
