// Wait until the full HTML document is loaded before running the script
document.addEventListener("DOMContentLoaded", () => { 

  // Select all buttons with the classes 'btn' and 'delete'
  const deleteButtons = document.querySelectorAll(".btn.delete");

  // Loop through each delete button and attach a click event listener
  deleteButtons.forEach((button) => {
    button.addEventListener("click", async () => {

      // Get the reservation ID from the button's data-id attribute
      const reservationId = button.dataset.id;

      // Show a confirmation dialog to the user before deleting
      if (!confirm(`Are you sure you want to delete reservation #${reservationId}?`)) {
        return; // Exit if user cancels
      }

      try {
        // Send a DELETE request to the server for the specific reservation
        const response = await fetch(`/reservations/${reservationId}`, {
          method: "DELETE",
          headers: { "X-Requested-With": "XMLHttpRequest" } // Indicates an AJAX request
        });

        // If the server responds with success
        if (response.ok) {
          alert("Reservation deleted successfully!"); // Notify the user
          window.location.reload(); // Reload the page to reflect changes
        } else {
          alert("Failed to delete reservation."); // Notify user if server returns error
        }
      } catch (error) {
        // Handle network or other unexpected errors
        alert("Error: " + error);
      }
    });
  });
});
