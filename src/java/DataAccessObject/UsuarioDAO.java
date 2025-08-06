/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataAccessObject;

import BusinessEntity.RolBE;
import java.sql.*;
import BusinessEntity.UsuarioBE;

/**
 *
 * @author SOPORTE
 */
public class UsuarioDAO extends ConexionMySQL {

    UsuarioBE user = null;
    

    public UsuarioBE login(String nicknameOrEmail, String password) {

        String sql = "SELECT u.user_idrol, r.role_name FROM t_user u"
                + " INNER JOIN t_role r ON u.user_idrol=r.role_id"
                + " WHERE user_email = ?"
                + " AND user_password = ?";

        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setString(1, nicknameOrEmail);
            ps.setString(2, password); // se compara con nickname y con email

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new UsuarioBE();

                user.user_idrol = rs.getString("user_idrol");
                user.role_name = rs.getString("role_name");

                // completa otros campos si deseas
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

}
