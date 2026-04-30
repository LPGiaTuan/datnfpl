package com.vn.Gearvn.service;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.ServletContext;

@Service
public class UploadService {
	@Autowired
    private ServletContext app;

    public File save(MultipartFile file, String folder) {
        String uploadDir = System.getProperty("user.dir") + "/upload/" + folder;
        File dir = new File(uploadDir);
        // File dir = new File(app.getRealPath("/img/" + folder)); Lưu tạm thời
        if(!dir.exists()) {
            dir.mkdirs();
        }

        String s = System.currentTimeMillis() + file.getOriginalFilename();
        String name = Integer.toHexString(s.hashCode()) + s.substring(s.lastIndexOf("."));
        try {
            File saveFile = new File(dir, name);
            file.transferTo(saveFile);
            System.out.println(saveFile.getAbsolutePath());

            return saveFile;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
