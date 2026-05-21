/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import database.connector;
import java.sql.Connection;
/**
 *
 * @author lenovo
 */
public abstract class BaseDAO {
    protected Connection getConnection() {
        return connector.getConnection();
    }
}
