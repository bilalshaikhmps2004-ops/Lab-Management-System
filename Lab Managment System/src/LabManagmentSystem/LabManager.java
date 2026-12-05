package LabManagmentSystem;

import java.io.*;
import java.util.*;

public class LabManager {
    public ArrayList<Desk> list = new ArrayList<>();
    public int cpu = 16, monitor = 10, keyboard = 15, mouse = 35; // Annual Fund Stock

    public LabManager() {
        loadFile();
    }

    // 10 Left aur 10 Right desks banana
    public void resetAll() {
        list.clear();
        for (int i = 1; i <= 10; i++) list.add(new Desk("L" + i));
        for (int i = 1; i <= 10; i++) list.add(new Desk("R" + i));
        saveFile();
    }

    // Add Stock (Annual Fund)
    public void addStock(String part, int qty) throws Exception {
        if (qty <= 0) throw new Exception("Number 0 se bara likhein!");
        if (part.equals("CPU")) cpu += qty;
        if (part.equals("Monitor")) monitor += qty;
        if (part.equals("Keyboard")) keyboard += qty;
        if (part.equals("Mouse")) mouse += qty;
        saveFile();
    }

    // Update / Upgrade Part (Stock se 1 minus hoga)
    public void upgradePart(String id, String part) throws Exception {
        Desk d = search(id);
        if (d == null) throw new Exception("Desk nahi mila!");

        if (part.equals("CPU")){
            if (cpu <= 0) throw new Exception("CPU stock khatam!"); cpu--;
        }
        if (part.equals("Monitor")){
            if (monitor <= 0) throw new Exception("Monitor stock khatam!"); monitor--;
        }
        if (part.equals("Keyboard")){
            if (keyboard <= 0) throw new Exception("Keyboard stock khatam!"); keyboard--;
        }
        if (part.equals("Mouse")){
            if (mouse <= 0) throw new Exception("Mouse stock khatam!"); mouse--;
        }

        d.upgrade(part);
        saveFile();
    }

    // Search Desk
    public Desk search(String id) {
        for (Desk d : list) {
            if (d.getId().equalsIgnoreCase(id.trim())) return d;
        }
        return null;
    }

    // Delete / Reset 1 Desk
    public void deleteDeskRecord(String id) throws Exception {
        Desk d = search(id);
        if (d == null) throw new Exception("Desk nahi mila!");
        d.upgrade("CPU"); d.upgrade("Monitor"); d.upgrade("Keyboard"); d.upgrade("Mouse");
        saveFile();
    }

    // File Handling: Save & Load
    public void saveFile() {
        try (PrintWriter out = new PrintWriter("lab.txt")) {
            out.println(cpu + " " + monitor + " " + keyboard + " " + mouse);
            for (Desk d : list) {
                out.println(d.getId() + " " + d.getCpu() + " " + d.getMonitor() + " " + d.getKeyboard() + " " + d.getMouse());
            }
        } catch (Exception e) { }
    }

    public void loadFile() {
        try (Scanner sc = new Scanner(new File("lab.txt"))) {
            cpu = sc.nextInt(); monitor = sc.nextInt(); keyboard = sc.nextInt(); mouse = sc.nextInt();
            list.clear();
            while (sc.hasNext()) {
                Desk d = new Desk(sc.next());
                if (sc.next().equals("Damaged")) d.setDamaged("CPU");
                if (sc.next().equals("Damaged")) d.setDamaged("Monitor");
                if (sc.next().equals("Damaged")) d.setDamaged("Keyboard");
                if (sc.next().equals("Damaged")) d.setDamaged("Mouse");
                list.add(d);
            }
        } catch (Exception e) {
            resetAll(); // Agar file nahi hai to 20 desks bana dega
        }
    }
}
