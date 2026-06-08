/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.petadoptionmanagementsystem;

/**
 *
 * @author arifm
 */
import java.io.*;
import java.util.ArrayList;
// Centralized logic for reading and writing text files 
public class FileHandling {
    
    public static ArrayList<String> read(String fileName) {
        ArrayList<String> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) data.add(line);
        } 
        catch (IOException e) {
            System.out.println("File not foutionmanagend: " + fileName);
        }
        return data;
    }
    public static void append(String fileName, String line) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(line);
            bw.newLine();
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void save(String fileName, ArrayList<String> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (String s : list) pw.println(s);
        } 
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
