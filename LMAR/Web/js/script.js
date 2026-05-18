/* Fecha */
setInterval(() => {
    document.getElementById("fecha").innerHTML = new Date().toLocaleDateString();
}, 1000);

/* Hora */
setInterval(() => {
    document.getElementById("hora").innerHTML = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
}, 1000);


/* Generar XML */
const formulario = document.querySelector("form");

formulario.addEventListener("submit", function (crear) {

    const gaia = document.getElementById("fgaia").value;
    const nan = document.getElementById("fnan").value;
    const mezua = document.getElementById("fmezua").value;

    const xml = `<?xml version="1.0" encoding="UTF-8"?>
        <Reserva>
            <Gaia>${gaia}</Gaia>
            <NAN>${nan}</NAN>
            <Mezua>${mezua}</Mezua>
        </Reserva>`;

    const blob = new Blob([xml], { type: "application/xml" });

    const url = URL.createObjectURL(blob);

    const enlace = document.createElement("a");
    enlace.href = url;
    enlace.download = "Reserva.xml";

    enlace.click();

    URL.revokeObjectURL(url);
});

/* Cargar XML */
function loadDoc(e) {
    const file = e.target.files[0];

    if (!file) {
        throw new Error('You need to choose an XML file first');
        alert('You need to choose an XML file first');
    }

    readDoc(file).then(parseDoc).then(showDocInTable).catch(onError);
}

function readDoc(file) {
    const reader = new FileReader();

    return new Promise((ok) => { /* Una promesa es un objeto que representa el resultado futuro de una tarea desde antes de terminarla */
        reader.readAsText(file);
        reader.onload = function () {
            ok(reader.result);
        };
    });
}

function parseDoc(rawXML) {
    const parser = new DOMParser();
    const xml = parser.parseFromString(rawXML, 'text/html');
    return xml;
}

function showDocInTable(xml) {
    const table = document.querySelector('table > tbody');
    const datasource = xml.querySelector('opciones');
    const opciones = datasource.querySelectorAll('opcion');

    table.innerHTML = '';

    Array.from(opciones).map((opcion) => {
        const tr = document.createElement('tr');
        const gaia = tagToData(opcion.querySelector('gaia'));
        const tramBs = tagToData(opcion.querySelector('trambs'));

        tr.append(gaia, tramBs);
        table.appendChild(tr);
    });
}

function tagToData(tag) {
    const td = document.createElement('td');
    td.textContent = tag.textContent;
    return td;
}

function onError(reason) {
    console.error(reason);
}

/* Modo oscuro */
document.getElementById('mode').addEventListener('click', () => {
    document.body.classList.toggle('dark-mode');
});