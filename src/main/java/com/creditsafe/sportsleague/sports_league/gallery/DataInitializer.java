package com.creditsafe.sportsleague.sports_league.gallery;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final GalleryService galleryService;

    public DataInitializer(GalleryService galleryService) {
        this.galleryService = galleryService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Save static image at startup
        galleryService.saveStaticImage();
    }
}
