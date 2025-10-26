/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Christian Guillen
 */

public class Lista <T>{
 private Nodo <T> pFirst;
 //private Nodo <T> pLast;
 private String nombre;
 private int iN;


 public Lista(String s){
    pFirst=null;
    // pLast=null;
    nombre=s;
    iN=0;
 }
 public int tamaño(){
    return iN;
 }
 public Nodo<T> Final(){
   if (esVacio()){
       return null;
   } else{
        Nodo <T> pAux;
        pAux=primero();
        while(pAux.pnext!= null){
            pAux=próximo(pAux);
        }
    return pAux;
   } 
 }
 public boolean esVacio(){
    return pFirst==null;
 }
 public Nodo primero(){
    return pFirst;
 }
 public T leer(Nodo <T> pValor){
     return pValor.data;
 }
 public Nodo próximo(Nodo <T> pValor){
    if (pValor!=null){
        pValor=pValor.pnext;
        return pValor;
    }else{
        return null;
    }
 }
 

    /**
     * Post-insertar. Inserta después de pValor.
     * @param x
     * @param pValor
     */
    public void insertar(T x, Nodo <T> pValor){
    Nodo <T> pNew=new Nodo <>(x);
        if (esVacio()){
            pFirst=pNew;
            iN++;
        }else{
            if (pValor!=null){
                pNew.pnext=pValor.pnext;
                pValor.pnext=pNew;
                iN++;
            }
        }
           
    }

 public String recorrer(){
    Nodo <T> pAux;
    String resultado="";
        if (esVacio()){
            resultado=" está vacía";

        }else{
            pAux=pFirst;
            while(pAux!= null){
                resultado=resultado + this.leer(pAux)+ ", ";
                pAux=próximo(pAux);
                //pAux=pAux.pnext;
            }
        }
        return resultado;
 }
 // Precondición: pValor debe ser válido
 public void Eliminar (Nodo <T> pValor){
     Nodo<T> P;
     if (pValor==this.primero()){
         this.pFirst=pValor.pnext;
     }else{
         P=this.primero();
         while (P.pnext!=pValor){
             P=this.próximo(P);
         }
         P.pnext=pValor.pnext;
     }
     this.iN--;
 }

}