/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mi_proyecto_bs;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author JordyN
 */
public class Conexion {
    Connection conectar = null;
    
    String usuario ="root";
    String contrasenia = "root" ;
    String bd = "producto";
    String ip = "localhost";
    String puerto = "1433";
    
    public Connection establecerCn (){
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            String cadena = "jdbc:sqlserver://"+ip+":"+puerto+";"+"databaseName="+bd+";"+"encrypt=true;trustServerCertificate=true";
            conectar = DriverManager.getConnection(cadena, usuario, contrasenia);
            
            //JOptionPane.showMessageDialog(null,"Conexion Exitosa");
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null,"Conexion Fallida");
        }
        return conectar;
    }
}
