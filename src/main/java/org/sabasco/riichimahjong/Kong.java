/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

/**
 *
 * @author veham
 */
public class Kong extends Pung {

    private boolean hiddenKong;
    

    @Override
    public FRAGMENT_TYPES getFragmentType() {
        return FRAGMENT_TYPES.KONG;
    }
}
