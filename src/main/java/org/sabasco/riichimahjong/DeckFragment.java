/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package org.sabasco.riichimahjong;


/**
 *
 * @author veham
 */
public interface DeckFragment {
    public enum FRAGMENT_TYPES {
        PAIR,
        CHOW,
        PUNG,
        KONG
    }

    public boolean isASet();
    public FRAGMENT_TYPES getFragmentType();

}
