/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

/**
 *
 * @author veham
 */
public class NumberTile implements Tile {

    Suits suit;
    private boolean isTerminal;

    @Override
    public boolean isHonor() {
        return false;
    }

    @Override
    public Suits getSuit() {
        return this.suit;
    }

    public boolean isTerminal() {
        return this.isTerminal;
    }

}
