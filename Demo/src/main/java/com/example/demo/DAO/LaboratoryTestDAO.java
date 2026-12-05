package com.example.demo.DAO;

import com.example.demo.Model.LaboratoryTest;
import com.example.demo.Repository.LaboratoryTestRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class LaboratoryTestDAO {

    private final LaboratoryTestRepository repository;

    public LaboratoryTestDAO(LaboratoryTestRepository repository) {
        this.repository = repository;
    }

    public LaboratoryTest save(LaboratoryTest test) {
        return repository.save(test);
    }

    public List<LaboratoryTest> findAll() {
        return repository.findAll();
    }

    public Optional<LaboratoryTest> findById(Long id) {
        return repository.findById(id);
    }

    public Optional<LaboratoryTest> findByTestCode(String testCode) {
        return repository.findByTestCodeIgnoreCase(testCode);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
