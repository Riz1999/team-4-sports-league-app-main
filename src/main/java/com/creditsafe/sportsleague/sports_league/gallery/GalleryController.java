    package com.creditsafe.sportsleague.sports_league.gallery;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.web.multipart.MultipartFile;

    import java.io.IOException;
    import java.util.List;

    @Controller
    @RequestMapping("/gallery")
    public class GalleryController {

        @Autowired
        private GalleryService galleryService;

        // Handle image upload
        @PostMapping("/upload")
        public String uploadImage(@RequestParam("file") MultipartFile file) {
            try {
                galleryService.saveImage(file);
                return "redirect:/gallery";  // Redirect to the gallery page
            } catch (IOException e) {
                e.printStackTrace();
                return "error";  // Or any other error page
            }
        }

        // View gallery
        @GetMapping
        public String viewGallery(Model model) {
            List<Gallery> gallery = galleryService.getAllImages();
            model.addAttribute("gallery", gallery);  // Add the images to the model
            return "gallery/gallery";  // Return the gallery page view
        }
    }
