/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author veham
 */
public class Player {

    private WINDS wind;
    private int points;
    private boolean dealer;
    private List<Tile> deck;

    public Player(WINDS wind, int points) {
        this.wind = wind;
        this.points = points;
        this.deck = new ArrayList<>();
        this.dealer = wind == WINDS.EAST;

    }


}
