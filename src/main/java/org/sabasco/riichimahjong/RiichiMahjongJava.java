/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.sabasco.riichimahjong.Fragments.DeckFragment.FRAGMENT_TYPES;

public class RiichiMahjongJava {

    public static void main(String[] args) {
        Game game = new Game(true, 25000);
        List<FRAGMENT_TYPES> types = Arrays.asList(FRAGMENT_TYPES.values());
        Wall lolWall = new Wall(false);
        List<Tile> tiles = lolWall.drawAmount(100);
        List<Tile> tempTiles = new ArrayList<>();
        tempTiles.add(tiles.get(0));
        tempTiles.add(tiles.get(12));
        tempTiles.add(tiles.get(1));
        tempTiles.add(tiles.get(2));
        tempTiles.add(tiles.get(6));
        tempTiles.add(tiles.get(9));

        Deck deck = new Deck(tiles);
        System.out.println(deck.getTilesMappedBySuit());

        deck.tenpai_update();

    }
}
