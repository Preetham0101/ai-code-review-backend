package com.preetham.aicodereview.controller;

import com.preetham.aicodereview.service.PdfService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pdf")
@RequiredArgsConstructor
public class PdfController {

    private final PdfService pdfService;

    @GetMapping("/review/{projectId}")
    public ResponseEntity<byte[]> downloadReviewPdf(
            @PathVariable Long projectId) {

        byte[] pdf = pdfService.generateReviewPdf(projectId);

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_PDF);

        headers.setContentDisposition(
                ContentDisposition
                        .attachment()
                        .filename("AI_Code_Review_Report.pdf")
                        .build());

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);

    }

}