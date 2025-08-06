/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusinessEntity;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author SOPORTE
 */
public class MenuDTO {
   
    private String menuId;
    private String menuName;
    private String menuUrl;
    private String menuIcon;
    private int menuOrder;
    private String menuParent; // puede ser null si es menú raíz
    private String menuState;
    
     private List<MenuDTO> submenus = new ArrayList<>();

    public MenuDTO() {
    }

    public MenuDTO(String menuId, String menuName, String menuUrl, String menuIcon, int menuOrder, String menuParent, String menuState) {
        this.menuId = menuId;
        this.menuName = menuName;
        this.menuUrl = menuUrl;
        this.menuIcon = menuIcon;
        this.menuOrder = menuOrder;
        this.menuParent = menuParent;
        this.menuState = menuState;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuUrl() {
        return menuUrl;
    }

    public void setMenuUrl(String menuUrl) {
        this.menuUrl = menuUrl;
    }

    public String getMenuIcon() {
        return menuIcon;
    }

    public void setMenuIcon(String menuIcon) {
        this.menuIcon = menuIcon;
    }

    public int getMenuOrder() {
        return menuOrder;
    }

    public void setMenuOrder(int menuOrder) {
        this.menuOrder = menuOrder;
    }

    public String getMenuParent() {
        return menuParent;
    }

    public void setMenuParent(String menuParent) {
        this.menuParent = menuParent;
    }

    public String getMenuState() {
        return menuState;
    }

    public void setMenuState(String menuState) {
        this.menuState = menuState;
    }

    public List<MenuDTO> getSubmenus() {
        return submenus;
    }

    public void setSubmenus(List<MenuDTO> submenus) {
        this.submenus = submenus;
    }

   
     
}
