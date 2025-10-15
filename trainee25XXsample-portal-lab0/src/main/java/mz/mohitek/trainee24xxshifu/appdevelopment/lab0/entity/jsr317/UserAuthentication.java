/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.jsr317;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author djo
 */
@Entity
@Table(name = "user_authentication")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "UserAuthentication.findAll", query = "SELECT u FROM UserAuthentication u")
    , @NamedQuery(name = "UserAuthentication.findById", query = "SELECT u FROM UserAuthentication u WHERE u.id = :id")
    , @NamedQuery(name = "UserAuthentication.findByName", query = "SELECT u FROM UserAuthentication u WHERE u.name = :name")
    , @NamedQuery(name = "UserAuthentication.findByAccount", query = "SELECT u FROM UserAuthentication u WHERE u.account = :account")
    , @NamedQuery(name = "UserAuthentication.findByCredential", query = "SELECT u FROM UserAuthentication u WHERE u.credential = :credential")
    , @NamedQuery(name = "UserAuthentication.findByActive", query = "SELECT u FROM UserAuthentication u WHERE u.active = :active")})
public class UserAuthentication implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "id")
    private Integer id;
    @Column(name = "name")
    private String name;
    @Id
    @Basic(optional = false)
    @Column(name = "account")
    private String account;
    @Column(name = "credential")
    private String credential;
    @Column(name = "active")
    private Character active;

    public UserAuthentication() {
    }

    public UserAuthentication(String account) {
        this.account = account;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getCredential() {
        return credential;
    }

    public void setCredential(String credential) {
        this.credential = credential;
    }

    public Character getActive() {
        return active;
    }

    public void setActive(Character active) {
        this.active = active;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (account != null ? account.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof UserAuthentication)) {
            return false;
        }
        UserAuthentication other = (UserAuthentication) object;
        if ((this.account == null && other.account != null) || (this.account != null && !this.account.equals(other.account))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "mz.a2e2.trainee24xxshifu.appdevelopment.lab0.entity.jsr317.UserAuthentication[ account=" + account + " ]";
    }
    
}
