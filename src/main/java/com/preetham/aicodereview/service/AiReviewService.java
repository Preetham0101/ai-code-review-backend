package com.preetham.aicodereview.service;

import com.preetham.aicodereview.dto.AIReviewResult;

public interface AiReviewService {

    AIReviewResult reviewCode(String sourceCode);

}