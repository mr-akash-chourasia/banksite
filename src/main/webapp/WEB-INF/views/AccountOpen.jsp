<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>SDFC BANK - Home</title>

    <!-- BASIC STYLING -->
    <style>
        body {
            margin: 0;
            font-family: Georgia, serif;
            background-color: #ffffff;
        }

        /* Logo + Title Section */
        .header {
            text-align: center;
            padding-top: 30px;
            padding-bottom: 10px;
        }

        .header img {
            width: 140px;
        }

        .bank-title {
            font-size: 45px;
            font-weight: bold;
            margin-top: -10px;
        }

        .tagline {
            font-size: 22px;
            letter-spacing: 1px;
            margin-top: -5px;
        }

        /* Navigation Bar */
        .navbar {
            width: 100%;
            background: linear-gradient(to right, #cfead1, #b2e3a6, #d2e7e2);
            padding: 15px 0;
            text-align: center;
        }

        .navbar a {
            margin: 0 25px;
            text-decoration: none;
            font-size: 22px;
            font-weight: bold;
            color: #000;
        }

        .navbar a:hover {
            color: darkgreen;
            text-decoration: underline;
        }
    </style>
</head>

<body>

    <!-- HEADER SECTION -->
    <div class="header">
        <div class="bank-title">SDFC BANK</div>
        <div class="tagline">EXTRAORDINARY SERVICES</div>
    </div>

    <!-- NAVIGATION MENU -->
    <div class="navbar">
        <a href="/home">Home</a>
        <a href="/showingAccountOpenPAge">New Account</a>
        <a href="/balance">Balance</a>
        <a href="/deposit">Deposit</a>
        <a href="/withdraw">Withdraw</a>
        <a href="transfer.jsp">Transfer</a>
        <a href="/closeAccount">Close A/C</a>
        <a href="about.jsp">AboutUs</a>
    </div>




     <center> <h1 style="color: brown;">give me your Details </h1>

    <form action="/submit" >

        NAME: <input type="text" name="name"><p></p>
        <p></p>
        <p></p>
        Password:<input type="Password" name="password"><p></p>
        <p></p>
        <p></p>
       Confirm_Password : <input type="Password" name="confirmPassword"><p></p>
        <p></p>
        <p></p>
        Opening_Ammount : <input type="text" name="openingAmmount"><p></p>
        <p></p>
        <p></p>
        Address : <input type="text" name="address"><p></p>
        <p></p>
        <p></p>
         Mobile_No: <input type="text" name="mobile_no"><p></p>
                <p></p>
                <p></p>

        <input type="submit" value="Add">
    </center>
    </form>











</body>
</html>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>




</body>
</html>