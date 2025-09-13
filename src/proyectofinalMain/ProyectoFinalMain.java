/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinalMain;
import Conexion.CreateConectionss;
import java.sql.SQLException;
//Librerias para manipular datos

import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class ProyectoFinalMain {
    public static void main(String[] args) throws SQLException{
        // TODO code application logic here
        CreateConectionss conexionPostgres = new CreateConectionss ();
        conexionPostgres.getConection();
        Connection con= conexionPostgres.getConection();
        try{
            Statement smt = con.createStatement();
String gry = "insert into public .cliente (nombre,apellido, limite_credito)"+ "values ('roger','Hernandez', 1000)";
        int filasInsertadas = smt.executeUpdate(gry);
        System.out.println("Total de registros insertados"+filasInsertadas);
        smt.close();
     }catch (SQLException e){
        e.getMessage();
      }
    }
}
  
   