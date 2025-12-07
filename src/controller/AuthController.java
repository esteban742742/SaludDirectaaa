package controller;

import model.BaseDatos.UsuarioDB;
import model.entidades.Usuario;

import java.sql.SQLException;

/*La funcion de esta clase es gestionar la autenticacion de roles ya que vamos
* a generar distintos mediante un login, dando autorizacion y autenticacion a las
* credenciales que se den por entrada */
public class AuthController {

    private UsuarioDB userdb;


    public AuthController(UsuarioDB userdb) {
        this.userdb = userdb;
    }

    public Usuario login(String correo, String password) {
        //SE VA A MANEJAR CON SCANNER Y SOUT POR EL MOMENTO PERO DESPUES SE ARREGLA PARA GIU
        if (userdb.revisarCredenciales(correo, password)) {
            System.out.println("Ingreso correcto");
            return userdb.buscarPorCorreo(correo);
        } else {
            System.err.println("DATOS INCORRECTOS");
        }
        return null;
    }
}

