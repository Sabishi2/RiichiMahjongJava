/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.sabasco.riichimahjong;

import java.util.Arrays;
import java.util.List;

import org.sabasco.riichimahjong.DeckFragment.FRAGMENT_TYPES;

public class RiichiMahjongJava {

    public static void main(String[] args) {
        Game game = new Game(true, 25000);
        List<FRAGMENT_TYPES> types = Arrays.asList(FRAGMENT_TYPES.values());
        Wall lolWall = new Wall(false);
        List<Tile> deck = lolWall.drawRoundStartTiles();
        Tile[] tiles = {deck.get(12), deck.get(0), deck.get(8) };
        System.out.println(Arrays.asList(tiles));

        DeckFragment.areTilesValidForFragmentTypesOf(types, tiles);
    }
}
