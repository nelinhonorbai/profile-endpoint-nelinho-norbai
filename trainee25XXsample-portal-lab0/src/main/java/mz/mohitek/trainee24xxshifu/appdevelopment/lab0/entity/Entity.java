/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity;

import java.io.Serializable;
/**
 *
 * @author shifu
 */
public abstract class Entity<Pk extends Serializable> implements Serializable {
    
    protected Pk pk;
    protected boolean active;

    public Entity(Pk pk, boolean active) {
        this.pk = pk;
        this.active = active;
    }
    //paradgma de abastracao
    protected abstract Pk getPk();

    public boolean isActive() {
        return active;
    }
    
    
    
}
