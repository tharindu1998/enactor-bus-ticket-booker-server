package org.ticket_booker;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.ticket_booker.repository.SeatRepository;
import org.ticket_booker.service.AvailabilityService;
import org.ticket_booker.service.ReservationService;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        SeatRepository repository = new SeatRepository();
        sce.getServletContext().setAttribute("availabilityService", new AvailabilityService(repository));
        sce.getServletContext().setAttribute("reservationService", new ReservationService(repository));
    }
}
