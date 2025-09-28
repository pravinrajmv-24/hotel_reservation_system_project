// Wait until the entire DOM is loaded before running the script
document.addEventListener("DOMContentLoaded", () => {
  
  // Get references to all relevant form input elements by their IDs
  const roomType = document.getElementById("roomType");
  const stayDays = document.getElementById("stayDays");
  const numRooms = document.getElementById("numRooms");
  const numAdults = document.getElementById("numAdults");
  const numChildren = document.getElementById("numChildren");
  const buffet = document.getElementById("buffet");
  const totalPriceSpan = document.getElementById("totalPrice"); // element to display calculated total
  const hiddenPriceInput = document.getElementById("hiddenPrice"); // hidden input to store total for submission
  const form = document.getElementById("reservationForm"); // the form element itself

  // Function to calculate the total reservation price
  function calculateTotal() {
    // Get selected room price (from data attribute) or 0 if not selected
    const roomPrice = parseFloat(roomType.selectedOptions[0].dataset.price || 0);
    // Get selected buffet price (from data attribute) or 0 if not selected
    const buffetPrice = parseFloat(buffet.selectedOptions[0].dataset.price || 0);
    // Parse numeric values from input fields, defaulting to 0 if empty
    const days = parseInt(stayDays.value || 0);
    const rooms = parseInt(numRooms.value || 0);
    const adults = parseInt(numAdults.value || 0);
    const children = parseInt(numChildren.value || 0);

    // Calculate total price:
    // Room price * number of rooms * number of days
    // + Buffet price * total guests * number of days
    const total = (roomPrice * rooms * days) + (buffetPrice * (adults + children) * days);

    // Update the total price display (two decimal places)
    totalPriceSpan.textContent = total.toFixed(2);
    // Store total price in hidden input for form submission
    hiddenPriceInput.value = total;
  }

  // Add event listeners to all input fields to recalculate total whenever any value changes
  [roomType, stayDays, numRooms, numAdults, numChildren, buffet].forEach(el =>
    el.addEventListener("input", calculateTotal)
  );

  // Perform initial calculation on page load
  calculateTotal();

  // Handle form submission
  const arrivalDateInput = form.querySelector('input[name="reservationFromDate"]'); // get arrival date input
  form.addEventListener("submit", (e) => {
    
    // Format the arrival date as yyyy-MM-dd before submission
    if (arrivalDateInput.value) {
        const date = new Date(arrivalDateInput.value);
        const year = date.getFullYear();
        const month = String(date.getMonth() + 1).padStart(2, '0'); // month is 0-indexed
        const day = String(date.getDate()).padStart(2, '0');
        arrivalDateInput.value = `${year}-${month}-${day}`;
    }
    
    // Prevent form submission if total price is 0 or less
    if (parseFloat(hiddenPriceInput.value) <= 0) {
      e.preventDefault();
      alert("Total price cannot be 0. Please check your booking details.");
    }
  });
});
