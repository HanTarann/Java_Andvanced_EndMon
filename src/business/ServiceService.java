package business;

import dao.ServiceDAO;
import entity.Service;

import java.util.List;

public class ServiceService {

    private final ServiceDAO serviceDAO = new ServiceDAO();

    // ================= ADMIN =================

    public void addService(Service s) {
        serviceDAO.insert(s);
    }

    public List<Service> getAll() {
        return serviceDAO.getAll();
    }

    public boolean update(Service s) {
        return serviceDAO.update(s);
    }

    public boolean delete(int id) {
        return serviceDAO.delete(id);
    }

    public boolean exists(int id) {
        List<Service> list = serviceDAO.getAll();

        for (Service s : list) {
            if (s.getServiceId() == id) {
                return true;
            }
        }

        return false;
    }

    // ================= CUSTOMER =================

    public List<Service> getAllCustomer() {
        return serviceDAO.getAllCustomer();
    }

    public Service getById(int id) {
        return serviceDAO.getById(id);
    }
}