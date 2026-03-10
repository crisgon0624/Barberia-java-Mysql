/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;
   import conexion.Conexion;
   import modelo.Cliente;
   import modelo.ClienteDao;

public class Principal {
    public static void main(String[] args) {
       Conexion.getConnection();
       
       Cliente cliente = new Cliente("Carlos Lopez", "310556677", "carlos@gmail.com");
       
       ClienteDao dao = new ClienteDao();
       dao.agregarCliente(cliente);
       dao.actualizarCliente(1, "Juan Perez","3127041098", "Juan@gmail.com");
       dao.actualizarCliente(2, "Carlos laso","3127573543","Carlo@gmail.com");
       dao.actualizarCliente(3, "Anders zalazar", "3124567645","Andre@gmail.com");
       dao.actualizarCliente(4, "Alberto Catro","3127041045","Alberto@gmail.com");
      
       dao.listarClientes();
      
       dao.eliminarCliente(3);
       
    }
}




