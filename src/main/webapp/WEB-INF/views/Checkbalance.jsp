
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

      <h2>Enter Account Details</h2>
        <form action="/checkBalance" >
            <!-- Account Number -->
            <label for="accno">Account Number:</label>
            <input type="text" id="accno" name="accno" required />
            <br/><br/>

            <!-- Password -->
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required />
            <br/><br/>

            <!-- Name -->
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required />
            <br/><br/>

            <!-- Submit Button -->
            <input type="submit" value="Submit" />
        </form>

</body>
</html>
