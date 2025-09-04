$(document).ready(function () {
    let myChart; // variable globale pour le chart
    let allData = []; // stocker toutes les données reçues
    let dataTable; // DataTable global

    // === Fonction pour appliquer le filtre (dates) ===
    function getFilteredData() {
        const startMonth = document.getElementById("startMonth").value;
        const endMonth = document.getElementById("endMonth").value;

        let filteredData = allData;
        if (startMonth && endMonth) {
            const start = new Date(startMonth + "-01");
            const end = new Date(endMonth + "-01");
            end.setMonth(end.getMonth() + 1); // inclure tout le mois de fin

            filteredData = allData.filter(r => {
                const d = new Date(r.dateReservation);
                return d >= start && d < end;
            });
        }
        return filteredData;
    }

    // === Fonction pour construire la chart ===
    function buildChart(filteredData) {
        const reservationsParSalle = {};
        filteredData.forEach(r => {
            if (!reservationsParSalle[r.salle]) {
                reservationsParSalle[r.salle] = 0;
            }
            reservationsParSalle[r.salle]++;
        });

        const labels = Object.keys(reservationsParSalle);
        const values = Object.values(reservationsParSalle);

        if (myChart) {
            myChart.destroy();
        }

        const ctx = document.getElementById('myChart').getContext('2d');
        myChart = new Chart(ctx, {
            type: 'bar',
            data: {
                labels: labels,
                datasets: [{
                    label: 'Nombre de réservations',
                    data: values,
                    backgroundColor: '#198754',
                    borderColor: 'rgba(75, 192, 192, 1)',
                    borderWidth: 0.2,
                    barPercentage: 0.9,
                    categoryPercentage: 0.4
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: true,
                plugins: {
                    legend: { display: false },
                    title: {
                        display: true,
                        text: 'Nombre de réservations par salle',
                        font: { size: 18, weight: 'normal' },
                        color: '#333',
                        padding: { top: 10, bottom: 20 }
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: { stepSize: 1 },
                        suggestedMax: Math.max(...values, 0) + 2
                    },
                    x: { barPercentage: 0.9, categoryPercentage: 0.4 }
                }
            }
        });
    }

    // === Fonction pour mettre à jour le tableau ===
    function buildTable(filteredData) {
        // Vider et remplir le tableau avec DataTables
        dataTable.clear();
        dataTable.rows.add(filteredData.map((r,index) => [
            index + 1,
            r.username,
            r.salle,
            r.lieu,
            r.adresse,
            r.dateReservation,
            r.nom,
            r.telephone
        ]));
        dataTable.draw();
    }

    // === Charger les données ===
    fetch('/fixed')
        .then(res => res.json())
        .then(data => {
            allData = data;

            // Init DataTable une seule fois
            dataTable = $('#reservationTable').DataTable({
                paging: false,
                searching: true,
                ordering: true,
                info: false,
                lengthChange: false,
                language: {
                    url: "https://cdn.datatables.net/plug-ins/1.13.6/i18n/fr-FR.json"
                },
                columnDefs: [
                    { orderable: false, targets: 4 }
                ]
    
                
            });

            // Construire tableau + chart initiaux
            buildTable(allData);
            buildChart(allData);
        });

    // === Refiltrer à chaque changement de mois ===
    $("#startMonth, #endMonth").on("change", function () {
        const filteredData = getFilteredData();
        buildTable(filteredData);
        buildChart(filteredData);
    });
});



function openPopup(url) {
    fetch(url)
        .then(res => res.text())
        .then(html => {
            $('#popupContent').html(html);
            $('#myModal').show();
        });
}

function closePopup() {
    $('#myModal').hide();
}