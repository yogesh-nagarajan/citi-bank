document.addEventListener("DOMContentLoaded", function () {

    console.log("Payment button script loaded.");

    const paymentButton = document.getElementById("payment-button");
    const path = '/bin/paymentServlet?payment_path=' + window.location.pathname;

    paymentButton.addEventListener("click", function () {
        alert("Payment button clicked at the path: " + path);
    });
}); 