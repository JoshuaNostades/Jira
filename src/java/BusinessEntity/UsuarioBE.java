/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusinessEntity;

import java.util.Date;

/**
 *
 * @author SOPORTE
 */
public class UsuarioBE {
    
    
    public String user_id;
    public String user_name;
    public String user_lastname;
    public String user_address;
    public String user_dni;
    public java.util.Date user_birthdate;
    public String user_phone;
    public String user_email;
    public String user_nickname;
    public String user_lastemail;
    public String user_password;
    public String user_idrol;        
    public String user_state;     
    public java.util.Date user_dateStart;    
    public String role_name;      

    public UsuarioBE(String user_id, String user_name, String user_lastname, String user_address, String user_dni, Date user_birthdate, String user_phone, String user_email, String user_nickname, String user_lastemail, String user_password, String user_idrol, String user_state, Date user_dateStart, String role_name) {
        this.user_id = user_id;
        this.user_name = user_name;
        this.user_lastname = user_lastname;
        this.user_address = user_address;
        this.user_dni = user_dni;
        this.user_birthdate = user_birthdate;
        this.user_phone = user_phone;
        this.user_email = user_email;
        this.user_nickname = user_nickname;
        this.user_lastemail = user_lastemail;
        this.user_password = user_password;
        this.user_idrol = user_idrol;
        this.user_state = user_state;
        this.user_dateStart = user_dateStart;
        this.role_name = role_name;
    }

    public UsuarioBE() {
    }
    
    

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }

    public String getUser_lastname() {
        return user_lastname;
    }

    public void setUser_lastname(String user_lastname) {
        this.user_lastname = user_lastname;
    }

    public String getUser_address() {
        return user_address;
    }

    public void setUser_address(String user_address) {
        this.user_address = user_address;
    }

    public String getUser_dni() {
        return user_dni;
    }

    public void setUser_dni(String user_dni) {
        this.user_dni = user_dni;
    }

    public Date getUser_birthdate() {
        return user_birthdate;
    }

    public void setUser_birthdate(Date user_birthdate) {
        this.user_birthdate = user_birthdate;
    }

    public String getUser_phone() {
        return user_phone;
    }

    public void setUser_phone(String user_phone) {
        this.user_phone = user_phone;
    }

    public String getUser_email() {
        return user_email;
    }

    public void setUser_email(String user_email) {
        this.user_email = user_email;
    }

    public String getUser_nickname() {
        return user_nickname;
    }

    public void setUser_nickname(String user_nickname) {
        this.user_nickname = user_nickname;
    }

    public String getUser_lastemail() {
        return user_lastemail;
    }

    public void setUser_lastemail(String user_lastemail) {
        this.user_lastemail = user_lastemail;
    }

    public String getUser_password() {
        return user_password;
    }

    public void setUser_password(String user_password) {
        this.user_password = user_password;
    }

    public String getUser_idrol() {
        return user_idrol;
    }

    public void setUser_idrol(String user_idrol) {
        this.user_idrol = user_idrol;
    }

    public String getUser_state() {
        return user_state;
    }

    public void setUser_state(String user_state) {
        this.user_state = user_state;
    }

    public Date getUser_dateStart() {
        return user_dateStart;
    }

    public void setUser_dateStart(Date user_dateStart) {
        this.user_dateStart = user_dateStart;
    }

    public String getRole_name() {
        return role_name;
    }

    public void setRole_name(String role_name) {
        this.role_name = role_name;
    }

    
    
    
    
}
