package com.example.LobStorageSystem.runner;

import com.example.LobStorageSystem.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LobStorageRunner implements CommandLineRunner {
   @Autowired
   private FileStorageService fileStorageService;

        @Override
        public void run(String... args) {

            System.out.println("=== LOB Storage System Started ===");

          String inputText = "D://Naresh IT//Core java ravishankar//Program//test.txt";
            String inputImage = "C://Users//asus//OneDrive//Pictures//big 1.jpg";

         //   String outputText = "C:/output/output.txt";
          //  String outputImage = "C:/output/output.jpg";

            fileStorageService
                    .storeFileAndImage(inputText, inputImage);





            System.out.println("=== LOB Storage System Completed ===");
        }
    }


