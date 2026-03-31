package entity;

public class PC {
    private int pcId;
    private String pcNumber;
    private int zoneId;
    private String configuration;
    private double pricePerHour;
    private String status;

    public PC() {
    }

    public PC(int pcId, String pcNumber, int zoneId, String configuration, double pricePerHour, String status) {
        this.pcId = pcId;
        this.pcNumber = pcNumber;
        this.zoneId = zoneId;
        this.configuration = configuration;
        this.pricePerHour = pricePerHour;
        this.status = status;
    }

    public int getPcId() {
        return pcId;
    }

    public String getPcNumber() {
        return pcNumber;
    }

    public int getZoneId() {
        return zoneId;
    }

    public String getConfiguration() {
        return configuration;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public String getStatus() {
        return status;
    }

    public void setPcId(int pcId) {
        this.pcId = pcId;
    }

    public void setPcNumber(String pcNumber) {
        this.pcNumber = pcNumber;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public void setConfiguration(String configuration) {
        this.configuration = configuration;
    }

    public void setPricePerHour(double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}