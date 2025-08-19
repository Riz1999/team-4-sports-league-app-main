document.addEventListener("DOMContentLoaded", function() {
    const filterSelect = document.getElementById('sort-by'); // Dropdown for sorting
    const applyFilterBtn = document.getElementById('apply-filter'); // Button to apply filter
    const searchInput = document.getElementById('search-name'); // Search input field
    const playerListContainer = document.getElementById('rankings'); // The container of player elements

    // Function to fetch players from the server
    function updatePlayerList() {
        const searchTerm = searchInput.value.trim(); // Get the search term
        const sortByValue = filterSelect.value; // Get the selected sort option

        // Update URL with the search term and sort option without reloading the page
        const currentUrl = new URL(window.location.href);
        if (searchTerm) {
            currentUrl.searchParams.set('search', searchTerm); // Update search parameter
        } else {
            currentUrl.searchParams.delete('search'); // Remove search parameter if empty
        }
        currentUrl.searchParams.set('sortBy', sortByValue); // Update sort parameter
        history.replaceState(null, '', currentUrl); // Update the URL without reloading the page

        // Perform a fetch request to the server
        fetch(currentUrl)
            .then(response => response.text()) // Get the HTML of the filtered page
            .then(html => {
                // Clear the old player list before updating
                playerListContainer.innerHTML = ''; // Empty the container

                // Now update the player list container with the new player list HTML
                const tempDiv = document.createElement('div');
                tempDiv.innerHTML = html;

                // Assuming the players are in a div with id 'rankings', extract that part and update the container
                const newPlayers = tempDiv.querySelector('#rankings').innerHTML;

                // Update the container with the new filtered list
                playerListContainer.innerHTML = newPlayers;
            })
            .catch(error => {
                console.error("Error fetching player data:", error);
            });
    }

    // Live search functionality (this triggers on input)
    searchInput.addEventListener('input', function() {
        updatePlayerList(); // Automatically update on typing
    });

    // Filter functionality (apply only when the filter button is clicked)
    applyFilterBtn.addEventListener('click', function(event) {
        event.preventDefault(); // Prevent the default form submit behavior

        const searchTerm = searchInput.value.trim(); // Get the search term
        const sortByValue = filterSelect.value; // Get the selected sort option

        // Update URL with the search term and sort option without reloading the page
        const currentUrl = new URL(window.location.href);
        if (searchTerm) {
            currentUrl.searchParams.set('search', searchTerm); // Update search parameter
        } else {
            currentUrl.searchParams.delete('search'); // Remove search parameter if empty
        }
        currentUrl.searchParams.set('sortBy', sortByValue); // Update sort parameter
        history.replaceState(null, '', currentUrl); // Update the URL without reloading the page

        // Perform a fetch request to the server
        fetch(currentUrl)
            .then(response => response.text()) // Get the HTML of the filtered page
            .then(html => {
                // Clear the old player list before updating
                playerListContainer.innerHTML = ''; // Empty the container

                // Now update the player list container with the new player list HTML
                const tempDiv = document.createElement('div');
                tempDiv.innerHTML = html;

                // Assuming the players are in a div with id 'rankings', extract that part and update the container
                const newPlayers = tempDiv.querySelector('#rankings').innerHTML;

                // Update the container with the new filtered list
                playerListContainer.innerHTML = newPlayers;
            })
            .catch(error => {
                console.error("Error fetching player data:", error);
            });
    });

    // Handle URL parameters on page load (in case there is a search term or sort option in the URL)
    const urlParams = new URLSearchParams(window.location.search); // Get URL parameters
    const searchQuery = urlParams.get('search'); // Get search query from the URL
    const sortBy = urlParams.get('sortBy'); // Get sort query from the URL

    if (searchQuery) {
        searchInput.value = searchQuery; // Set search input value based on the URL
    }
    if (sortBy) {
        filterSelect.value = sortBy; // Set filter dropdown value based on the URL
    }

    // Fetch the players list initially based on URL parameters
    updatePlayerList();
});