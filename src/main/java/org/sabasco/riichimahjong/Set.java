/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

/**
 *
 * @author veham
 */
public abstract class Set implements DeckFragment {

    private int fuAmount;

    public abstract boolean isOpen(); 

    @Override
    public boolean isASet() {
        return true;
    }
}
