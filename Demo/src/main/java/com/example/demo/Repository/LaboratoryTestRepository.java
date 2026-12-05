package com.example.demo.Repository;

import com.example.demo.Model.LaboratoryTest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LaboratoryTestRepository extends JpaRepository<LaboratoryTest, Long> {
    Optional<LaboratoryTest> findByTestCodeIgnoreCase(String testCode);
}
