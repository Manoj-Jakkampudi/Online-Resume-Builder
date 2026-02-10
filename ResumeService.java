package com.example.resumebuilder.service;

import com.example.resumebuilder.model.Resume;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class ResumeService {

    private static final String RESUME_DIR = "resumes/";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ResumeService() {
        try {
            Files.createDirectories(Paths.get(RESUME_DIR));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveResume(Resume resume) throws IOException {
        String fileName = RESUME_DIR + resume.getName().replaceAll("\\s+", "_") + ".json";
        objectMapper.writeValue(new File(fileName), resume);
    }

    public Resume loadResume(String name) throws IOException {
        String fileName = RESUME_DIR + name.replaceAll("\\s+", "_") + ".json";
        return objectMapper.readValue(new File(fileName), Resume.class);
    }

    public void generatePdf(Resume resume, String filePath) throws IOException {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);

        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
        contentStream.beginText();
        contentStream.newLineAtOffset(50, 750);
        contentStream.showText(resume.getName());
        contentStream.endText();

        contentStream.setFont(PDType1Font.HELVETICA, 12);
        contentStream.beginText();
        contentStream.newLineAtOffset(50, 720);
        contentStream.showText("Email: " + resume.getEmail());
        contentStream.newLineAtOffset(0, -20);
        contentStream.showText("Phone: " + resume.getPhone());
        contentStream.newLineAtOffset(0, -20);
        contentStream.showText("Summary: " + resume.getSummary());
        contentStream.endText();

        // Add skills, experience, education similarly...

        contentStream.close();
        document.save(filePath);
        document.close();
    }
}
