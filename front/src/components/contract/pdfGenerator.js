import { PDFDocument, rgb, StandardFonts } from 'pdf-lib';
import OptionService from "./service/OptionService";

export const generateContractPdf = async (formData) => {
    const pdfDoc = await PDFDocument.create();
    const page = pdfDoc.addPage([595, 842]); // A4
    const { width, height } = page.getSize();
    const margin = 50;
    const lineHeight = 18;

    const font = await pdfDoc.embedFont(StandardFonts.Helvetica);
    const boldFont = await pdfDoc.embedFont(StandardFonts.HelveticaBold);

    let y = height - margin;

    const drawText = (text, x, y, options = {}) => {
        page.drawText(text, {
            x,
            y,
            size: options.size || 12,
            font: options.bold ? boldFont : font,
            color: options.color || rgb(0, 0, 0),
        });
    };

    const drawTitle = (text, y) => {
        drawText(text, margin, y, { bold: true, size: 16, color: rgb(0.1, 0.1, 0.7) });
    };

    const drawSubTitle = (text, y) => {
        drawText(text, margin, y, { bold: true, size: 13, color: rgb(0.2, 0.2, 0.9) });
    };

    const drawSeparator = (y) => {
        page.drawLine({
            start: { x: margin, y },
            end: { x: width - margin, y },
            thickness: 1,
            color: rgb(0.8, 0.8, 0.8),
        });
    };

    // ---------------- HEADER ----------------
    drawTitle("CONTRAT D’ASSURANCE", y); y -= lineHeight + 2;
    drawText(`Date de génération : ${new Date().toLocaleDateString()}`, margin, y); y -= 20;
    drawSeparator(y); y -= 25;

    // ---------------- INFOS CONTRAT ----------------
    drawSubTitle("Informations du contrat", y); y -= lineHeight;
    drawText(`Type de transport : ${formData.transportationType}`, margin + 10, y); y -= lineHeight;
    drawText(`Couverture sélectionnée : ${formData.coverageType}`, margin + 10, y); y -= lineHeight;
    drawText(`Franchise : ${formData.deductible} €`, margin + 10, y); y -= lineHeight;
    drawText(`Compensation carbone : ${formData.carbonOffsetting ? "Oui" : "Non"}`, margin + 10, y); y -= lineHeight;
    drawText(`Date de début : ${formData.startDate}`, margin + 10, y); y -= lineHeight;
    drawText(`Date de fin : ${formData.endDate}`, margin + 10, y); y -= 25;

    // ---------------- OPTIONS ----------------
    drawSubTitle("Options souscrites", y); y -= lineHeight;
    if (formData.options?.length > 0) {
        for (const optId of formData.options) {
            let option = await OptionService.getAvailableOptionById(optId);
            drawText(`• ${option.name}`, margin + 20, y); y -= lineHeight;
            drawText(option.description, margin + 30, y, { size: 10 }); y -= lineHeight;
        }
    } else {
        drawText("Aucune option souscrite", margin + 20, y); y -= lineHeight;
    }
    y -= 10;

    // ---------------- PERSONNES ASSURÉES ----------------
    if (formData.insuredPersons?.length > 0) {
        drawSubTitle("Personnes assurées", y); y -= lineHeight;
        formData.insuredPersons.forEach(p => {
            drawText(`• ${p.firstName} ${p.lastName}`, margin + 20, y); y -= lineHeight;
        });
        y -= 10;
    }

    // ---------------- INFOS VÉHICULE ----------------
    const vehicleInfo = [
        { label: "Marque", value: formData.vehicleBrand },
        { label: "Modèle", value: formData.vehicleModel },
        { label: "Année", value: formData.vehicleYear },
        { label: "KM/an", value: formData.drivenDistanceByYear },
        { label: "Années de conduite", value: formData.yearsOfDriving }
    ];

    if (vehicleInfo.some(i => i.value)) {
        drawSubTitle("Informations véhicule", y); y -= lineHeight;
        vehicleInfo.forEach(({ label, value }) => {
            if (value) {
                drawText(`${label} : ${value}`, margin + 10, y); y -= lineHeight;
            }
        });
        y -= 10;
    }

    // ---------------- INFOS VOL ----------------
    const flightInfo = [
        { label: "Départ", value: formData.airportDeparture },
        { label: "Arrivée", value: formData.airportArrival },
        { label: "Classe", value: formData.flightClass }
    ];

    if (flightInfo.some(i => i.value)) {
        drawSubTitle("Informations vol", y); y -= lineHeight;
        flightInfo.forEach(({ label, value }) => {
            if (value) {
                drawText(`${label} : ${value}`, margin + 10, y); y -= lineHeight;
            }
        });
        y -= 10;
    }

    // ---------------- EMPREINTE CO2 ----------------
    if (formData.vehicleSpecificCo2Amount !== undefined) {
        drawSubTitle("Empreinte carbone estimée", y); y -= lineHeight;
        drawText(`${formData.vehicleSpecificCo2Amount} kg CO2`, margin + 10, y); y -= 25;
    }

    // ---------------- SIGNATURE ----------------
    drawSubTitle("Signature du client", y); y -= 20;
    if (formData.signature) {
        const pngImageBytes = await fetch(formData.signature).then(res => res.arrayBuffer());
        const pngImage = await pdfDoc.embedPng(pngImageBytes);
        const pngDims = pngImage.scale(0.6);
        page.drawImage(pngImage, {
            x: margin + 10,
            y: y - pngDims.height,
            width: pngDims.width,
            height: pngDims.height,
        });
        y -= pngDims.height + 10;
    } else {
        drawText("Non signée", margin + 10, y); y -= lineHeight;
    }

    // ---------------- EXPORT PDF ----------------
    const pdfBytes = await pdfDoc.save();
    const blob = new Blob([pdfBytes], { type: 'application/pdf' });
    const url = URL.createObjectURL(blob);
    window.open(url);
};