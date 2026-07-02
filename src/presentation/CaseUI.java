/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation;

import java.awt.Color;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import metier.Case;

/**
 *
 * @author C.J.K
 */
public class CaseUI extends JButton{
    private final Case _caseMetier;
    private final Plateau plateau;
    
    public CaseUI(Case caseMetier, Plateau plateau) {
        this._caseMetier = caseMetier;
        this.plateau = plateau;        
        EcouteurCaseUI ecouteur = new EcouteurCaseUI();
        this.addMouseListener(ecouteur);
        this.afficher();
    }
 public void afficher() {
        if(this._caseMetier.isDevoilee()){
            if(this._caseMetier.isMinee()){
                this.afficherMine();
            } else {
                this.afficherContenu();
            }
        } else if(this._caseMetier.isMarquee()){
            this.afficherDrapeau();
        } else {
            this.setIcon(null);
        }
        
    }
    private void afficherContenu() {
        this.setBackground(Color.white);
        String texte = this._caseMetier.getContenu();
        this.setText(texte);
    }
    private void afficherDrapeau(){
        URL url = getClass().getResource("/images/drapeau.jpeg");
        ImageIcon icone = new ImageIcon(url);
        this.setIcon(icone);
    }
    private void afficherMine(){
        URL url = getClass().getResource("/images/mine.jpeg");
        ImageIcon icone = new ImageIcon(url);
        this.setIcon(icone);
    }
    public Plateau getPlateau() {
        return plateau;
    }

    public Case getCaseMetier() {
        return _caseMetier;
    }
    
   
}
