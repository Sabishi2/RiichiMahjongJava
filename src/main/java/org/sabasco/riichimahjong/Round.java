/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

/**
 *
 * @author veham
 */
public class Round {

    Wall roundWall;
    Winds roundWind;
    Winds tableWind;
    int honba;
    int roundNumber;


    public Round(boolean sanma, Winds roundWind, Winds tableWind, int honba, int roundNumber) {
        this.roundWall = new Wall(sanma);
        this.roundWind = roundWind;
        this.tableWind = tableWind;
        this.honba = honba;
        this.roundNumber = roundNumber;

    }

}
