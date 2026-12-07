package in.ashokit.controller;

import in.ashokit.req.Passenger;
import in.ashokit.res.Ticket;
import in.ashokit.service.MakeMyTripService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MakeMyTripController {

    // Contructor injection of MakeMyTripService class
    private MakeMyTripService service;
    public MakeMyTripController(MakeMyTripService service) {
        this.service=service;
    }


    //get request
    @GetMapping("/")
    public String index(){
        return "index";
    }
    //for search
    @GetMapping("/search")
    public String searchTicket(){
        return "search";
    }
    @GetMapping("/searchTicket")
    public String getTicketBooking(@RequestParam("ticketId") String ticketId, Model model){
        //get ticket logic
        Ticket ticketBody = service.getBookingTicket(ticketId);
        model.addAttribute("ticket",ticketBody);
        return "search";
    }

    // for search result
    //post request
    @PostMapping("/ticket")
    public String bookTicket(Passenger request, Model model){
        Ticket ticketId = service.processTicket(request);
        model.addAttribute("ticket",ticketId);
        return "success";
    }

}
