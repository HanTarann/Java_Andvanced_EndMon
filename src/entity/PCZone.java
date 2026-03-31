package entity;

public class PCZone {
    private int zoneId;
    private String zoneName;
    private String description;

    public PCZone() {
    }

    public PCZone(int zoneId, String zoneName, String description) {
        this.zoneId = zoneId;
        this.zoneName = zoneName;
        this.description = description;
    }

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}