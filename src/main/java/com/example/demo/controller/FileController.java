package com.example.demo.controller;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.*;
import java.util.*;

@RestController
@RequestMapping("/api/files")
@CrossOrigin // 允许跨域（本地 Vue 调试用）
public class FileController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    /** 上传文件 */
    @PostMapping("/upload")
    public Map<String, Object> upload(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = new HashMap<>();

        try {
            File folder = new File(uploadDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Path path = Paths.get(uploadDir + "/" + file.getOriginalFilename());
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

            result.put("success", true);
            result.put("fileName", file.getOriginalFilename());
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    /** 获取文件列表 */
    @GetMapping("/list")
    public List<String> listFiles() {
        File folder = new File(uploadDir);
        if (!folder.exists()) {
            return Collections.emptyList();
        }

        String[] files = folder.list();
        if (files == null) return Collections.emptyList();

        return Arrays.asList(files);
    }

    /** 下载文件 */
    @GetMapping("/download/{fileName}")
    public ResponseEntity<byte[]> download(@PathVariable String fileName) throws IOException {
        File file = new File(uploadDir + "/" + fileName);

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        byte[] content = Files.readAllBytes(file.toPath());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(content);
    }

    /** 删除文件 */
    @DeleteMapping("/delete/{fileName}")
    public Map<String, Object> deleteFile(@PathVariable String fileName) {
        Map<String, Object> map = new HashMap<>();
        File file = new File(uploadDir + "/" + fileName);

        if (file.exists() && file.delete()) {
            map.put("success", true);
        } else {
            map.put("success", false);
        }

        return map;
    }
}
