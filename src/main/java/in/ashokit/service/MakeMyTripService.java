package in.ashokit.service;

import in.ashokit.req.Passenger;
import in.ashokit.res.Ticket;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MakeMyTripService {
    private static final String IRCTC_API_1="http://localhost:9090/ticket";
    private static final String IRCTC_API_2="http://localhost:9090/ticket/{ticketId}";
    // sending get reques to search ticket details

    public Ticket getBookingTicket(String ticketId){
        RestTemplate rt = new RestTemplate();
        ResponseEntity<Ticket> responseEntity
                = rt.getForEntity(IRCTC_API_2, Ticket.class, ticketId);
       int statusCode =  responseEntity.getStatusCodeValue();
       if (statusCode == 200){
           Ticket ticket = responseEntity.getBody();
           return ticket;
       }

        return null;
    }


    //Adding passenger details in url
     public Ticket processTicket(Passenger passenger){
         // sending request to IRCTC_API in passenger
         // getting reponse in ticket class
         RestTemplate rs = new RestTemplate();
         ResponseEntity<Ticket> ticketResponseEntity
                 = rs.postForEntity(IRCTC_API_1, passenger, Ticket.class);
         // getting status code
         int statusCode = ticketResponseEntity.getStatusCodeValue();
         if(statusCode == 200){
             Ticket ticket = ticketResponseEntity.getBody();
             return ticket;
         }
         return null;
     }

}
