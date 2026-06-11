<%--&lt;%&ndash;--%>
<%--  Payment page with auto-calculated and fixed amount--%>
<%--&ndash;%&gt;--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<%@ taglib prefix="c"--%>
<%--           uri="jakarta.tags.core" %>--%>
<%--<%@ taglib prefix="fmt"--%>
<%--           uri="jakarta.tags.fmt" %>--%>

<%--<%@ include file="/WEB-INF/views/common/header.jsp" %>--%>

<%--<h2>Payment</h2>--%>

<%--<c:if test="${not empty errorMessage}">--%>
<%--  <div style="background-color: #ffcccc; border: 1px solid #ff0000; padding: 10px; margin-bottom: 15px; color: #cc0000;">--%>
<%--    <strong>Error:</strong> ${errorMessage}--%>
<%--  </div>--%>
<%--</c:if>--%>

<%--<c:if test="${booking != null && payment != null}">--%>
<%--  <div style="border: 1px solid #ccc; padding: 15px; margin-bottom: 20px;">--%>

<%--    <h3>Booking Details</h3>--%>

<%--    <p>--%>
<%--      <strong>Booking ID:</strong> ${booking.bookingId}--%>
<%--    </p>--%>

<%--    <p>--%>
<%--      <strong>Room Number:</strong> ${booking.room.roomNumber}--%>
<%--    </p>--%>

<%--    <p>--%>
<%--      <strong>Room Type:</strong> ${booking.room.roomType}--%>
<%--    </p>--%>

<%--    <p>--%>
<%--      <strong>Room Price (per night):</strong>--%>
<%--      <fmt:formatNumber value="${booking.room.price}"--%>
<%--                        type="currency"--%>
<%--                        currencySymbol="$"/>--%>
<%--    </p>--%>

<%--    <p>--%>
<%--      <strong>Check-in Date:</strong> ${booking.checkInDate}--%>
<%--    </p>--%>

<%--    <p>--%>
<%--      <strong>Check-out Date:</strong> ${booking.checkOutDate}--%>
<%--    </p>--%>

<%--    <p>--%>
<%--      <strong>Number of Nights:</strong>--%>
<%--      ${booking.checkOutDate.toEpochDay() - booking.checkInDate.toEpochDay()}--%>
<%--    </p>--%>

<%--    <hr/>--%>

<%--    <h3>Payment Details</h3>--%>

<%--    <p>--%>
<%--      <strong>Payment ID:</strong> ${payment.paymentId}--%>
<%--    </p>--%>

<%--    <p style="background-color: #ffffcc; padding: 10px; border-left: 4px solid #ffcc00;">--%>
<%--      <strong>Payment Amount (Fixed - Non-Negotiable):</strong>--%>
<%--      <fmt:formatNumber value="${payment.amount}"--%>
<%--                        type="currency"--%>
<%--                        currencySymbol="$"/>--%>
<%--    </p>--%>

<%--    <p>--%>
<%--      <strong>Payment Status:</strong> ${payment.paymentStatus}--%>
<%--    </p>--%>

<%--    <c:if test="${payment.paymentStatus == 'PENDING'}">--%>
<%--      <form id="paymentForm" class="disable-on-submit" method="post"--%>
<%--            action="${pageContext.request.contextPath}/customer/payment">--%>

<%--        <input type="hidden"--%>
<%--               name="bookingId"--%>
<%--               value="${booking.bookingId}">--%>

<%--        <p style="color: #cc0000; font-weight: bold;">--%>
<%--          ⚠️ You must pay the exact amount shown above. Partial payments are not accepted.--%>
<%--        </p>--%>

<%--        <button id="payButton" type="submit" style="padding: 10px 20px; font-size: 16px; background-color: #4CAF50; color: white; border: none; cursor: pointer;">--%>
<%--          Pay Now (${payment.amount})--%>
<%--        </button>--%>

<%--      </form>--%>

<%--      <script type="text/javascript">--%>
<%--        // Prevent double-submit by disabling the Pay button on first submit--%>
<%--        (function() {--%>
<%--          try {--%>
<%--            var form = document.getElementById('paymentForm');--%>
<%--            if (!form) return;--%>
<%--            form.addEventListener('submit', function (e) {--%>
<%--              var btn = document.getElementById('payButton');--%>
<%--              if (!btn) return;--%>
<%--              // Disable button immediately to prevent duplicate submissions--%>
<%--              btn.disabled = true;--%>
<%--              // Provide user feedback--%>
<%--              var originalText = btn.innerText || btn.textContent;--%>
<%--              try {--%>
<%--                btn.innerText = 'Processing...';--%>
<%--              } catch (err) {--%>
<%--                // fallback for older browsers--%>
<%--                btn.textContent = 'Processing...';--%>
<%--              }--%>
<%--              btn.style.opacity = '0.6';--%>
<%--            }, { once: true });--%>
<%--          } catch (err) {--%>
<%--            // Fail silently; UI enhancement only--%>
<%--            console && console.error && console.error('Payment debounce script error', err);--%>
<%--          }--%>
<%--        })();--%>
<%--      </script>--%>
<%--    </c:if>--%>

<%--    <c:if test="${payment.paymentStatus == 'PAID'}">--%>
<%--      <p style="color: green; font-weight: bold; background-color: #ccffcc; padding: 10px;">--%>
<%--        ✓ Payment Completed Successfully on ${payment.paymentDate}--%>
<%--      </p>--%>
<%--    </c:if>--%>

<%--    <c:if test="${payment.paymentStatus == 'FAILED'}">--%>
<%--      <p style="color: red; font-weight: bold; background-color: #ffcccc; padding: 10px;">--%>
<%--        ✗ Payment Failed. Please try again or contact support.--%>
<%--      </p>--%>
<%--    </c:if>--%>

<%--  </div>--%>

<%--</c:if>--%>

<%--<c:if test="${booking == null || payment == null}">--%>
<%--  <p style="color: red;">--%>
<%--    Unable to load payment details. Please try again.--%>
<%--  </p>--%>
<%--</c:if>--%>

<%--<%@ include file="/WEB-INF/views/common/footer.jsp" %>--%>








<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<%@ taglib prefix="fmt"
           uri="jakarta.tags.fmt" %>

<%@ include file="/WEB-INF/views/common/header.jsp" %>

<div class="page-wrapper">

  <%@ include file="/WEB-INF/views/common/customer-sidebar.jsp" %>

  <div class="main-content">

    <div class="page-header">
      <h1>Payment Details</h1>
    </div>

    <c:if test="${not empty errorMessage}">
      <div class="alert alert-error">
          ${errorMessage}
      </div>
    </c:if>

    <c:if test="${booking != null && payment != null}">

      <div class="card">

        <div class="card-header">
          <h3>Booking Information</h3>
        </div>

        <div class="card-body">

          <p><strong>Booking ID:</strong> ${booking.bookingId}</p>
          <p><strong>Room Number:</strong> ${booking.room.roomNumber}</p>
          <p><strong>Room Type:</strong> ${booking.room.roomType}</p>

          <p>
            <strong>Room Price:</strong>
            <fmt:formatNumber value="${booking.room.price}"
                              type="currency"
                              currencySymbol="$"/>
          </p>

          <p>
            <strong>Check-In:</strong>
              ${booking.checkInDate}
          </p>

          <p>
            <strong>Check-Out:</strong>
              ${booking.checkOutDate}
          </p>

          <p>
            <strong>Total Nights:</strong>
              ${booking.checkOutDate.toEpochDay() - booking.checkInDate.toEpochDay()}
          </p>

        </div>

      </div>

      <br>

      <div class="card">

        <div class="card-header">
          <h3>Payment Information</h3>
        </div>

        <div class="card-body">

          <p>
            <strong>Payment ID:</strong>
              ${payment.paymentId}
          </p>

          <p>
            <strong>Amount:</strong>
            <fmt:formatNumber value="${payment.amount}"
                              type="currency"
                              currencySymbol="$"/>
          </p>

          <p>

            <strong>Status:</strong>

            <c:choose>

              <c:when test="${payment.paymentStatus == 'PAID'}">
                                <span class="badge badge-success">
                                    PAID
                                </span>
              </c:when>

              <c:when test="${payment.paymentStatus == 'FAILED'}">
                                <span class="badge badge-danger">
                                    FAILED
                                </span>
              </c:when>

              <c:otherwise>
                                <span class="badge badge-warning">
                                    PENDING
                                </span>
              </c:otherwise>

            </c:choose>

          </p>

          <br>

          <c:if test="${payment.paymentStatus == 'PENDING'}">

            <div class="alert alert-warning">
              You must pay the exact amount shown above.
            </div>

            <form id="paymentForm"
                  method="post"
                  action="${pageContext.request.contextPath}/customer/payment">

              <input type="hidden"
                     name="bookingId"
                     value="${booking.bookingId}">

              <button id="payButton"
                      type="submit"
                      class="btn btn-primary">

                Pay Now
                ($${payment.amount})

              </button>

            </form>

          </c:if>

          <c:if test="${payment.paymentStatus == 'PAID'}">

            <div class="alert alert-success">

              Payment completed successfully on
                ${payment.paymentDate}

            </div>

          </c:if>

          <c:if test="${payment.paymentStatus == 'FAILED'}">

            <div class="alert alert-error">

              Payment failed.
              Please try again.

            </div>

          </c:if>

        </div>

      </div>

    </c:if>

    <c:if test="${booking == null || payment == null}">

      <div class="alert alert-error">
        Unable to load payment details.
      </div>

    </c:if>

  </div>

</div>

<script>

  (function () {

    var form =
            document.getElementById("paymentForm");

    if (!form) {
      return;
    }

    form.addEventListener("submit", function () {

      var btn =
              document.getElementById("payButton");

      btn.disabled = true;
      btn.innerText = "Processing...";
      btn.style.opacity = "0.6";

    });

  })();

</script>

<%@ include file="/WEB-INF/views/common/footer.jsp" %>


