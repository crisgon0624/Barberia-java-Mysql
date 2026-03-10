package modelo;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDao {
    // INSERTAR CLIENTE
    public void agregarCliente(Cliente cliente) {
        String sql = "INSERT INTO cliente (nombre, telefono, correo)VALUES (?,?,?)";
        
        try (Connection con = Conexion.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getCorreo());
            
            ps.executeUpdate();
            System.out.println("Cliente agregado correctamente");
            
        } catch (SQLException e) {
            System.out.println("errror al agregar cliente:" + e.getMessage());
        }
    }


public void listarClientes() {
    
    String sql = "SELECT * FROM Cliente";
    
    try {
        
        Connection con = Conexion.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()){
            
            int id = rs.getInt("id");
            String nombre = rs.getString("nombre");
             String telefono = rs.getString("telefono");
              String correo = rs.getString("correo");
              
              System.out.println(id + " - " + nombre + " - " + telefono + " - " + correo);
        
        }
                   
    } catch (SQLException e) {
        
        System.out.println("Error al listar clientes: " + e.getMessage());
        
    }
    
}

  public void actualizarCliente(int id, String nombre, String Telefono, String correo) {
    
       String sql = "UPDATE cliente SET nombre = ?, telefono = ?, correo = ? WHERE id = ?";
      
      try (Connection con = Conexion.getConnection();
           PreparedStatement ps = con.prepareStatement(sql)) {
          
          ps.setString(1, nombre);
          ps.setString(2, Telefono);
          ps.setString(3, correo);
          ps.setInt(4, id);
          
          ps.executeUpdate();
          
          System.out.println("Cliente actualizado coreectamente");
          
      } catch (SQLException e) {
          
          System.out.println("Error al actualizar cliente: " + e.getMessage());
          
          
       }
    }
  
// ELIMINAR CLIENTE
  public void eliminarCliente(int id) {
      
      String sql = "DELETE FROM cliente WHERE id = ?";
      
      try (Connection con = Conexion.getConnection();
           PreparedStatement ps = con.prepareStatement(sql)) {
          
          ps.setInt(1, id);
          ps.executeUpdate();
          
          System.out.println("Cliente eliminado correctamente");
          
      } catch (SQLException e) {
          
          System.out.println("Error al eliminar cliente: " + e.getMessage());
          
      }
    }   
  }


