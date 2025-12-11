package com.demo.eligibility.service;

import com.demo.eligibility.model.LoanRequest;
import com.demo.eligibility.model.EligibilityResult;
import org.springframework.stereotype.Service;

@Service
public class EligibilityService {

    public EligibilityResult evaluate(LoanRequest request) {
        int score = 0;

        double dti = request.getLiabilities() / Math.max(request.getSalary(), 1);

        if (request.getSalary() >= 8000) score += 40;
        else if (request.getSalary() >= 5000) score += 25;
        else score += 10;

        if (dti < 0.2) score += 30;
        else if (dti < 0.4) score += 20;
        else score += 5;

        if (request.getExistingLoans() == 0) score += 20;
        else if (request.getExistingLoans() <= 2) score += 10;

        if (request.getAge() >= 25 && request.getAge() <= 55) score += 10;

        boolean eligible = score >= 60;
        String reason = eligible ? "Eligible based on scoring rules." : "Not eligible: score below threshold.";

        return new EligibilityResult(eligible, score, reason);
    }
}
