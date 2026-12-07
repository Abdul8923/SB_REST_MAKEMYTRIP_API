
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Passenger Registration</title>
</head>
<body>

<h2>Passenger Registration Form</h2>

<form action="ticket" method="post">

    <table border="1" cellpadding="10">

        <tr>
            <td>First Name</td>
            <td><input type="text" name="fname"></td>
        </tr>

        <tr>
            <td>Last Name</td>
            <td><input type="text" name="lname"></td>
        </tr>

        <tr>
            <td>From</td>
            <td><input type="text" name="from"></td>
        </tr>

        <tr>
            <td>To</td>
            <td><input type="text" name="to"></td>
        </tr>

        <tr>
            <td>Train Number</td>
            <td><input type="text" name="trainNum"></td>
        </tr>

        <tr>
            <td>Date of Journey</td>
            <td><input type="date" name="doj"></td>
        </tr>

        <tr>
            <td colspan="2" align="center">
                <input type="submit" value="Book Ticket">
                <input type="reset" value="Reset">
            </td>
        </tr>

    </table>

</form>
<a href="/search">Search Ticket</a>
</body>
</html>
