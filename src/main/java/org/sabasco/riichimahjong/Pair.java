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
public class Pair implements DeckFragment {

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
}
