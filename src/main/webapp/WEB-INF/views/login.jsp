<%@ page contentType="text/html; charset=UTF-8" import="com.haulandrepair.*,java.util.List" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<section class="contact_section layout_padding">
  <div class="container">
    <div class="heading_container heading_center"><h2>Login</h2></div>
    <div class="row"><div class="col-md-6 mx-auto"><div class="form_container">
<% String err = (String) request.getAttribute("error"); if (err != null) { %><div class="alert alert-danger"><%= Web.esc(err) %></div><% } %>
<% if ("1".equals(request.getParameter("registered"))) { %><div class="alert alert-success">Account created. Please log in.</div><% } %>
<form method="post" action="login">
  <input type="hidden" name="csrf" value="<%= Web.csrf(session) %>">
  <div class="form-group"><input type="email" name="email" class="form-control" placeholder="Email" required></div>
  <div class="form-group"><input type="password" name="password" class="form-control" placeholder="Password" required></div>
  <div class="btn-box"><button type="submit">Login</button></div>
</form>
<p class="mt-3 text-center">No account yet? <a href="register">Register</a></p>
    </div></div></div>
  </div>
</section>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
