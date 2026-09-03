package uz.dentalclinic.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import uz.dentalclinic.dto.AppointmentDTO;
import uz.dentalclinic.service.AppointmentService;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@WebServlet(name = "Appointment", urlPatterns = "/appointment")
public class AppointmentServlet extends HttpServlet {

    private final AppointmentService appointmentService = new AppointmentService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("/");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String fullName = req.getParameter("fullName");
        String phoneNumber = req.getParameter("phone");
        String dentalService = req.getParameter("dentalService");
        String comment = req.getParameter("comment");


        appointmentService
                .createAppointment(new AppointmentDTO(
                        fullName, phoneNumber, dentalService, comment));


        req.getRequestDispatcher("/view/appointment_success.jsp").forward(req, resp);

    }
}
