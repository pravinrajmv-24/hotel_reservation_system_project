/* HERO PARALLAX */
// Adds a parallax effect to the hero section when the mouse moves
document.addEventListener("mousemove", (e) => {
  const hero = document.querySelector(".hero-content"); // Selects the hero content element
  if (!hero) return; // Exit if hero element is not found

  // Calculate horizontal and vertical movement relative to mouse position
  const moveX = (e.clientX / window.innerWidth - 0.5) * 20;
  const moveY = (e.clientY / window.innerHeight - 0.5) * 20;

  // Apply CSS transform to move the hero content accordingly
  hero.style.transform = `translate(${moveX}px, ${moveY}px)`;
});

/* REVIEWS CAROUSEL */
// Executes code when the DOM content is fully loaded
document.addEventListener("DOMContentLoaded", () => {
  const track = document.querySelector(".review-track"); // The container holding review items
  const nextBtn = document.getElementById("nextReview"); // Button to scroll to next reviews
  const prevBtn = document.getElementById("prevReview"); // Button to scroll to previous reviews

  if (track && nextBtn && prevBtn) {
    // Scrolls the track to the right when next button is clicked
    nextBtn.addEventListener("click", () => {
      track.scrollBy({ left: 300, behavior: "smooth" });
    });

    // Scrolls the track to the left when previous button is clicked
    prevBtn.addEventListener("click", () => {
      track.scrollBy({ left: -300, behavior: "smooth" });
    });
  }

  /* PRICE CALCULATION FOR RESERVATION FORM */
  const roomType = document.getElementById("roomType"); // Dropdown for room type
  const stayDays = document.getElementById("stayDays"); // Input for number of stay days
  const numRooms = document.getElementById("numRooms"); // Input for number of rooms
  const buffet = document.getElementById("buffet"); // Dropdown for buffet option
  const numAdults = document.getElementById("numAdults"); // Input for number of adults
  const numChildren = document.getElementById("numChildren"); // Input for number of children
  const totalPriceElement = document.getElementById("totalPrice"); // Element to display total price
  const hiddenPrice = document.getElementById("hiddenPrice"); // Hidden input for total price submission

  // Function to calculate total reservation price
  function calculatePrice() {
    // Fetch room and buffet prices from selected options' data attributes
    const roomPrice = parseInt(roomType?.selectedOptions[0]?.dataset.price) || 0;
    const buffetPrice = parseInt(buffet?.selectedOptions[0]?.dataset.price) || 0;
    const days = parseInt(stayDays?.value) || 0;
    const rooms = parseInt(numRooms?.value) || 0;
    const adults = parseInt(numAdults?.value) || 0;
    const children = parseInt(numChildren?.value) || 0;

    // Calculate total: room price * number of rooms * days + buffet price * total guests * days
    const total =
      roomPrice * rooms * days +
      buffetPrice * (adults + children) * days;

    // Update UI and hidden input with formatted total price
    if (totalPriceElement) totalPriceElement.textContent = total.toFixed(2);
    if (hiddenPrice) hiddenPrice.value = total.toFixed(2);
  }

  // Attach 'input' event listeners to recalculate price when any field changes
  if (roomType && stayDays && numRooms && buffet) {
    [roomType, stayDays, numRooms, buffet, numAdults, numChildren].forEach((el) =>
      el?.addEventListener("input", calculatePrice)
    );
  }
});
