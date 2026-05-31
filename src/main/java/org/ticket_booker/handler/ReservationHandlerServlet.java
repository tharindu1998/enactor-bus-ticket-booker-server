package org.ticket_booker.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.ticket_booker.models.requests.ReservationRequest;
import org.ticket_booker.models.responses.ReservationResponse;
import org.ticket_booker.service.ReservationService;
import org.ticket_booker.utils.RequestValidator;

import java.io.IOException;

@WebServlet("/reserve")
public class ReservationHandlerServlet extends HttpServlet {

    private ReservationService service;
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void init() {
        this.service = (ReservationService) getServletContext().getAttribute("reservationService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        ReservationRequest request = mapper.readValue(req.getInputStream(), ReservationRequest.class);

        RequestValidator.validate(request);

        ReservationResponse response = service.reserve(request);

        byte[] json = mapper.writeValueAsBytes(response);

        resp.setContentType("application/json");
        resp.setStatus(HttpServletResponse.SC_OK);

        resp.getOutputStream().write(json);
    }
}
