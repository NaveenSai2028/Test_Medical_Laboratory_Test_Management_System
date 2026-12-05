package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "laboratory_tests")
public class LaboratoryTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_id")
    private Long testId;

    @Column(name = "test_name", nullable = false, length = 100)
    private String testName;

    @Column(name = "test_code", nullable = false, unique = true, length = 50)
    private String testCode;

    @Column(name = "test_category", nullable = false, length = 50)
    private String testCategory;

    @Column(name = "sample_type", nullable = false, length = 50)
    private String sampleType;

    @Column(name = "test_price", nullable = false)
    private Double testPrice;

    @Column(name = "report_delivery_hours", nullable = false)
    private Integer reportDeliveryHours;

    @Column(name = "preparation_instructions", length = 255)
    private String preparationInstructions;

    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable;

    public LaboratoryTest() {
    }

    public LaboratoryTest(Long testId, String testName, String testCode, String testCategory,
                          String sampleType, Double testPrice, Integer reportDeliveryHours,
                          String preparationInstructions, Boolean isAvailable) {
        this.testId = testId;
        this.testName = testName;
        this.testCode = testCode;
        this.testCategory = testCategory;
        this.sampleType = sampleType;
        this.testPrice = testPrice;
        this.reportDeliveryHours = reportDeliveryHours;
        this.preparationInstructions = preparationInstructions;
        this.isAvailable = isAvailable;
    }

    public Long getTestId() {
        return testId;
    }

    public void setTestId(Long testId) {
        this.testId = testId;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getTestCode() {
        return testCode;
    }

    public void setTestCode(String testCode) {
        this.testCode = testCode;
    }

    public String getTestCategory() {
        return testCategory;
    }

    public void setTestCategory(String testCategory) {
        this.testCategory = testCategory;
    }

    public String getSampleType() {
        return sampleType;
    }

    public void setSampleType(String sampleType) {
        this.sampleType = sampleType;
    }

    public Double getTestPrice() {
        return testPrice;
    }

    public void setTestPrice(Double testPrice) {
        this.testPrice = testPrice;
    }

    public Integer getReportDeliveryHours() {
        return reportDeliveryHours;
    }

    public void setReportDeliveryHours(Integer reportDeliveryHours) {
        this.reportDeliveryHours = reportDeliveryHours;
    }

    public String getPreparationInstructions() {
        return preparationInstructions;
    }

    public void setPreparationInstructions(String preparationInstructions) {
        this.preparationInstructions = preparationInstructions;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}
