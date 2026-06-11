<%--   &lt;%&ndash;--%>
<%--  Created by IntelliJ IDEA.--%>
<%--  User: Avinash Raj--%>
<%--  Date: 31-05-2026--%>
<%--  Time: 15:32--%>
<%--  To change this template use File | Settings | File Templates.--%>
<%--&ndash;%&gt;--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<%@ taglib prefix="c"--%>
<%--           uri="jakarta.tags.core" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/navbar.jsp" %>--%>
<%--<%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>--%>

<%--<h2>Room Management</h2>--%>

<%--<a href="?action=add">--%>
<%--  Add Room--%>
<%--</a>--%>

<%--   <h3>Add New Room</h3>--%>

<%--   <form method="post"--%>
<%--         action="${pageContext.request.contextPath}/admin/rooms">--%>

<%--     <label>Room Number</label>--%>
<%--     <input type="text"--%>
<%--            name="roomNumber"--%>
<%--            required>--%>

<%--     <br><br>--%>

<%--     <label>Room Type</label>--%>
<%--     <select name="roomType">--%>
<%--       <option value="STANDARD">STANDARD</option>--%>
<%--       <option value="DELUXE">DELUXE</option>--%>
<%--       <option value="SUITE">SUITE</option>--%>
<%--     </select>--%>

<%--     <br><br>--%>

<%--     <label>Price</label>--%>
<%--     <input type="number"--%>
<%--            step="0.01"--%>
<%--            name="price"--%>
<%--            required>--%>

<%--     <br><br>--%>

<%--     <button type="submit">--%>
<%--       Add Room--%>
<%--     </button>--%>

<%--   </form>--%>

<%--   <c:if test="${editRoom != null}">--%>

<%--     <h3>Edit Room</h3>--%>

<%--     <form method="post"--%>
<%--           action="${pageContext.request.contextPath}/admin/rooms">--%>

<%--       <input type="hidden"--%>
<%--              name="roomId"--%>
<%--              value="${editRoom.roomId}">--%>

<%--       <label>Room Number</label>--%>

<%--       <input type="text"--%>
<%--              name="roomNumber"--%>
<%--              value="${editRoom.roomNumber}"--%>
<%--              required>--%>

<%--       <br><br>--%>

<%--       <label>Room Type</label>--%>

<%--       <select name="roomType">--%>

<%--         <option value="STANDARD">--%>
<%--           STANDARD--%>
<%--         </option>--%>

<%--         <option value="DELUXE">--%>
<%--           DELUXE--%>
<%--         </option>--%>

<%--         <option value="SUITE">--%>
<%--           SUITE--%>
<%--         </option>--%>

<%--       </select>--%>

<%--       <br><br>--%>

<%--       <label>Price</label>--%>

<%--       <input type="number"--%>
<%--              step="0.01"--%>
<%--              name="price"--%>
<%--              value="${editRoom.price}"--%>
<%--              required>--%>

<%--       <br><br>--%>

<%--       <button type="submit">--%>
<%--         Update Room--%>
<%--       </button>--%>

<%--     </form>--%>

<%--     <hr>--%>

<%--   </c:if>--%>

<%--   <hr>--%>

<%--<br><br>--%>

<%--<table border="1">--%>

<%--  <tr>--%>

<%--    <th>ID</th>--%>
<%--    <th>Room Number</th>--%>
<%--    <th>Room Type</th>--%>
<%--    <th>Price</th>--%>
<%--    <th>Status</th>--%>
<%--    <th>Action</th>--%>

<%--  </tr>--%>

<%--  <c:forEach var="room"--%>
<%--             items="${rooms}">--%>

<%--    <tr>--%>

<%--      <td>${room.roomId}</td>--%>

<%--      <td>${room.roomNumber}</td>--%>

<%--      <td>${room.roomType}</td>--%>

<%--      <td>${room.price}</td>--%>

<%--      <td>${room.roomStatus}</td>--%>

<%--      <td>--%>

<%--        <a href="?action=edit&id=${room.roomId}">--%>
<%--          Edit--%>
<%--        </a>--%>

<%--        |--%>

<%--        <a href="?action=delete&id=${room.roomId}">--%>
<%--          Delete--%>
<%--        </a>--%>

<%--      </td>--%>

<%--    </tr>--%>

<%--  </c:forEach>--%>

<%--</table>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>




<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>
<%@ include file="/WEB-INF/views/common/navbar.jsp" %>

<div class="page-wrapper">

  ```
  <%@ include file="/WEB-INF/views/common/admin-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>Room Management</h1>
    </div>

    <div class="card">

      <div class="card-header">
        <h3>Add New Room</h3>
      </div>

      <div class="card-body">

        <form method="post"
              action="${pageContext.request.contextPath}/admin/rooms">

          <div class="form-group">

            <label>Room Number</label>

            <input type="text"
                   name="roomNumber"
                   required>

          </div>

          <div class="form-group">

            <label>Room Type</label>

            <select name="roomType">

              <option value="STANDARD">
                STANDARD
              </option>

              <option value="DELUXE">
                DELUXE
              </option>

              <option value="SUITE">
                SUITE
              </option>

            </select>

          </div>

          <div class="form-group">

            <label>Price</label>

            <input type="number"
                   step="0.01"
                   name="price"
                   required>

          </div>

          <button type="submit"
                  class="btn btn-primary">

            Add Room

          </button>

        </form>

      </div>

    </div>

    <br>

    <c:if test="${editRoom != null}">

      <div class="card">

        <div class="card-header">
          <h3>Edit Room</h3>
        </div>

        <div class="card-body">

          <form method="post"
                action="${pageContext.request.contextPath}/admin/rooms">

            <input type="hidden"
                   name="roomId"
                   value="${editRoom.roomId}">

            <div class="form-group">

              <label>Room Number</label>

              <input type="text"
                     name="roomNumber"
                     value="${editRoom.roomNumber}"
                     required>

            </div>

            <div class="form-group">

              <label>Room Type</label>

              <select name="roomType">

                <option value="STANDARD">
                  STANDARD
                </option>

                <option value="DELUXE">
                  DELUXE
                </option>

                <option value="SUITE">
                  SUITE
                </option>

              </select>

            </div>

            <div class="form-group">

              <label>Price</label>

              <input type="number"
                     step="0.01"
                     name="price"
                     value="${editRoom.price}"
                     required>

            </div>

            <button type="submit"
                    class="btn btn-warning">

              Update Room

            </button>

          </form>

        </div>

      </div>

      <br>

    </c:if>

    <div class="card">

      <div class="card-header">
        <h3>Room List</h3>
      </div>

      <div class="card-body">

        <div class="table-wrapper">

          <table>

            <thead>

            <tr>

              <th>ID</th>
              <th>Room Number</th>
              <th>Room Type</th>
              <th>Price</th>
              <th>Status</th>
              <th>Action</th>

            </tr>

            </thead>

            <tbody>

            <c:forEach var="room"
                       items="${rooms}">

              <tr>

                <td>${room.roomId}</td>

                <td>${room.roomNumber}</td>

                <td>${room.roomType}</td>

                <td>${room.price}</td>

                <td>${room.roomStatus}</td>

                <td>

                  <a href="?action=edit&id=${room.roomId}">
                    Edit
                  </a>

                  |

                  <a href="?action=delete&id=${room.roomId}">
                    Delete
                  </a>

                </td>

              </tr>

            </c:forEach>

            </tbody>

          </table>

        </div>

      </div>

    </div>

  </div>
  ```

</div>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>
