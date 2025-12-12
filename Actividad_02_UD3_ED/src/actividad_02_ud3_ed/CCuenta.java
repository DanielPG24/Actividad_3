/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package actividad_02_ud3_ed;

/**
 * 
 * @author Ana
 */
public class CCuenta {


     
  protected String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInterés;

  
    public CCuenta ()
    {
    }
    
   /**
    * 
    * @param nom Nombre del titular de la cuenta
    * @param cue Numero de cuenta
    * @param sal Saldo inicial
    * @param tipo Interes que tenga la accion
    */
    public CCuenta (String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
        tipoInterés=tipo;
    }
    
    /**
     * 
     * @param nom Asigna a nom como nombre
     */
    public void asignarNombre(String nom)
    {
        nombre=nom;
    }
    
  /**
   * 
   * @return Devuelve el nombre del titular de la cuenta 
   */
    public String obtenerNombre()
    {
        return nombre;
    }
    
  /**
   * 
   * @return Devuelve el saldo inicial de la cuenta 
   */
     public double estado ()
    {
        return saldo;
    }

  /**
   * 
   * @param cantidad Es la cantidad que se desea ingresar
   * @throws Exception Indica que no se puede ingresar una cantidad negativa
   */    
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0){
            throw new Exception("No se puede ingresar una cantidad negativa");}
        setSaldo(saldo + cantidad);
    }

  /**
  * 
  * @param cantidad Es la cantidad que se desea retirar
  * @throws Exception Indica que no se puede retirar una cantidad negativa o que no hay suficiente saldo
  */ 
    public void retirar (double cantidad) throws Exception
    {
        if (cantidad < 0){
            throw new Exception ("No se puede retirar una cantidad negativa");}
        if (estado()< cantidad){
            throw new Exception ("No se hay suficiente saldo");}
        setSaldo(saldo - cantidad);
    }
   
    /**
   * 
   * @return Devuelve el numero de cuenta 
   */   
    public String obtenerCuenta ()
    {
        return cuenta;
    }

/**
 * 
 * @param cuenta Establece la cuenta que se va a usar
 */
  public void setCuenta(String cuenta) {
    this.cuenta = cuenta;
  }

  /**
   * 
   * @param saldo Establece el saldo inicial de la cuenta
   */
  public void setSaldo(double saldo) {
    this.saldo = saldo;
  }

   /**
   * 
   * @return Devuelve el tipo de interes de la accion 
   */
  public double getTipoInterés() {
    return tipoInterés;
  }

 /**
  * 
  * @param tipoInterés Establece el tipo de interes que recibe tras realizar las acciones
  */ 
  public void setTipoInterés(double tipoInterés) {
    this.tipoInterés = tipoInterés;
  }
}
