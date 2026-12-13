<%@ page contentType="text/html;charset=UTF-8" %>
<!doctype html><html><head><meta name="viewport" content="width=device-width,initial-scale=1"><link rel="stylesheet" href="style.css"><title>Customer Feedback System</title></head><body>
<header><div class="nav"><strong>Customer Feedback System</strong><a href="admin/login.jsp">Admin</a></div></header>
<main class="card"><span class="tag">CUSTOMER EXPERIENCE</span><h1>We value your feedback.</h1><p class="muted">Tell us about your experience. Your feedback helps us improve.</p>
<% if("1".equals(request.getParameter("sent"))){ %><p class="success">Thank you! Your feedback was submitted.</p><% } %>
<% if("1".equals(request.getParameter("error"))){ %><p class="error">Please complete the required fields and choose a rating.</p><% } %>
<form action="submit" method="post">
<label>Your name *<input name="name" maxlength="100" required></label>
<label>Email (optional)<input name="email" type="email" maxlength="160"></label>
<label>Product / service *<input name="product" maxlength="120" required></label>
<label>How would you rate your experience? *<select name="rating" required><option value="">Select rating</option><option value="5">★★★★★ - Excellent</option><option value="4">★★★★ - Very good</option><option value="3">★★★ - Good</option><option value="2">★★ - Fair</option><option value="1">★ - Poor</option></select></label>
<label>Comments / suggestions<textarea name="message" rows="5" maxlength="3000" placeholder="Share your experience..."></textarea></label>
<button type="submit">Submit feedback</button></form><p class="tiny">Please do not include passwords or sensitive personal information.</p></main>
<footer>Customer Feedback System · Public feedback portal</footer></body></html>
