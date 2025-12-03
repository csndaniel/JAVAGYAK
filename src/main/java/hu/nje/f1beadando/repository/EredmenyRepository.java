package hu.nje.f1beadando.repository;

import hu.nje.f1beadando.model.Eredmeny;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EredmenyRepository extends JpaRepository<Eredmeny, Long> {
    List<Eredmeny> findByPilota_Id(Long pilotaId);
}
