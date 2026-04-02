document.addEventListener("click", function(event) {
    const signOnBtn = event.target.closest("#signOnButton");
    const dropdown = document.getElementById("signOnDropdown");
    
    if (signOnBtn) {
        // Clicked inside the button
        event.stopPropagation();
        if (dropdown) {
            dropdown.classList.toggle("hidden");
        }
    } else {
        // Clicked outside the button
        if (dropdown && !dropdown.contains(event.target)) {
            dropdown.classList.add("hidden");
        }
    }
});