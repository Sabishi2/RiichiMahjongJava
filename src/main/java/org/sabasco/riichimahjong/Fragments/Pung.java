/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong.Fragments;

import java.util.List;

import org.sabasco.riichimahjong.Tile;

import lombok.Getter;

/**
 *
 * @author veham
 */
public class Pung extends Set {

    private boolean unfinished;

    public boolean getUnfinished() {
        return this.unfinished;
    }

    @Override
    public int calculateFu() {

        Tile tile = this.getTiles().get(0);
        int multiplier = 1;
        multiplier *= tile.getValue().isTerminalOrHonor() ? 2 : 1;
        multiplier *= this.isOpen() ? 1 : 2;
        return 2 * multiplier;

    }

    @Override
    public FRAGMENT_TYPES getFragmentType() {
        return FRAGMENT_TYPES.PUNG;
    }

    public Pung(List<Tile> tiles, boolean locked, boolean open) {
        super(tiles, locked, open);
    }

    public static FRAGMENT_VALIDITY tilesAreValid(List<Tile> tiles) {
        return DeckFragment.tilesMatch(tiles, 3);
    }

}
