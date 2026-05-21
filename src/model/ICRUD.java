/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;
import java.util.List;
/**
 *
 * @author lenovo
 */
public interface ICRUD<T> {
    boolean create(T obj);
    List<T> readAll();
    boolean update(T obj);
    boolean delete(int id);
}
