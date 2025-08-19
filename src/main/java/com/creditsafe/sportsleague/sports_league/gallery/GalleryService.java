package com.creditsafe.sportsleague.sports_league.gallery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;

@Service
public class GalleryService {

    @Autowired
    private GalleryRepository galleryRepository;

    // Method to save the image to the database
    public void saveImage(MultipartFile file) throws IOException {
        byte[] imageData = file.getBytes();
        LocalDateTime uploadedAt = LocalDateTime.now();  // Get the current timestamp for uploaded_at

        // Create a new Gallery object with image data, filename, and uploaded timestamp
        Gallery gallery = new Gallery();
        gallery.setFilename(file.getOriginalFilename());
        gallery.setImageData(imageData);  // Store image data as byte array
        gallery.setUploadedAt(uploadedAt);  // Set the uploaded timestamp

        // Save the gallery object to the database
        galleryRepository.save(gallery);
    }

    // Method to get all images from the database
    public List<Gallery> getAllImages() {
        List<Gallery> galleryList = galleryRepository.findAll();

        // Convert imageData to Base64 string (only if needed for frontend API)
        for (Gallery gallery : galleryList) {
            byte[] imageSource = gallery.getImageData();

            if (imageSource != null) {
                String base64Image = Base64.getEncoder().encodeToString(imageSource);
                gallery.setBase64Image(base64Image);  // Add the Base64 string to the gallery object
            }
        }
        return galleryList;
    }


    // Save static image as Base64 in the database
    public void saveStaticImage() throws IOException {
        // Default image #1 (dart)
        byte[] dartImageData = Files.readAllBytes(Paths.get("src/main/resources/static/images/Dart3.jpg"));
        String dartBase64Image = Base64.getEncoder().encodeToString(dartImageData);

        Gallery dartGallery = new Gallery();
        dartGallery.setFilename("Dart3.jpg");
        dartGallery.setBase64Image(dartBase64Image);
        dartGallery.setUploadedAt(LocalDateTime.now());
        galleryRepository.save(dartGallery);

        // Default image #2 (pool)
        byte[] poolImageData = Files.readAllBytes(Paths.get("src/main/resources/static/images/Pool.png"));
        String poolBase64Image = Base64.getEncoder().encodeToString(poolImageData);

        Gallery poolGallery = new Gallery();
        poolGallery.setFilename("Pool.png");
        poolGallery.setBase64Image(poolBase64Image);
        poolGallery.setUploadedAt(LocalDateTime.now());
        galleryRepository.save(poolGallery);

        // Default image #3 (table tennis)
        byte[] tableTennisImageData = Files.readAllBytes(Paths.get("src/main/resources/static/images/TableTennis2.webp"));
        String tableTennisBase64Image = Base64.getEncoder().encodeToString(tableTennisImageData);

        Gallery tableTennisGallery = new Gallery();
        tableTennisGallery.setFilename("TableTennis2.webp");
        tableTennisGallery.setBase64Image(tableTennisBase64Image);
        tableTennisGallery.setUploadedAt(LocalDateTime.now());
        galleryRepository.save(tableTennisGallery);
    }


}
