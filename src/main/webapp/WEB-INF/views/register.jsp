<%@ page contentType="text/html; charset=UTF-8" import="com.haulandrepair.*,java.util.List" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<section class="contact_section layout_padding">
  <div class="container">
    <div class="heading_container heading_center"><h2>Create Account</h2></div>
    <div class="row"><div class="col-md-6 mx-auto"><div class="form_container">
<% String err = (String) request.getAttribute("error"); if (err != null) { %><div class="alert alert-danger"><%= Web.esc(err) %></div><% } %>
<form method="post" action="register">
  <input type="hidden" name="csrf" value="<%= Web.csrf(session) %>">
  <div class="form-group"><input type="text" name="name" class="form-control" placeholder="Full name" maxlength="60" required></div>
  <div class="form-group"><input type="email" name="email" class="form-control" placeholder="Email" maxlength="100" required></div>
  <div class="form-group"><input type="password" name="password" class="form-control" placeholder="Password (min 8 characters)" minlength="8" required></div>
  <div class="btn-box"><button type="submit">Register</button></div>
</form>
<p class="mt-3 text-center">Already have an account? <a href="login">Login</a></p>
    </div></div></div>
  </div>
</section>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
