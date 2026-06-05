<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign Up - Authentication Application</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="alert-container" id="alertContainer"></div>

    <div class="container">
        <div class="card" id="signupCard">
            <h2>Create Account</h2>
            <p class="subtitle">Join us to access the profile services</p>

            <form id="signupForm" onsubmit="handleSignup(event)">
                <div class="form-group">
                    <label for="fullName">Full Name</label>
                    <input type="text" id="fullName" placeholder="Aravind" required autocomplete="name">
                </div>

                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email" id="email" placeholder="aravind@gmail.com" required autocomplete="email">
                </div>

                <div class="form-group">
                    <label for="username">Username</label>
                    <input type="text" id="username" placeholder="aravind" required autocomplete="username">
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" placeholder="••••••••" required autocomplete="new-password">
                </div>

                <button type="submit" class="btn" id="submitBtn">
                    Register
                </button>
            </form>

            <div class="footer-text">
                Already have an account? <a href="${pageContext.request.contextPath}/login.jsp">Login</a>
            </div>
        </div>

        <!-- Success view (initially hidden) -->
        <div class="card success-overlay" id="successCard" style="display: none;">
            <div class="success-icon">✓</div>
            <h2>Registration Successful</h2>
            <p class="subtitle" style="margin-bottom: 25px;">Please Login To Continue</p>
            <a href="${pageContext.request.contextPath}/login.jsp" class="btn">Go To Login</a>
        </div>
    </div>

    <script>
        function showAlert(message, type) {
            const container = document.getElementById('alertContainer');
            const alert = document.createElement('div');
            alert.className = `alert alert-${type}`;
            
            alert.innerHTML = `
                <span class="alert-message">${message}</span>
                <button class="alert-close" onclick="this.parentElement.remove()">×</button>
            `;
            
            container.appendChild(alert);
            
            // Auto remove after 5 seconds
            setTimeout(() => {
                alert.style.opacity = '0';
                alert.style.transform = 'translateX(100%)';
                setTimeout(() => alert.remove(), 300);
            }, 5000);
        }

        async function handleSignup(event) {
            event.preventDefault();
            
            const fullName = document.getElementById('fullName').value;
            const email = document.getElementById('email').value;
            const username = document.getElementById('username').value;
            const password = document.getElementById('password').value;
            
            const submitBtn = document.getElementById('submitBtn');
            submitBtn.disabled = true;
            submitBtn.innerHTML = '<div class="spinner"></div> Registering...';

            try {
                const response = await fetch('${pageContext.request.contextPath}/signup', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        name: fullName,
                        email: email,
                        username: username,
                        password: password
                    })
                });

                const result = await response.json();

                if (response.ok && result.status === 'SUCCESS') {
                    // Show success card and hide signup card
                    document.getElementById('signupCard').style.display = 'none';
                    document.getElementById('successCard').style.display = 'block';
                } else {
                    showAlert(result.message || 'Registration failed.', 'error');
                }
            } catch (error) {
                showAlert('Network error occurred. Please try again.', 'error');
                console.error(error);
            } finally {
                submitBtn.disabled = false;
                submitBtn.innerText = 'Register';
            }
        }
    </script>
</body>
</html>
