/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.List;

/**
 *
 * @author veham
 */
public class Kong extends Pung {

     class KongCreator extends SetCreator {

        @Override
        public Set create(List<Tile> tiles, boolean locked, boolean open) {
            Set kong = new Kong(tiles, locked, open);
            kong.setFuAmount(calculateFu());
            return kong;
        }
    }

    @Override
    protected int calculateFu() {
        return 4*super.calculateFu();
    }

    @Override
    public FRAGMENT_TYPES getFragmentType() {
        return FRAGMENT_TYPES.KONG;
    }

    public Kong(List<Tile> tiles, boolean locked, boolean open) {
        super(tiles, locked, open);
    }

    public static FRAGMENT_VALIDITY tilesAreValid(List<Tile> tiles) {
        return DeckFragment.tilesMatch(tiles, 4);
    }

}
