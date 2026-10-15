/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong.Fragments;

import java.util.List;

import org.sabasco.riichimahjong.Tile;

/**
 *
 * @author veham
 */
public class Kong extends Pung {

    @Override
    public int calculateFu() {
        return 4*super.calculateFu();
    }

    @Override
    public FRAGMENT_TYPES getFragmentType() {
        return FRAGMENT_TYPES.KONG;
    }

    public Kong(List<Tile> tiles, boolean locked, boolean open, boolean unfinished) {
        super(tiles, locked, open, unfinished);
    }

    public static FRAGMENT_VALIDITY tilesAreValid(List<Tile> tiles) {
        return DeckFragment.tilesMatch(tiles, 4);
    }

}
