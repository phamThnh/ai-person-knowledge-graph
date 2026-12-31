package com.mt.perknowgraph.util;

import com.mt.perknowgraph.exception.FileStorageException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.jsoup.Jsoup;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class FileStorageUtil {
    //sinh tên UUID và lưu file
    public static String saveFile(MultipartFile file, Path uploadDir) {
        //1. kiểm tra file đầu vào
        if(file == null || file.isEmpty()) throw new FileStorageException("File không tồn tại");
        //2. làm sạch đường dẫn file bằng cách chuyển dấu "\" thành "/"
        try {
            String fileName = StringUtils.cleanPath(file.getOriginalFilename() != null ? file.getOriginalFilename() : "file");
            if (fileName.contains("..")) throw new FileStorageException("định dạng file không chính xác");
            //3. tách phần mở rộng
            int dotIndex = fileName.lastIndexOf(".");
            String extension = "";
            if (dotIndex > 0) extension = fileName.substring(dotIndex).toLowerCase();
            //4. tạo lai tên file mới kết hợp UUID
            String newName = UUID.randomUUID().toString() + extension;
            //5. kiểm tra đường dẫn lưu có tồn tại
            Path uploadPath = uploadDir.toAbsolutePath().normalize();
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            //6. lưu file
            Path targetPath = uploadPath.resolve(newName);
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream,targetPath, StandardCopyOption.REPLACE_EXISTING);
            }
            //7. trả về tên file đã lưu
            return newName;
        } catch (IOException e) {
            throw new FileStorageException("Không thể lưu file "+file.getOriginalFilename());
        }
    }
    //hàm đọc file
    public static String extractText(Path filePath, String fileType) {
        //1. Kiểm tra đầu vào
        if((filePath == null || !Files.exists(filePath))) throw new FileStorageException("Không tìm thấy file để đọc nội dung "+filePath);
        if(fileType == null || fileType.isBlank()) throw new FileStorageException("không xác định được định dạng file");
        //2. chuẩn hóa fileType
        String type = fileType.trim().toLowerCase();
        //3. Xét loai của fileType và thực hiện tạo đối tượng tương ứng
        try {
            if (type.endsWith("pdf")) return extractTXT(filePath);
            else if(type.endsWith("docx") || type.contains("wordprocessingml")) return extractDOCX(filePath);
            else if(type.endsWith("txt") || type.equals("text/plain")) return extractTXT(filePath);
            else if(type.endsWith("html") || type.endsWith("htm") || type.equals("text/html")) return extractHTML(filePath);
            else throw new FileStorageException("Định dạng file chưa được hỗ trợ trích xuất văn bản: " + fileType);
        }
        catch (IOException e) {
            throw new FileStorageException("Lỗi khi đọc nội dung từ file: " + filePath.getFileName());
        }
        // ----pdf---docx----txt----html
    }
    private static String extractPDF(Path path) throws IOException{
        try(PDDocument document = Loader.loadPDF(path.toFile())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document).trim();
        }
    }
    private static String extractDOCX(Path path) throws IOException{
        try (InputStream inputStream = Files.newInputStream(path)) {
            XWPFDocument document = new XWPFDocument(inputStream);
            XWPFWordExtractor extractor = new XWPFWordExtractor(document);
            return extractor.getText().trim();
        }
    }
    private static String extractTXT(Path path) throws IOException{
        return Files.readString(path, StandardCharsets.UTF_8).trim();
    }
    private static String extractHTML(Path path) throws IOException{
        String rawHtml = Files.readString(path,StandardCharsets.UTF_8);
        return Jsoup.parse(rawHtml).text().trim();
    }
}
