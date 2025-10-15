/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao.jsr317;

import java.io.Serializable;
import java.util.List;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.Entity;

/**
 *
 * @author Funasse Zuca
 */
public interface EntityDAO <T extends Entity, PK extends Serializable> {
    
    //CRUD
    
    //C
    public void create(final T t);
    
    //R
    public T read (final PK id);
    
    //U
    public void update (final T newT);
    
    //D
    public void delete (final PK id);
    
    List<T> list (String nativeQuery, Class <T> clazz);
}
