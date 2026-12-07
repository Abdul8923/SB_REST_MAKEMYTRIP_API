package in.ashokit.res;

import lombok.Data;

@Data
public class Ticket {
    private Integer ticketId;
    private String from;
    private String to;
    private String tktcost;
    private String trainNum;
    private String status;
}
