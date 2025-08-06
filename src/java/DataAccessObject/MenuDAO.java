/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataAccessObject;

import BusinessEntity.MenuDTO;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author SOPORTE
 */
public class MenuDAO extends ConexionMySQL {

    
    
    public List<MenuDTO> obtenerMenusPorRol(String rolId) {
    List<MenuDTO> todosLosMenus = new ArrayList<>();

    String sql = "SELECT m.* FROM t_menu m " +
                 "JOIN t_role_menu rm ON m.menu_id = rm.menu_id " +
                 "WHERE rm.role_id = ? AND m.menu_state = 'activo' " +
                 "ORDER BY m.menu_order";

    try (Connection conn = getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, rolId);
        ResultSet rs = ps.executeQuery();

        Map<String, MenuDTO> menuMap = new LinkedHashMap<>();

        while (rs.next()) {
            MenuDTO menu = new MenuDTO();
            menu.setMenuId(rs.getString("menu_id"));
            menu.setMenuName(rs.getString("menu_name"));
            menu.setMenuUrl(rs.getString("menu_url"));
            menu.setMenuIcon(rs.getString("menu_icon"));
            menu.setMenuOrder(rs.getInt("menu_order"));
            menu.setMenuParent(rs.getString("menu_parent"));
            menu.setMenuState(rs.getString("menu_state"));
            menu.setSubmenus(new ArrayList<>());
            menuMap.put(menu.getMenuId(), menu);
        }

        List<MenuDTO> menusRaiz = new ArrayList<>();

        for (MenuDTO menu : menuMap.values()) {
            if (menu.getMenuParent() == null) {
                menusRaiz.add(menu);
            } else {
                MenuDTO padre = menuMap.get(menu.getMenuParent());
                if (padre != null) {
                    padre.getSubmenus().add(menu);
                }
            }
        }

        return menusRaiz;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return Collections.emptyList();
}

}
