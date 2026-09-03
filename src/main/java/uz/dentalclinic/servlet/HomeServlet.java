package uz.dentalclinic.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import uz.dentalclinic.entity.ClinicService;
import uz.dentalclinic.entity.Doctor;
import uz.dentalclinic.service.AppointmentService;
import uz.dentalclinic.service.ClinicServiceManager;
import uz.dentalclinic.service.DoctorService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "Home", urlPatterns = "")
public class HomeServlet extends HttpServlet {


    private final ClinicServiceManager  clinicServiceManager =  new ClinicServiceManager();
    private final DoctorService doctorService = DoctorService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ClinicService> allServices = clinicServiceManager.getAll();
        List<Doctor> allDoctors = doctorService.getAllDoctors();
        req.setAttribute("doctorsList", allDoctors);
        req.setAttribute("servicesList", allServices);
        req.getRequestDispatcher("/view/home.jsp").forward(req, resp);
        req.setAttribute("cacheBuster", System.currentTimeMillis());

    }

}
