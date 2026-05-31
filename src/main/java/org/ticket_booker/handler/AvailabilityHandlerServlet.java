package org.ticket_booker.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ticket_booker.models.requests.AvailabilityRequest;
import org.ticket_booker.models.responses.AvailabilityResponse;
import org.ticket_booker.service.AvailabilityService;
import org.ticket_booker.utils.RequestValidator;

import java.io.IOException;

@WebServlet("/availability")
public class AvailabilityHandlerServlet extends HttpServlet {

    private AvailabilityService service;
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void init() {
        this.service = (AvailabilityService) getServletContext().getAttribute("availabilityService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        AvailabilityRequest request = mapper.readValue(req.getInputStream(), AvailabilityRequest.class);

        RequestValidator.validate(request);

        AvailabilityResponse response = service.checkSeatAvailability(request);
        byte[] json = mapper.writeValueAsBytes(response);

        resp.setContentType("application/json");
        resp.setStatus(HttpServletResponse.SC_OK);
        resp.getOutputStream().write(json);
    }
}
