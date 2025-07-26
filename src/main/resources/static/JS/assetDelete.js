
let token;
let header;

document.addEventListener('DOMContentLoaded', () => {

    document.querySelector("#deleteAsset")
        .addEventListener("click", async function(e) {
            e.preventDefault();

            this.classList.add("disabled");

            try {
                const assetId = this.getAttribute("data-asset-id");

                const confirmed = await confirmDelete(assetId);
                if (!confirmed) {
                    this.classList.remove("disabled");
                    return;
                }
                await deleteAsset(assetId);
            } catch (error) {
                console.error("Error deleting asset: ", error);
                alert('Error deleting asset');
            } finally {this.classList.remove("disabled"); }
    });

    token = document.querySelector('meta[name="_csrf"]').getAttribute('content');
    header = document.querySelector('meta[name="_csrf_header"]').getAttribute('content');

    console.log('Using CSRF header: ', header, 'token: ', token);
});

async function confirmDelete(assetId) {
    if (confirm("Are you sure you want to delete this Asset?")) {
        await deleteAsset(assetId);
    }
}
async function deleteAsset(assetId) {
    const deleteRes = await deleteMapping(`/api/assets?assetId=${assetId}`);
    if (!deleteRes.ok) throw new Error('Asset deletion failed!');

    alert('Asset deleted successfully!');
    setTimeout(() => {
        window.location.href = "/assets";
    }, 5000);

}
async function deleteMapping(url) {
    return fetch(url, {
        method: 'DELETE',
        credentials: 'same-origin',
        headers: {
            'Content-Type': 'application/json',
            [header]: token
        }
    });
}