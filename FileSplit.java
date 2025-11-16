import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplitter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROGRAM PEMOTONG FILE MENGGUNAKAN QUEUE ===");

        // 1. Input file yang akan dibaca
        System.out.print("Masukkan nama file sumber (misal: input.txt): ");
        String filename = scanner.nextLine();

        // 2. Input jumlah baris per potongan
        System.out.print("Masukkan jumlah baris tiap potongan: ");
        int linesPerPart = scanner.nextInt();
        scanner.nextLine(); // konsumsi newline

        Queue<String> queue = new LinkedList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int partNumber = 1;

            while ((line = reader.readLine()) != null) {
                queue.add(line); // masukkan ke queue

                // Jika isi queue sudah mencapai batas, tulis ke file baru
                if (queue.size() == linesPerPart) {
                    writePart(queue, partNumber);
                    partNumber++;
                }
            }

            // Jika masih ada sisa di queue → tulis juga
            if (!queue.isEmpty()) {
                writePart(queue, partNumber);
            }

            System.out.println("Pemotongan file berhasil dilakukan!");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }

    // Method untuk menulis potongan file berdasarkan isi Queue
    private static void writePart(Queue<String> queue, int partNumber) {
        String outputFile = "output_part_" + partNumber + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            while (!queue.isEmpty()) {
                writer.write(queue.poll()); // ambil & hapus dari queue
                writer.newLine();
            }
            System.out.println("Berhasil membuat: " + outputFile);
        } catch (IOException e) {
            System.out.println("Gagal menulis file " + outputFile);
        }
    }
}
