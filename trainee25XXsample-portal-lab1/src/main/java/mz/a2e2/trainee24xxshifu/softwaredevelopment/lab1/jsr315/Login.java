/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr315;

/**
 *
 * @author shifu
 */
public interface Login {

    /**
     * Este contracto deve retornar o objeto de uma
     * UserEntity que corresponde as credencias enviadas pela tela.
     * 
     * HW.
     * 
     * @param username
     * @param password
     * @return 
     */
    Object validateUserAthentication(final String username, final String password);

}
