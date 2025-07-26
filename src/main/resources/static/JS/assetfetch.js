
//Fill table with database assets
document.addEventListener("DOMContentLoaded", function() {
    fetch("/api/assets/all")
        .then(res => res.json())
        .then(data => renderAssets(data))
        .catch(err => console.error("Error fetching assets: ", err));

    //Adds listener for search function
    document.getElementById("searchForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const field = document.getElementById("searchField").value;
    const value = document.getElementById("searchValue").value.trim();

    if (!field || value === "") {
        alert("Please select a field and enter a search term.");
        return;
    }

    try {
        await fetchSearch(field, value);
    } catch (err) {
        console.error("Search failed:", err);
    }
    });

    //Adds listener for export function
    document.getElementById("exportForm").addEventListener("submit", function(e) {
        e.preventDefault();

        const selected = document.querySelectorAll('input[name="assetSelect"]:checked');
        const form = e.target;

        [...form.querySelectorAll('input[name="assetIds"]')].forEach(el => el.remove());

        selected.forEach(cb =>{
            const input = document.createElement("input");
            input.type = "hidden";
            input.name = "assetIds";
            input.value = cb.value;
            form.appendChild(input);
        });
        form.submit();
    });

});

function renderTableHeader(keys) {
    const theader = document.getElementById("assets-table-header");
    theader.innerHTML = "";

    const row = document.createElement("th");
    row.textContent = "Export?";
    theader.appendChild(row)

    keys.forEach(key => {
        const th = document.createElement("th");
        th.textContent = key.charAt(0).toUpperCase() + key.slice(1); // Capitalize first letter
        theader.appendChild(th);
    });
}

function renderAssets(data) {
    const tbody = document.getElementById("assets-table-body");
    tbody.innerHTML = "";

    if (data.length === 0) {
        tbody.innerHTML = "<tr><td colspan='100%'>No data found.</td></tr>";
        return;
    }
    const keys = Object.keys(data[0]);
    renderTableHeader(keys);

    //Renders each row
    data.forEach(asset => {
        const row = document.createElement("tr");

        const checkBoxTd = document.createElement("td"); //adds checkbox for export
        const checkBox = document.createElement("input");
        checkBox.type = "checkbox";
        checkBox.name = "assetSelect";
        checkBox.value = asset.assetId;
        checkBoxTd.appendChild(checkBox);
        row.appendChild(checkBoxTd);

        keys.forEach(key => {
            const cell = document.createElement("td");
            cell.textContent = asset[key];
            if (key === "assetId") { //adds click to assetId
                cell.style.cursor = "pointer";
                cell.addEventListener("click", () => {
                    window.location.href = `/assetSpecs?assetId=${asset[key]}`;
                });
            }
            row.appendChild(cell);
        });
        tbody.appendChild(row);
    });
}

async function fetchSearch(field, value) {
    try{
        const res = await fetch(`/api/assets/search?field=${field}&value=${encodeURIComponent(value)}`,
        { method: 'GET', headers: {'X-CSRF-TOKEN': document.querySelector('input[name=_csrf]').value} });
        if (!res.ok) {
            console.error(`Search failed: ${res.status} ${res.statusText}`);
            return;
        }
        const data = await res.json();
        if (!Array.isArray(data)) {
            console.error("Unexpected payload:", data);
            return;
        }
        renderAssets(data);
    } catch (err) {
        console.error("Fetch error:", err);
    }
}