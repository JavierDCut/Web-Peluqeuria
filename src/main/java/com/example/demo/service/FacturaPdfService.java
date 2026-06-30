package com.example.demo.service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.example.demo.model.DetallePedido;
import com.example.demo.model.Pedido;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

@Service
public class FacturaPdfService {

    public byte[] generarFactura(Pedido pedido, List<DetallePedido> detalles) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        Document documento = new Document(PageSize.A4, 40, 40, 40, 40);

        try {
            PdfWriter.getInstance(documento, baos);
            documento.open();

            Color verde = new Color(0, 200, 83);
            Color negro = Color.BLACK;
            Color grisClaro = new Color(240, 240, 240);

            Font titulo = new Font(Font.HELVETICA, 24, Font.BOLD, negro);
            Font subtitulo = new Font(Font.HELVETICA, 13, Font.BOLD, verde);
            Font normal = new Font(Font.HELVETICA, 11, Font.NORMAL, negro);
            Font negrita = new Font(Font.HELVETICA, 11, Font.BOLD, negro);
            Font blanco = new Font(Font.HELVETICA, 11, Font.BOLD, Color.WHITE);

            // LOGO SI EXISTE
            try {
                ClassPathResource logoResource = new ClassPathResource("static/img/logo.png");

                if (logoResource.exists()) {
                    Image logo = Image.getInstance(logoResource.getInputStream().readAllBytes());
                    logo.scaleToFit(100, 100);
                    logo.setAlignment(Image.ALIGN_CENTER);
                    documento.add(logo);
                }
            } catch (Exception e) {
                // Si no existe el logo, sigue generando la factura
            }

            Paragraph nombreEmpresa = new Paragraph("ELITE BARBER", titulo);
            nombreEmpresa.setAlignment(Element.ALIGN_CENTER);
            documento.add(nombreEmpresa);

            Paragraph descripcion = new Paragraph("Barbería & Tienda Online", subtitulo);
            descripcion.setAlignment(Element.ALIGN_CENTER);
            documento.add(descripcion);

            documento.add(new Paragraph(" "));

            // DATOS EMPRESA
            PdfPTable empresa = new PdfPTable(1);
            empresa.setWidthPercentage(100);

            PdfPCell celdaEmpresa = new PdfPCell();
            celdaEmpresa.setBackgroundColor(negro);
            celdaEmpresa.setPadding(12);
            celdaEmpresa.setBorder(Rectangle.NO_BORDER);
            celdaEmpresa.addElement(new Paragraph("Valencia · Tel: 612 345 678 · Email: elitebarber@gmail.com", blanco));
            empresa.addCell(celdaEmpresa);

            documento.add(empresa);

            documento.add(new Paragraph(" "));

            // DATOS FACTURA
            PdfPTable datosFactura = new PdfPTable(2);
            datosFactura.setWidthPercentage(100);
            datosFactura.setWidths(new float[]{1, 1});

            String numeroFactura = "2026-" + String.format("%06d", pedido.getId());

            PdfPCell celdaFactura = new PdfPCell();
            celdaFactura.setPadding(10);
            celdaFactura.addElement(new Paragraph("FACTURA Nº: " + numeroFactura, negrita));
            celdaFactura.addElement(new Paragraph("Pedido Nº: " + pedido.getId(), normal));

            if (pedido.getFecha() != null) {
                celdaFactura.addElement(new Paragraph(
                        "Fecha: " + pedido.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                        normal
                ));
            }

            celdaFactura.addElement(new Paragraph("Estado: " + pedido.getEstado(), normal));
            celdaFactura.setBorderColor(verde);

            PdfPCell celdaCliente = new PdfPCell();
            celdaCliente.setPadding(10);
            celdaCliente.addElement(new Paragraph("CLIENTE", negrita));
            celdaCliente.addElement(new Paragraph("Nombre: " + pedido.getUsuario().getNombreCompleto(), normal));
            celdaCliente.addElement(new Paragraph("Email: " + pedido.getUsuario().getEmail(), normal));
            celdaCliente.addElement(new Paragraph("Dirección: " + pedido.getDireccionEnvio(), normal));
            celdaCliente.addElement(new Paragraph("Código Postal: " + pedido.getCodigoPostal(), normal));
            celdaCliente.addElement(new Paragraph("Teléfono: " + pedido.getTelefono(), normal));
            celdaCliente.addElement(new Paragraph("Forma de pago: " + pedido.getFormaPago(), normal));
            celdaCliente.setBorderColor(verde);

            datosFactura.addCell(celdaFactura);
            datosFactura.addCell(celdaCliente);

            documento.add(datosFactura);

            documento.add(new Paragraph(" "));

            // TABLA PRODUCTOS
            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(100);
            tabla.setWidths(new float[]{4, 1, 1.5f, 1.5f});

            agregarCabecera(tabla, "Producto", blanco, negro);
            agregarCabecera(tabla, "Cantidad", blanco, negro);
            agregarCabecera(tabla, "Precio", blanco, negro);
            agregarCabecera(tabla, "Subtotal", blanco, negro);

            for (DetallePedido detalle : detalles) {

                double subtotal = detalle.getCantidad() * detalle.getPrecioUnitario();

                agregarCelda(tabla, detalle.getProducto().getNombre(), normal, grisClaro);
                agregarCelda(tabla, String.valueOf(detalle.getCantidad()), normal, grisClaro);
                agregarCelda(tabla, String.format("%.2f €", detalle.getPrecioUnitario()), normal, grisClaro);
                agregarCelda(tabla, String.format("%.2f €", subtotal), normal, grisClaro);
            }

            documento.add(tabla);

            documento.add(new Paragraph(" "));

            // TOTALES
            double total = pedido.getTotal();
            double base = total / 1.21;
            double iva = total - base;

            PdfPTable totales = new PdfPTable(2);
            totales.setWidthPercentage(45);
            totales.setHorizontalAlignment(Element.ALIGN_RIGHT);
            totales.setWidths(new float[]{2, 1});

            agregarTotal(totales, "Base imponible", String.format("%.2f €", base), normal);
            agregarTotal(totales, "IVA 21%", String.format("%.2f €", iva), normal);
            agregarTotal(totales, "TOTAL", String.format("%.2f €", total), negrita);

            documento.add(totales);

            documento.add(new Paragraph(" "));

            Paragraph gracias = new Paragraph("Gracias por confiar en ELITE BARBER.", subtitulo);
            gracias.setAlignment(Element.ALIGN_CENTER);
            documento.add(gracias);

            Paragraph aviso = new Paragraph("Esta factura ha sido generada automáticamente.", normal);
            aviso.setAlignment(Element.ALIGN_CENTER);
            documento.add(aviso);

            documento.close();

        } catch (Exception e) {
            throw new RuntimeException("Error al generar la factura PDF", e);
        }

        return baos.toByteArray();
    }

    private void agregarCabecera(PdfPTable tabla, String texto, Font fuente, Color fondo) {
        PdfPCell celda = new PdfPCell(new Phrase(texto, fuente));
        celda.setBackgroundColor(fondo);
        celda.setPadding(10);
        celda.setHorizontalAlignment(Element.ALIGN_CENTER);
        tabla.addCell(celda);
    }

    private void agregarCelda(PdfPTable tabla, String texto, Font fuente, Color fondo) {
        PdfPCell celda = new PdfPCell(new Phrase(texto, fuente));
        celda.setBackgroundColor(fondo);
        celda.setPadding(9);
        celda.setHorizontalAlignment(Element.ALIGN_CENTER);
        tabla.addCell(celda);
    }

    private void agregarTotal(PdfPTable tabla, String concepto, String importe, Font fuente) {
        PdfPCell celdaConcepto = new PdfPCell(new Phrase(concepto, fuente));
        celdaConcepto.setPadding(8);
        celdaConcepto.setBorder(Rectangle.NO_BORDER);

        PdfPCell celdaImporte = new PdfPCell(new Phrase(importe, fuente));
        celdaImporte.setPadding(8);
        celdaImporte.setHorizontalAlignment(Element.ALIGN_RIGHT);
        celdaImporte.setBorder(Rectangle.NO_BORDER);

        tabla.addCell(celdaConcepto);
        tabla.addCell(celdaImporte);
    }
}