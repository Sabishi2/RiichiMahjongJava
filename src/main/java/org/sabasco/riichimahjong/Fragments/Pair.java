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
public class Pair implements DeckFragment {

    @Getter
    List<Tile> tiles;

    private boolean unfinished;

    public boolean getUnfinished() {
        return this.unfinished;
    }

    @Override
    public FRAGMENT_TYPES getFragmentType() {
        return FRAGMENT_TYPES.PAIR;
    }

    @Override
    public boolean isASet() {
        return false;
    }

    public static FRAGMENT_VALIDITY tilesAreValid(List<Tile> tiles) {
        return DeckFragment.tilesMatch(tiles, 2);
    }

    public Pair(List<Tile> tiles, boolean unfinished) {
        this.tiles = tiles;
        this.unfinished = unfinished;
    }

    @Override
    public String toString() {
        return "Fragment type: " + this.getFragmentType() + " | Unfinished: " + this.getUnfinished() + " | Tiles: " + this.getTiles() + "\n";
    }

}
