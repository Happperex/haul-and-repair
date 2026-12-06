<%@ page contentType="text/html; charset=UTF-8" import="com.haulandrepair.*,java.util.List" %>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<section class="contact_section layout_padding">
  <div class="container">
    <div class="heading_container heading_center"><h2>Welcome, <%= Web.esc((String) session.getAttribute("user")) %></h2></div>
    <div class="row"><div class="col-md-6 mx-auto"><div class="form_container">
<h5>Request a repair</h5>
<form method="post" action="dashboard">
  <input type="hidden" name="csrf" value="<%= Web.csrf(session) %>">
  <div class="form-group"><input type="text" name="device" class="form-control" placeholder="Device (e.g. Acer laptop)" maxlength="80" required></div>
  <div class="form-group"><input type="text" name="issue" class="form-control" placeholder="What is wrong with it?" maxlength="300" required></div>
  <div class="btn-box"><button type="submit">Submit request</button></div>
</form>
<h5 class="mt-4">Your requests</h5>
<% List<RepairStore.Request> reqs = (List<RepairStore.Request>) request.getAttribute("requests");
   if (reqs == null || reqs.isEmpty()) { %><p>No requests yet.</p><% } else { %>
<table class="table table-sm">
  <thead><tr><th>Device</th><th>Issue</th><th>Status</th><th>Date</th></tr></thead>
  <tbody>
  <% for (RepairStore.Request r : reqs) { %>
    <tr><td><%= Web.esc(r.device()) %></td><td><%= Web.esc(r.issue()) %></td><td><%= Web.esc(r.status()) %></td><td><%= Web.esc(r.time()) %></td></tr>
  <% } %>
  </tbody>
</table>
<% } %>
<p class="text-center"><a href="logout">Log out</a></p>
    </div></div></div>
  </div>
</section>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
