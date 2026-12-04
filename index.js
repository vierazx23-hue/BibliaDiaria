const { exec } = require('child_process');

const versiculos = [
  {
    texto: "Todo lo puedo en Cristo que me fortalece.",
    referencia: "Filipenses 4:13"
  },
  {
    texto: "El Señor es mi pastor; nada me faltará.",
    referencia: "Salmos 23:1"
  },
  {
    texto: "Confía en el Señor con todo tu corazón.",
    referencia: "Proverbios 3:5"
  },
  {
    texto: "Dios es nuestro amparo y fortaleza.",
    referencia: "Salmos 46:1"
  },
  {
    texto: "El amor es paciente, es bondadoso.",
    referencia: "1 Corintios 13:4"
  },
  {
    texto: "No temas, porque yo estoy contigo.",
    referencia: "Isaías 41:10"
  },
  {
    texto: "El Señor te bendiga y te guarde.",
    referencia: "Números 6:24"
  }
];

let usados = [];

function enviarVersiculo() {
  if (usados.length === versiculos.length) {
    usados = [];
  }

  let disponibles = versiculos
    .map((v, i) => i)
    .filter(i => !usados.includes(i));

  let indice = disponibles[
    Math.floor(Math.random() * disponibles.length)
  ];

  usados.push(indice);

  const v = versiculos[indice];

  const comando =
    `termux-notification --title "📖 Biblia Diaria" ` +
    `--content "${v.texto} - ${v.referencia}"`;

  exec(comando);

  console.log(`Versículo enviado: ${v.referencia}`);
}

console.log("📖 BIBLIA DIARIA INICIADA");
console.log("Nuevo versículo cada 3 horas.");

enviarVersiculo();

setInterval(enviarVersiculo, 3 * 60 * 60 * 1000);0
