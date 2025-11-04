/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main2;

/**
 *
 * @author caibugatti.ruben
 */
public class Brano {
    
    private String titolo;
    private String artista;
    protected int durataSecondi;
    
    public Brano(String t,String a,int d){
        this.titolo=t;
        this.artista=a;
        this.durataSecondi=d;
    }
    @Override
    public String toString(){
        return "Brano{titolo='"+titolo+"', artista='"+artista+"', durataSecondi=ù"+durataSecondi+"}";
    }
}
