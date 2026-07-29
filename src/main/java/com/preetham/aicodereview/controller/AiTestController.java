package com.preetham.aicodereview.controller;

import com.preetham.aicodereview.dto.AIReviewResult;
import com.preetham.aicodereview.service.AiReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AiTestController {

    private final AiReviewService aiReviewService;

    @GetMapping("/api/test-ai")
    public AIReviewResult testAI() {

        String sampleCode = """
                public class Test {

                    public static void main(String[] args) {

                        int a = 10;
                        int b = 20;

                        System.out.println(a + b);

                    }

                }
                """;

        return aiReviewService.reviewCode(sampleCode);
    }
}