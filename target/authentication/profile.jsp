<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile - Authentication Application</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="alert-container" id="alertContainer"></div>

    <div class="container card-large">
        <div class="card card-large">
            <div class="profile-header">
                <div class="avatar" id="avatarIcon">U</div>
                <h2 id="welcomeMsg">Welcome</h2>
                <span class="badge">Authenticated Session</span>
            </div>

            <h3 style="margin-top: 30px; border-bottom: 1px solid rgba(255,255,255,0.1); padding-bottom: 8px;">User Details</h3>
            <div class="profile-info">
                <div class="info-box">
                    <div class="info-label">User ID</div>
                    <div class="info-value" id="userId">-</div>
                </div>
                <div class="info-box">
                    <div class="info-label">Full Name</div>
                    <div class="info-value" id="fullName">-</div>
                </div>
                <div class="info-box">
                    <div class="info-label">Username</div>
                    <div class="info-value" id="username">-</div>
                </div>
                <div class="info-box">
                    <div class="info-label">Email Address</div>
                    <div class="info-value" id="email">-</div>
                </div>
            </div>

            <h3 style="margin-top: 20px; border-bottom: 1px solid rgba(255,255,255,0.1); padding-bottom: 8px;">Session Information</h3>
            <div class="profile-info">
                <div class="info-box" style="grid-column: span 2;">
                    <div class="info-label">Session ID</div>
                    <div class="info-value" id="sessionId" style="font-family: monospace; font-size: 0.95rem;">-</div>
                </div>
                <div class="info-box">
                    <div class="info-label">Session Creation Time</div>
                    <div class="info-value" id="creationTime">-</div>
                </div>
                <div class="info-box">
                    <div class="info-label">Session Expiry Time</div>
                    <div class="info-value" id="expiryTime">-</div>
                </div>
                <div class="info-box" style="grid-column: span 2; display: flex; justify-content: space-between; align-items: center; background: rgba(76, 201, 240, 0.05); border-color: rgba(76, 201, 240, 0.15);">
                    <div>
                        <div class="info-label" style="color: var(--accent-color);">Expires In</div>
                        <div class="info-value" id="expiresIn" style="font-size: 1.3rem; color: var(--accent-color);">-</div>
                    </div>
                    <button class="btn-secondary" onclick="loadProfile()" style="padding: 8px 16px; border-radius: 8px; font-size: 0.85rem; width: auto;">Refresh Session</button>
                </div>
            </div>

            <div style="margin-top: 30px; display: flex; justify-content: flex-end;">
                <a href="${pageContext.request.contextPath}/logout" class="btn" style="width: auto; padding: 12px 30px; background: linear-gradient(135deg, var(--error-color) 0%, #d62828 100%); box-shadow: 0 4px 15px rgba(230, 57, 70, 0.3);">
                    Logout
                </a>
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

        async function loadProfile() {
            try {
                const response = await fetch('${pageContext.request.contextPath}/profile');
                if (response.status === 401) {
                    window.location.href = '${pageContext.request.contextPath}/login.jsp';
                    return;
                }

                const result = await response.json();

                if (response.ok && result.status === 'SUCCESS') {
                    document.getElementById('welcomeMsg').innerText = 'Welcome ' + result.name;
                    document.getElementById('avatarIcon').innerText = result.name.charAt(0).toUpperCase();
                    document.getElementById('userId').innerText = result.id;
                    document.getElementById('fullName').innerText = result.name;
                    document.getElementById('username').innerText = result.username;
                    document.getElementById('email').innerText = result.email;
                    document.getElementById('sessionId').innerText = result.sessionId;
                    document.getElementById('creationTime').innerText = result.creationTime;
                    document.getElementById('expiryTime').innerText = result.expiryTime;
                    document.getElementById('expiresIn').innerText = result.expiresIn;
                } else {
                    showAlert('Failed to load profile details.', 'error');
                }
            } catch (error) {
                showAlert('Network error trying to fetch profile.', 'error');
                console.error(error);
            }
        }

        // Load profile on load
        window.addEventListener('DOMContentLoaded', loadProfile);
    </script>
</body>
</html>
