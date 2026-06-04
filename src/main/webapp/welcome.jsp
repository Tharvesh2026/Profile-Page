
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

body{
    min-height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#667eea,#764ba2);
}

.container{
    width:450px;
}

.card{
    background:#fff;
    padding:40px;
    border-radius:15px;
    text-align:center;
    box-shadow:0 15px 35px rgba(0,0,0,0.2);
}

.success-icon{
    width:80px;
    height:80px;
    margin:0 auto 20px;
    background:#4CAF50;
    color:white;
    border-radius:50%;
    display:flex;
    align-items:center;
    justify-content:center;
    font-size:40px;
    font-weight:bold;
}

h1{
    color:#333;
    margin-bottom:15px;
}

p{
    color:#666;
    line-height:1.6;
    margin-bottom:30px;
}

.button-group{
    display:flex;
    gap:10px;
}

.btn{
    flex:1;
    padding:12px;
    border:none;
    border-radius:8px;
    text-decoration:none;
    font-size:15px;
    font-weight:600;
    transition:0.3s;
    text-align:center;
}

.btn-primary{
    background:#667eea;
    color:white;
}

.btn-primary:hover{
    background:#5563d6;
}

.btn-secondary{
    background:#e9ecef;
    color:#333;
}

.btn-secondary:hover{
    background:#dfe3e7;
}

.user-info{
    margin:20px 0;
    padding:15px;
    background:#f8f9fa;
    border-radius:8px;
    color:#555;
}
</style>
</head>

<body>

<div class="container">
    <div class="card">

        <div class="success-icon">&#10004;</div>

        <h1>Welcome <%= request.getAttribute("username") %></h1>

        <div class="user-info">
            You have successfully logged in to the application.
        </div>

        <p>
            Your account has been authenticated successfully.
            You can now access the application's features and services.
        </p>

        <div class="button-group">
            <a href="index.html" class="btn btn-secondary">
                Logout
            </a>

            <a href="dashboard.html" class="btn btn-primary">
                Continue
            </a>
        </div>

    </div>
</div>

</body>
</html>
