/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main2;
import java.util.ArrayList;
/**
 *
 * @author caibugatti.ruben
 */
public class Playlist {
    
    private String nome;
    private String proprietario;
    private int durata;
    
    ArrayList<Brano> brani=new ArrayList();
    
    public Playlist(String n,String p){
        this.nome=n;
        this.proprietario=p;
    }
    
    public void aggiungi(Brano b){
        brani.add(b);
        durata+=b.durataSecondi;
    }
    public void rimuovi(Brano b){
        brani.remove(b);
        durata-=b.durataSecondi;
    }
    public ArrayList<Brano> getBrani(){
        return brani;
    }
    
    @Override
    public String toString(){
        return "Playlist{nome='"+nome+"', proprietario='"+proprietario+"', nBrani="+brani.size() +", durataTotaleSec="+durata+"}";
    }
}