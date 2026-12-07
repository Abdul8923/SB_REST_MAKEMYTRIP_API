
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Ticket Confirmation</title>
</head>
<body>

<h2>Search ticket with your ID</h2>
<form action="/searchTicket" method="get">
    TickedId:<input type="text" name="ticketId">
    <input type="submit" value="search">
</form>
<table border="1" cellpadding="10">

    <tr>
        <td>Ticket ID</td>
        <td>${ticket.ticketId}</td>
    </tr>

    <tr>
        <td>From</td>
        <td>${ticket.from}</td>
    </tr>

    <tr>
        <td>To</td>
        <td>${ticket.to}</td>
    </tr>

    <tr>
        <td>Ticket Cost</td>
        <td>${ticket.tktcost}</td>
    </tr>

    <tr>
        <td>Train Number</td>
        <td>${ticket.trainNum}</td>
    </tr>

    <tr>
        <td>Ticket Status</td>
        <td>${ticket.status}</td>
    </tr>

</table>

<a href="/">Go Back to Home page</a>

</body>
</html>