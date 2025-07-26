//form-handler for createAsset.html

let token;
let header;

document.addEventListener('DOMContentLoaded', () => {

    document
        .querySelectorAll('#assetForm input[type="text"]')
        .forEach(input => {
            input.required   = true;
            input.maxLength  = 25;
            input.pattern    = '^[a-zA-Z0-9\\s\\-_]+$';
        });

    document
        .getElementById("assetForm")
        .addEventListener('submit', handleAssetSubmit);

    token = document.querySelector('meta[name="_csrf"]').getAttribute('content');
    header = document.querySelector('meta[name="_csrf_header"]').getAttribute('content');

    console.log('Using CSRF header: ', header, 'token: ', token);
});

async function handleAssetSubmit(event) {
    event.preventDefault();
    const form = event.target;

    const assetPayload = {
        assetId: form.assetId.value.trim(),
        assetName: form.assetName.value.trim(),
        serialNumber: form.serialNumber.value.trim(),
        comments: form.comments.value,

        group: {
            siteName: form.siteName.value.trim(),
            state: form.state.value,
            phase: form.phase.value.trim()
        },
        detail: {
            function: form.function.value.trim(),
            purpose: form.purpose.value.trim(),
            mbsePart: form.mbsePart.value.trim(),
            componentId: form.componentId.value.trim()
        },
        location: {
            rack: form.rack.value.trim(),
            rackU: parseInt(form.rackU.value, 10),
            rackFace: form.rackFace.value.trim(),
            rackUSlot: form.rackUSlot.value.trim(),
            flipped: form.flipped.checked
        }
    };

    try {
        const createRes = await postJson('/api/assets', assetPayload);
        if (!createRes.ok) throw new Error('Asset creation failed!');

        alert('Asset created/updated successfully!');
        window.location.href = "/assets";
    } catch (err) {
    console.error(err);
    alert(err.message);
    }
}
async function postJson(url, body) {
    return fetch(url, {
        method: 'POST',
        credentials: 'same-origin',
        headers: {
            'Content-Type': 'application/json',
            [header]: token
        },
        body: JSON.stringify(body)
    });
}



            /*const response = await fetch(url, {//post to /api/assets = create
                method: 'POST',
                credentials: 'include',
                headers: {
                    'Content-Type': 'application/json',
                    [header]: token
                },
                body: JSON.stringify(assetPayload) //convert to JSON string
            });
            return response;
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Error checking asset.');

    }
    if (response.ok) {
        const data = await response.json();
        groupsPayload.groupId = data.get("groupId");
        detailPayload.detailId = data.get("detailId");
        locationPayload.locationId = data.get("locationId");

        assetPayload.group = groupsPayload;
        assetPayload.detail = detailPayload;
        assetPayload.location = locationPayload;

        try {
            const res = await fetch('/api/assets', {
                method: 'POST',
                credentials: 'include',
                headers: {
                    'Content-Type': 'application/json',
                    [header]: token
                },
                body: JSON.stringify(assetPayload)
            });
            if (res.ok) {
                alert('Asset created successfully!');
                form.reset();
            } else {
                alert('Error creating asset.');
            }
        } catch (error) {
            console.error('Error: ', error);
            alert('Error with creating asset API');
        }
    }
});*/





















