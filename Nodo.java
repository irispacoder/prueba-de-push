/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Christian Guillen
 * @param <T>
 */
public class Nodo <T>{
 protected T data;
 protected Nodo <T> pnext;
 //protected Nodo <T> pant;

 //Constructor.
 Nodo (T elem){
 data=elem;
 pnext=null;
 }

}

