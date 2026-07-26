/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.Comparator;
import java.util.List;

/**
 *
 * @author veham
 */

public class Chow extends Set {

    class ChowCreator extends SetCreator {

        @Override
        public Set create(List<Tile> tiles, boolean locked, boolean open) {
            Set chow = new Chow(tiles, locked, open);
            chow.setFuAmount(chow.calculateFu());
            return chow;
        }
    }

    @Override
    public FRAGMENT_TYPES getFragmentType() {
        return FRAGMENT_TYPES.CHOW;
    }

    @Override
    protected int calculateFu() {
        return 0;
    }

    public Chow(List<Tile> tiles, boolean locked, boolean open) {
        super(tiles, locked, open);
    }

    public static FRAGMENT_VALIDITY tilesAreValid(List<Tile> tiles) {
        if(!tiles.stream().allMatch(tile -> tile.getValue().isNumber())) {
            return FRAGMENT_VALIDITY.INVALID;
        }
        if(!tiles.stream().allMatch(tile -> tile.getSuit().equals(tiles.get(0).getSuit()))) {
            return FRAGMENT_VALIDITY.INVALID;
        }
        if(tiles.size() > 3 || tiles.size() < 1) {
            return FRAGMENT_VALIDITY.INVALID;
        }

        
        List<Tile> sortedTiles = tiles.stream().sorted(Comparator.reverseOrder()).toList();
        for(int i = 1; i < sortedTiles.size(); i++) {
            Tile previousTile = sortedTiles.get(i-1);
            Tile currentTile = sortedTiles.get(i);
            if(previousTile.getValue().getNumberValue() - currentTile.getValue().getNumberValue() != 1) {
                return FRAGMENT_VALIDITY.INVALID;
            }
        }

        if(sortedTiles.size() == 3) {
            return FRAGMENT_VALIDITY.VALID;
        }

        return FRAGMENT_VALIDITY.UNFINISHED;
    }
}
