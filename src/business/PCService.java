package business;

import dao.PCDAO;
import entity.PC;

import java.util.List;

public class PCService {

    PCDAO pcDAO = new PCDAO();

    // ================= ADMIN =================

    public List<PC> getAll() {
        return this.pcDAO.getAll();
    }

    public boolean exists(int id) {
        return this.pcDAO.exists(id);
    }

    public void add(PC pc) {
        this.pcDAO.add(pc);
    }

    public void update(PC pc) {
        this.pcDAO.update(pc);
    }

    public void delete(int id) {
        this.pcDAO.delete(id);
    }

    // ================= CUSTOMER =================

    public List<PC> getAvailablePC() {
        return this.pcDAO.getAvailablePC();
    }

    public List<PC> getByZone(int zoneId) {
        return this.pcDAO.getByZone(zoneId);
    }

    public void changeStatus(int pcId, String status) {
        this.pcDAO.updateStatus(pcId, status);
    }

    public PC getById(int id) {
        return this.pcDAO.getById(id);
    }
}