/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.List;

import org.sabasco.riichimahjong.Fragments.DeckFragment;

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

    public Set(List<Tile> tiles, boolean locked, boolean open) {
        this.tiles = tiles;
        this.locked = locked;
        this.open = open;
    }
}
