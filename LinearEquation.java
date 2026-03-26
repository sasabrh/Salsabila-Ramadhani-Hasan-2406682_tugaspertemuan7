/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.enkapsulasijava;

/**
 *
 * @author sasa
 */
public class LinearEquation {
    private int a, b, c, d, e, f;
    
    public void setA(int a){
        this.a = a;
    }
    public void setB(int b){
        this.b = b;
    }
    public void setC(int c){
        this.c = c;
    }
    public void setD(int d){
        this.d = d;
    }
    public void setE(int e){
        this.e = e;
    }
    public void setF(int f){
        this.f = f;
    }
    
    public boolean isSolvable(){
        return (a*d)-(b*c) != 0;
    }
    
    public double getX(){
        return (double)((e*d)-(b*f))/((a*d)-(b*c));
    }
    public double getY(){
        return (double)((a*f)-(e*c))/((a*d)-(b*c));
    }
}
