package LabManagmentSystem;

public class Desk extends LabComponent implements Manage {
    private String cpu = "OK", monitor = "OK", keyboard = "OK", mouse = "OK";
 //l1 ko id ma pakerna ka liya
    public Desk(String id) {
        super(id);
    }


    public String getCpu(){
        return cpu;
    }
    public String getMonitor(){
        return monitor;
    }
    public String getKeyboard(){
        return keyboard;
    }
    public String getMouse(){
        return mouse;
    }

    public void setDamaged(String part){
        if (part.equals("CPU"))
            cpu = "Damaged";
        if (part.equals("Monitor"))
            monitor = "Damaged";
        if (part.equals("Keyboard"))
            keyboard = "Damaged";
        if (part.equals("Mouse"))
            mouse = "Damaged";
    }

    @Override
    public void upgrade(String part) {
        if (part.equals("CPU"))
            cpu = "OK";
        if (part.equals("Monitor"))
            monitor = "OK";
        if (part.equals("Keyboard"))
            keyboard = "OK";
        if (part.equals("Mouse"))
            mouse = "OK";
    }

    @Override
    public String getStatus() {
        return id + " CPU: " + cpu + ", Monitor: "+ monitor + ", Keyboard: " + keyboard + ", Mouse: " + mouse;
    }
}
