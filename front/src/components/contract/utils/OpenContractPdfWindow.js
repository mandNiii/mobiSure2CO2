import { jsPDF } from "jspdf";
import html2canvas from "html2canvas";

export function openContractPdfWindow(formData) {

    const pdfWindow = window.open('', '_blank');
    if (!pdfWindow) {
        alert("Impossible d'ouvrir la fenêtre PDF. Vérifiez que les pop-ups ne sont pas bloqués.");
        return;
    }

    pdfWindow.document.write(`
    <!DOCTYPE html>
    <html>
      <head>
        <title>Contrat d'assurance</title>
      </head>
      <body>
        <div id="pdf-content">
          <h1>Contrat d'Assurance</h1>
          <p>Nom : ${formData.name}</p>
          <p>Prénom : ${formData.firstName}</p>
          <p>Type de contrat : ${formData.contractType}</p>
          <p>Date de début : ${formData.startDate}</p>
          <p>Date de fin : ${formData.endDate}</p>
        </div>
        <button onclick="exportPDF()">Télécharger le PDF</button>
      </body>
    </html>
  `);

    pdfWindow.exportPDF = async () => {
        const input = pdfWindow.document.getElementById("pdf-content");
        const canvas = await html2canvas(input);
        const imgData = canvas.toDataURL("image/png");

        const pdf = new jsPDF();
        pdf.addImage(imgData, "PNG", 10, 10);
        pdf.save("contrat_assurance.pdf");
    };
}