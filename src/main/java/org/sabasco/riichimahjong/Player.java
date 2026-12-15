/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.ArrayList;

/**
 *
 * @author veham
 */
public class Player {

    private Winds wind;
    private int points;
    private boolean dealer;
    
    private Deck deck;

    public Player(Winds wind, int points) {
        this.wind = wind;
        this.points = points;
        this.deck = new Deck(new ArrayList<>());
        this.dealer = wind == Winds.EAST;
    }


}
