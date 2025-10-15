/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao.jsr317;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import javax.persistence.EntityManager;
import javax.persistence.Persistence;
import javax.persistence.Query;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.Entity;

/**
 *
 * @author Funasse Zuca
 */
public abstract class EntityDAOImpl <T extends Entity, PK extends Serializable> implements EntityDAO <T,PK>{
    
    private Class<T> clazz;
    
    private java.util.logging.Logger log;
    
    private EntityManager em;

    public EntityDAOImpl() {
    }

    
    
    public EntityDAOImpl(final Class<T> clazz) {
        this.clazz= clazz;
        log = java.util.logging.Logger.getLogger(this.clazz.getCanonicalName());
        
        em=Persistence.createEntityManagerFactory("trainee25xxFunasseZuca-PU")
                .createEntityManager();
        log.log(Level.INFO,"Loading class[{0}] with PersistenceUnitIsOpen[{1}]",
                new Object[] {
                            clazz.getCanonicalName(),
                    em.getEntityManagerFactory().isOpen()
                                    
                          });
    }
    
    @Override
    public void create(T t) {
       em.persist(t);
       //return null;
    }

    @Override
    public T read(PK id) {
 
       return (T)em.find(this.clazz, id);
    }

    @Override
    public void update(T newT) {
        em.merge(newT);
       
    }

    @Override
    public void delete(PK id) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        
    }

    @Override
    public List<T> list(String nativeQuery, Class<T> clazz) {
        // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        Query q = em.createNativeQuery(nativeQuery, clazz);
        
        return q.getResultList();
    }
    
    


}
