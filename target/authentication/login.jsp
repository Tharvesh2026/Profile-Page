<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Authentication Application</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="alert-container" id="alertContainer"></div>

    <div class="container">
        <div class="card">
            <h2>Welcome Back</h2>
            <p class="subtitle">Please sign in to access your profile</p>

            <form id="loginForm" onsubmit="handleLogin(event)">
                <div class="form-group">
                    <label for="username">Username</label>
                    <input type="text" id="username" placeholder="aravind" required autocomplete="username">
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" placeholder="••••••••" required autocomplete="current-password">
                </div>

                <button type="submit" class="btn" id="submitBtn">
                    Login
                </button>
            </form>

            <div class="footer-text">
                New User? <a href="${pageContext.request.contextPath}/signup.jsp">Register</a>
            </div>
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

        async function handleLogin(event) {
            event.preventDefault();
            
            const username = document.getElementById('username').value;
            const password = document.getElementById('password').value;
            
            const submitBtn = document.getElementById('submitBtn');
            submitBtn.disabled = true;
            submitBtn.innerHTML = '<div class="spinner"></div> Logging in...';

            try {
                const response = await fetch('${pageContext.request.contextPath}/login', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json'
                    },
                    body: JSON.stringify({
                        username: username,
                        password: password
                    })
                });

                const result = await response.json();

                if (response.ok && result.status === 'SUCCESS') {
                    // Redirect to profile.jsp
                    window.location.href = '${pageContext.request.contextPath}/profile.jsp';
                } else {
                    showAlert(result.message || 'Invalid Username or Password', 'error');
                }
            } catch (error) {
                showAlert('Network error occurred. Please try again.', 'error');
                console.error(error);
            } finally {
                submitBtn.disabled = false;
                submitBtn.innerText = 'Login';
            }
        }
    </script>
</body>
</html>
