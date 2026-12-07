package in.ashokit.service;

import in.ashokit.req.Passenger;
import in.ashokit.res.Ticket;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class MakeMyTripService {
    // URL available in properties file
    @Value("${irctc.endPont.bookTicket}")
    private  String IRCTC_BOOK_TICKET_URL;
    @Value("${irctc.endPont.getTicket}")
    private  String IRCTC_GET_TICKET_URL;
    // sending get reques to search ticket details

    public Ticket getBookingTicket(String ticketId){
        WebClient webClient = WebClient.create();
        Ticket ticket = webClient.get()
                .uri(IRCTC_GET_TICKET_URL,ticketId)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Ticket.class)
                .block();

        if (ticket!= null){
            return ticket;
        }
        return null;
    }


    //Adding passenger details in url
     public Ticket processTicket(Passenger passenger){
         WebClient webClient = WebClient.create();
         Ticket ticket = webClient.post()
                 .uri(IRCTC_BOOK_TICKET_URL)
                 .contentType(MediaType.APPLICATION_JSON)
                 .accept(MediaType.APPLICATION_JSON)
                 .bodyValue(passenger)
                 .retrieve()
                 .bodyToMono(Ticket.class)
                 .block();

         if (ticket!= null){
             return ticket;
         }
         return null;
     }

}
