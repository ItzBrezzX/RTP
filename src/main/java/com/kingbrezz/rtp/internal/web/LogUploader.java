package com.kingbrezz.rtp.internal.web;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import org.jetbrains.annotations.Nullable;

public class LogUploader {
   private static final String UPLOAD_URL = "https://logs.example.com/documents";
   public static final String KEY_URL = "https://logs.example.com/";

   @Nullable
   public static String post(List<String> requestBody) {
      try {
         URL url = new URL("https://logs.example.com/documents");
         HttpURLConnection connection = (HttpURLConnection)url.openConnection();
         connection.setRequestMethod("POST");
         connection.setRequestProperty("Content-Type", "text/plain");
         connection.setDoOutput(true);
         OutputStream outputStream = connection.getOutputStream();

         try {
            for(String str : requestBody) {
               byte[] input = (str + System.lineSeparator()).getBytes(StandardCharsets.UTF_8);
               outputStream.write(input, 0, input.length);
            }
         } catch (Throwable var10) {
            if (outputStream != null) {
               try {
                  outputStream.close();
               } catch (Throwable var8) {
                  var10.addSuppressed(var8);
               }
            }

            throw var10;
         }

         if (outputStream != null) {
            outputStream.close();
         }

         StringBuilder response = new StringBuilder();
         BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

         String line;
         try {
            while((line = reader.readLine()) != null) {
               response.append(line);
            }
         } catch (Throwable var9) {
            try {
               reader.close();
            } catch (Throwable var7) {
               var9.addSuppressed(var7);
            }

            throw var9;
         }

         reader.close();
         return response.toString();
      } catch (IOException var11) {
         return null;
      }
   }

   @Nullable
   public static String post(File file) {
      try {
         URL url = new URL("https://logs.example.com/documents");
         HttpURLConnection connection = (HttpURLConnection)url.openConnection();
         connection.setRequestMethod("POST");
         connection.setRequestProperty("Content-Type", "text/yaml");
         connection.setDoOutput(true);
         OutputStream outputStream = connection.getOutputStream();

         try {
            Scanner scan = new Scanner(file);

            while(scan.hasNextLine()) {
               String str = scan.nextLine();
               byte[] input = (str + System.lineSeparator()).getBytes(StandardCharsets.UTF_8);
               outputStream.write(input, 0, input.length);
            }

            scan.close();
         } catch (Throwable var10) {
            if (outputStream != null) {
               try {
                  outputStream.close();
               } catch (Throwable var8) {
                  var10.addSuppressed(var8);
               }
            }

            throw var10;
         }

         if (outputStream != null) {
            outputStream.close();
         }

         StringBuilder response = new StringBuilder();
         BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

         String line;
         try {
            while((line = reader.readLine()) != null) {
               response.append(line);
            }
         } catch (Throwable var9) {
            try {
               reader.close();
            } catch (Throwable var7) {
               var9.addSuppressed(var7);
            }

            throw var9;
         }

         reader.close();
         return response.toString();
      } catch (IOException e) {
         e.printStackTrace();
         return null;
      }
   }
}
