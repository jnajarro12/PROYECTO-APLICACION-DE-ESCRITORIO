/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mi_proyecto_bs;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.File;

import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JTable;
import javax.swing.table.TableModel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author JordyN
 */
public class Cproducto {
    //metodo para mostrar producto
    public void mostrarProducto(JTable paramTablaProducto){
        Conexion objetoconexion = new Conexion();
        
        DefaultTableModel modelo = new DefaultTableModel();
        String sql="";
        modelo.addColumn("Id_Producto");
        modelo.addColumn("Nombre");
        modelo.addColumn("Categoria");
        modelo.addColumn("Talla");
        modelo.addColumn("Color");
        modelo.addColumn("Precio Q.");
        modelo.addColumn("Stock");
        
        paramTablaProducto.setModel(modelo);
        
        sql="select * from Producto;";
        
        String[] datos = new String[7];
        
        Statement st;
        
        try{
            st=objetoconexion.establecerCn().createStatement();
            ResultSet rs= st.executeQuery(sql);
            
            while(rs.next()){
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                datos[6] = rs.getString(7);
                
                modelo.addRow(datos);
            }
            
            paramTablaProducto.setModel(modelo);
            
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "No se mostraron los datos, Error: "+e.toString());
        }
    }//fin mostrar producto
    
    public void selecionarProducto(JTable paramTablaProducto, JTextField paramId_producto,  JTextField paramNombre,  JTextField paramCategoria,  JTextField paramTalla,  JTextField paramColor,  JTextField paramPrecio,  JTextField paramStock){
        
        try{
            int fila = paramTablaProducto.getSelectedRow();
            
            if(fila >=0){
                paramId_producto.setText(paramTablaProducto.getValueAt(fila, 0).toString());
                paramNombre.setText(paramTablaProducto.getValueAt(fila, 1).toString());
                paramCategoria.setText(paramTablaProducto.getValueAt(fila, 2).toString());
                paramTalla.setText(paramTablaProducto.getValueAt(fila, 3).toString());
                paramColor.setText(paramTablaProducto.getValueAt(fila, 4).toString());
                paramPrecio.setText(paramTablaProducto.getValueAt(fila, 5).toString());
                paramStock.setText(paramTablaProducto.getValueAt(fila, 6).toString());
                
            }else{
                JOptionPane.showMessageDialog(null, "No se seleccionaron los datos");
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error de seleccion, Error: "+e.toString());
        }
    }//fin selecionar producto 
    
    public void guardarProducto(JTextField paramNombre,  JTextField paramCategoria,  JTextField paramTalla,  JTextField paramColor,  JTextField paramPrecio,  JTextField paramStock){
        Conexion objetoconexion = new Conexion();
        String consulta = "insert into Producto (nombre,categoria,talla,color,precio,Stock) values (?,?,?,?,?,?);";
        
        try{
            CallableStatement cs = objetoconexion.establecerCn().prepareCall(consulta);
            
            cs.setString(1, paramNombre.getText());
            cs.setString(2, paramCategoria.getText());
            cs.setString(3, paramTalla.getText());
            cs.setString(4, paramColor.getText());
            BigDecimal precio = new BigDecimal(paramPrecio.getText());
            cs.setBigDecimal(5, precio);
            cs.setInt(6, Integer.parseInt(paramStock.getText()));
            cs.execute();
            JOptionPane.showMessageDialog(null, "Producto guardado correctamente");
            
            //limpiar los campos de texto
            paramNombre.setText("");
            paramCategoria.setText("");
            paramTalla.setText("");
            paramColor.setText("");
            paramPrecio.setText("");
            paramStock.setText("");

        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error de insercion, Error: "+e.toString());
        }
            
    }
    
    public void modificarProducto(JTextField paramId_producto,JTextField paramNombre,  JTextField paramCategoria,  JTextField paramTalla,  JTextField paramColor,  JTextField paramPrecio,  JTextField paramStock){
        Conexion objetoconexion = new Conexion();
        String consulta = "UPDATE  Producto SET Producto.nombre =?, Producto.categoria = ?, Producto.talla = ?, Producto.color = ?, Producto.precio = ?, Producto.Stock = ? WHERE Producto.id_producto = ?;";
        
        try{
            CallableStatement cs = objetoconexion.establecerCn().prepareCall(consulta);
            
            cs.setString(1, paramNombre.getText());
            cs.setString(2, paramCategoria.getText());
            cs.setString(3, paramTalla.getText());
            cs.setString(4, paramColor.getText());
            BigDecimal precio = new BigDecimal(paramPrecio.getText());
            cs.setBigDecimal(5, precio);
            cs.setInt(6, Integer.parseInt(paramStock.getText()));
            cs.setInt(7, Integer.parseInt(paramId_producto.getText()));
            cs.execute();
            JOptionPane.showMessageDialog(null, "Producto modificado correctamente");
            
            //limpiar los campos de texto
            paramId_producto.setText("");
            paramNombre.setText("");
            paramCategoria.setText("");
            paramTalla.setText("");
            paramColor.setText("");
            paramPrecio.setText("");
            paramStock.setText("");

            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error de modificacion, Error: "+e.toString());
        }
        
    }//fin modificar producto
    
    public void eliminarProducto(JTextField paramId_producto,JTextField paramNombre,  JTextField paramCategoria,  JTextField paramTalla,  JTextField paramColor,  JTextField paramPrecio,  JTextField paramStock){
        Conexion objetoconexion = new Conexion();
        String consulta = "DELETE FROM Producto  WHERE Producto.id_producto = ?;";
        
        try{
            CallableStatement cs = objetoconexion.establecerCn().prepareCall(consulta);
            
            cs.setInt(1, Integer.parseInt(paramId_producto.getText()));
            cs.execute();
            JOptionPane.showMessageDialog(null, "Producto eliminado correctamente");
            
            paramId_producto.setText("");
            paramNombre.setText("");
            paramCategoria.setText("");
            paramTalla.setText("");
            paramColor.setText("");
            paramPrecio.setText("");
            paramStock.setText("");

            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error de eliminacion, Error: "+e.toString());
        }
        
    
    }//fin eliminar producto
    
    public void generarPDF(JTable tabla) {
    Document document = new Document();
    try {
        // Ruta en Descargas
        String ruta = System.getProperty("user.home") + "/Downloads/DetalleProductos.pdf";
        PdfWriter.getInstance(document, new FileOutputStream(ruta));
        document.open();

        Image logo = Image.getInstance("C:\\Users\\JordyN\\Documents\\logo.png");
        logo.scaleToFit(120, 120);

        PdfPTable headerTable = new PdfPTable(2);
        headerTable.setWidthPercentage(100);
        headerTable.setWidths(new int[]{1, 3}); 

        PdfPCell logoCell = new PdfPCell(logo, false);
        logoCell.setBorder(PdfPCell.NO_BORDER);
        logoCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        headerTable.addCell(logoCell);

        Paragraph empresa = new Paragraph(
                "TIENDA DE ROPA PRO-25\n" +
                "Dirección: 5a Avenida 10-50 Zona 1, Ciudad de Guatemala\n" +
                "Tel: 1234-5678 | NIT: 1234567-8 | Correo: contacto@pro25.com",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK)
        );
        empresa.setAlignment(Element.ALIGN_CENTER);

        PdfPCell textCell = new PdfPCell(empresa);
        textCell.setBorder(PdfPCell.NO_BORDER);
        textCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        headerTable.addCell(textCell);

        document.add(headerTable);
        document.add(new Paragraph(" ")); 

        Paragraph tituloTabla = new Paragraph(
                "DETALLES DE LOS PRODUCTOS",
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.BLACK)
        );
        tituloTabla.setAlignment(Element.ALIGN_CENTER);
        tituloTabla.setSpacingAfter(10);
        document.add(tituloTabla);

        PdfPTable pdfTable = new PdfPTable(tabla.getColumnCount());
        pdfTable.setWidthPercentage(100);
        pdfTable.setSpacingBefore(10f);
        pdfTable.setSpacingAfter(10f);

        for (int i = 0; i < tabla.getColumnCount(); i++) {
            PdfPCell cell = new PdfPCell(new Phrase(tabla.getColumnName(i)));
            cell.setBackgroundColor(BaseColor.YELLOW);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            pdfTable.addCell(cell);
        }

        TableModel model = tabla.getModel();
        double totalPrecio = 0;
        int totalStock = 0;

        for (int rows = 0; rows < model.getRowCount(); rows++) {
            for (int cols = 0; cols < model.getColumnCount(); cols++) {
                pdfTable.addCell(model.getValueAt(rows, cols).toString());
            }
            totalPrecio += Double.parseDouble(model.getValueAt(rows, 5).toString());
            totalStock += Integer.parseInt(model.getValueAt(rows, 6).toString());
        }

        document.add(pdfTable);

        //calculo de totales
        Paragraph totales = new Paragraph(
                "Total Precio: Q." + totalPrecio + "   |   Total Stock: " + totalStock,
                FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK)
        );
        totales.setAlignment(Element.ALIGN_RIGHT);
        document.add(totales);

        document.close();

        // Abrir automáticamente el PDF
        File archivo = new File(ruta);
        if (archivo.exists() && java.awt.Desktop.isDesktopSupported()) {
            java.awt.Desktop.getDesktop().open(archivo);
        }

        JOptionPane.showMessageDialog(null, "Detalle generado con exito");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al generar PDF: " + e.getMessage());
    }
}

    
}
