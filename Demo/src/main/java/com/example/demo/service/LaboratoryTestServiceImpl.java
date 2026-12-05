package com.example.demo.service;

import com.example.demo.DAO.LaboratoryTestDAO;
import com.example.demo.Model.LaboratoryTest;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LaboratoryTestServiceImpl implements LaboratoryTestService {

    private final LaboratoryTestDAO dao;

    public LaboratoryTestServiceImpl(LaboratoryTestDAO dao) {
        this.dao = dao;
    }

    private void validateTest(LaboratoryTest test) {
        if (test.getTestName() == null || test.getTestName().trim().isEmpty()) {
            throw new IllegalArgumentException("Test Name cannot be empty.");
        }
        if (test.getTestCode() == null || test.getTestCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Test Code cannot be empty.");
        }
        if (test.getTestCategory() == null || test.getTestCategory().trim().isEmpty()) {
            throw new IllegalArgumentException("Test Category cannot be empty.");
        }
        if (test.getSampleType() == null || test.getSampleType().trim().isEmpty()) {
            throw new IllegalArgumentException("Sample Type cannot be empty.");
        }
        if (test.getTestPrice() == null || test.getTestPrice() <= 0) {
            throw new IllegalArgumentException("Test Price must be greater than 0.");
        }
        if (test.getReportDeliveryHours() == null || test.getReportDeliveryHours() <= 0) {
            throw new IllegalArgumentException("Report Delivery Hours must be greater than 0.");
        }
    }

    @Override
    public LaboratoryTest addTest(LaboratoryTest test) {
        validateTest(test);
        test.setTestId(null); // Ensure auto-increment on POST

        String normalizedCode = test.getTestCode().trim().toUpperCase();
        if (dao.findByTestCode(normalizedCode).isPresent()) {
            throw new IllegalArgumentException("Duplicate Test Code: " + normalizedCode + " already exists.");
        }

        test.setTestName(test.getTestName().trim());
        test.setTestCode(normalizedCode);
        test.setTestCategory(test.getTestCategory().trim());
        test.setSampleType(test.getSampleType().trim());
        if (test.getPreparationInstructions() != null) {
            test.setPreparationInstructions(test.getPreparationInstructions().trim());
        }
        if (test.getIsAvailable() == null) {
            test.setIsAvailable(true);
        }
        return dao.save(test);
    }

    @Override
    public List<LaboratoryTest> getAllTests() {
        return dao.findAll();
    }

    @Override
    public LaboratoryTest getTestById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid Test ID: " + id);
        }
        return dao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Laboratory Test not found with ID: " + id));
    }

    @Override
    public LaboratoryTest updateTest(Long id, LaboratoryTest updated) {
        validateTest(updated);
        LaboratoryTest existing = getTestById(id);

        String normalizedCode = updated.getTestCode().trim().toUpperCase();
        Optional<LaboratoryTest> codeOwner = dao.findByTestCode(normalizedCode);
        if (codeOwner.isPresent() && !codeOwner.get().getTestId().equals(id)) {
            throw new IllegalArgumentException("Duplicate Test Code: " + normalizedCode + " is already assigned to another test.");
        }

        existing.setTestName(updated.getTestName().trim());
        existing.setTestCode(normalizedCode);
        existing.setTestCategory(updated.getTestCategory().trim());
        existing.setSampleType(updated.getSampleType().trim());
        existing.setTestPrice(updated.getTestPrice());
        existing.setReportDeliveryHours(updated.getReportDeliveryHours());
        existing.setPreparationInstructions(updated.getPreparationInstructions() != null
                ? updated.getPreparationInstructions().trim() : null);
        existing.setIsAvailable(updated.getIsAvailable() != null ? updated.getIsAvailable() : existing.getIsAvailable());

        return dao.save(existing);
    }

    @Override
    public void deleteTest(Long id) {
        getTestById(id);
        dao.deleteById(id);
    }
}
