// Toggle panels: Switch between Sign In and Sign Up UI panels
const signUpButton = document.getElementById("signUp"); // Get the Sign Up button element
const signInButton = document.getElementById("signIn"); // Get the Sign In button element
const container = document.getElementById("container"); // Get the main container holding both panels

// When "Sign Up" button is clicked, add the class to show Sign Up panel
signUpButton.addEventListener("click", () => {
  container.classList.add("right-panel-active"); // CSS handles the panel transition
});

// When "Sign In" button is clicked, remove the class to show Sign In panel
signInButton.addEventListener("click", () => {
  container.classList.remove("right-panel-active");
});

// Handle SIGNUP form submission using AJAX
document.getElementById("signupForm").addEventListener("submit", async (e) => {
  e.preventDefault(); // Prevent the default form submission (page reload)

  const formData = new FormData(e.target); // Collect all form data
  const msg = document.getElementById("signupMessage"); // Element to show messages to the user

  try {
    // Send POST request to backend signup API
    const response = await fetch("/api/auth/signup", {
      method: "POST",
      body: formData
    });

    const text = await response.text(); // Read response text

    if (response.ok) {
      // If signup successful
      msg.textContent = "Signup successful! Redirecting to Sign In...";
      msg.style.color = "green";

      // Wait 2 seconds, then switch to Sign In panel
      setTimeout(() => {
        container.classList.remove("right-panel-active");
      }, 2000);
    } else {
      // If signup failed, show error message returned by backend
      msg.textContent = "❌ " + text;
      msg.style.color = "red";
    }
  } catch (error) {
    // Handle network or unexpected errors
    msg.textContent = "⚠️ Something went wrong!";
    msg.style.color = "red";
  }
});

// Handle SIGNIN form submission (only shows a message; actual login is handled by backend)
document.getElementById("signinForm").addEventListener("submit", (e) => {
  const msg = document.getElementById("signinMessage"); // Element to show login message
  msg.textContent = "Processing login..."; // Inform user that login is in progress
  msg.style.color = "blue";
});
