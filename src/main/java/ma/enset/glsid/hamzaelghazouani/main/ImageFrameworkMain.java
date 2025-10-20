package ma.enset.glsid.hamzaelghazouani.main;

import ma.enset.glsid.hamzaelghazouani.framework.CompressionTemplate;
import ma.enset.glsid.hamzaelghazouani.framework.IFilter;

import java.util.Scanner;

public class ImageFrameworkMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Image Processing Framework ===");

        int[] data = { 10, 20, 30, 40, 50 }; // Sample Image Data

        try {
            // Dynamic Instantiation of Filter
            System.out.print("Enter Filter Class Name (e.g., ma.enset.glsid.hamzaelghazouani.framework.FilterImplA): ");
            String filterClassName = scanner.nextLine();
            Class<?> filterClass = Class.forName(filterClassName);
            IFilter filter = (IFilter) filterClass.getDeclaredConstructor().newInstance();

            // Dynamic Instantiation of Compression
            System.out.print(
                    "Enter Compression Class Name (e.g., ma.enset.glsid.hamzaelghazouani.framework.ZipCompression): ");
            String compressionClassName = scanner.nextLine();
            Class<?> compressionClass = Class.forName(compressionClassName);
            CompressionTemplate compression = (CompressionTemplate) compressionClass.getDeclaredConstructor()
                    .newInstance();

            // Processing
            System.out.println("\n--- Processing Starts ---");
            int[] filteredData = filter.filter(data);
            int[] compressedData = compression.compresser(filteredData);
            System.out.println("Processing Finished.");

            // Display Results
            System.out.print("Result Data: ");
            for (int val : compressedData) {
                System.out.print(val + " ");
            }
            System.out.println();

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
