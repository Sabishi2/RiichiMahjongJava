/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong.Fragments;

import java.util.List;

import org.sabasco.riichimahjong.Tile;

import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author veham
 */
public abstract class Set implements DeckFragment {

    @Getter
    protected List<Tile> tiles;

    @Setter
    @Getter
    private int fuAmount;

    protected boolean unfinished;
    public boolean getUnfinished() {
        return this.unfinished;
    }

    // Can't discard anymore
    protected boolean locked;
    protected boolean open;

    public abstract int calculateFu();

    public boolean getLocked() {
        return this.locked;
    }

    public boolean isOpen() {
        return this.open;
    }

    @Override
    public boolean isASet() {
        return true;
    }

    public Set(List<Tile> tiles, boolean locked, boolean open, boolean unfinished) {
        this.tiles = tiles;
        this.locked = locked;
        this.open = open;
        this.unfinished = unfinished;
    }

    @Override
    public String toString() {
        return "Fragment type: " + this.getFragmentType() + " | Unfinished: " + this.getUnfinished() + " | Locked: " + this.getLocked() + " | Open: " + this.isOpen() + " | Tiles: " + this.getTiles() + "\n";
    }

}
