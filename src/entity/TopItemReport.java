package entity;

public class TopItemReport {
    private int serviceId;
    private String name;
    private int qtySold;

    public TopItemReport(int serviceId, String name, int qtySold) {
        this.serviceId = serviceId;
        this.name = name;
        this.qtySold = qtySold;
    }

    public int getServiceId() { return serviceId; }
    public String getName() { return name; }
    public int getQtySold() { return qtySold; }
}
