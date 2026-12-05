package LabManagmentSystem;

public abstract class LabComponent {
    protected String id; // L1-L10 ya R1-R10

    public LabComponent(String id) {
        this.id = id;
    }

    public String getId(){
        return id;
    }

    public abstract String getStatus(); // Polymorphism ke liye
}
