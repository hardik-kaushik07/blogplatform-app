package com.hardik.blogplatformapi.Service;

import com.cloudinary.Cloudinary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {
    private Cloudinary cloudinary = new Cloudinary(Map.of(
            "cloud_name", "your",
            "api_key", "your",
            "api_secret", "your"
    ));

    public String uploadImage(MultipartFile imageFile) throws IOException {
        Map res = cloudinary.uploader().upload(imageFile.getBytes(), Map.of());
        return res.get("url").toString();
    }
}
