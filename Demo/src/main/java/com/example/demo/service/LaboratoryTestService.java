package com.example.demo.service;

import com.example.demo.Model.LaboratoryTest;
import java.util.List;

public interface LaboratoryTestService {
    LaboratoryTest addTest(LaboratoryTest test);
    List<LaboratoryTest> getAllTests();
    LaboratoryTest getTestById(Long id);
    LaboratoryTest updateTest(Long id, LaboratoryTest test);
    void deleteTest(Long id);
}
