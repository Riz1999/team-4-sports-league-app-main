document.addEventListener('DOMContentLoaded', function () {
    // Get references to the filter form and elements
    const sportFilter = document.getElementById('sportFilter');
    const statusFilter = document.getElementById('statusFilter');
    const playerFilter = document.getElementById('playerFilter');
    const fixtureRows = document.querySelectorAll('.fixture-table tbody tr'); // All rows in the fixture table

    // Event listener for Apply Filter button click
    document.getElementById('applyFilter').addEventListener('click', function () {
        const selectedSport = sportFilter.value.toLowerCase();
        const selectedStatus = statusFilter.value.toLowerCase();
        const playerSearchTerm = playerFilter.value.toLowerCase();

        // Loop through each fixture row to check if it matches the filter
        fixtureRows.forEach(function (row) {
            const sport = row.querySelector('td:nth-child(1)').textContent.toLowerCase();
            const status = row.querySelector('td:nth-child(6)').textContent.toLowerCase();
            const player1 = row.querySelector('td:nth-child(2)').textContent.toLowerCase();
            const player2 = row.querySelector('td:nth-child(3)').textContent.toLowerCase();

            // Check if row matches the selected filters
            const matchesSport = (selectedSport === 'all' || sport.includes(selectedSport));
            const matchesStatus = (selectedStatus === 'all' || status.includes(selectedStatus));
            const matchesPlayer = (player1.includes(playerSearchTerm) || player2.includes(playerSearchTerm));

            // Show the row if all conditions are met, otherwise hide it
            if (matchesSport && matchesStatus && matchesPlayer) {
                row.style.display = '';  // Show row
            } else {
                row.style.display = 'none';  // Hide row
            }
        });
    });

    // Event listener for Clear Filter button click
    document.getElementById('clearFilter').addEventListener('click', function () {
        // Reset the filter form values
        sportFilter.value = 'all';
        statusFilter.value = 'all';
        playerFilter.value = '';

        // Show all rows
        fixtureRows.forEach(function (row) {
            row.style.display = '';  // Show all rows
        });
    });
});
