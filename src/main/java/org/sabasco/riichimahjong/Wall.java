/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.List;

import org.sabasco.riichimahjong.Tile.SUITS;

/**
 *
 * @author veham
 */
public class Wall {


    private List<Tile> tiles;

    public Wall() {
        this.tiles = generateRoundTiles();
    }

    private List<Tile> generateRoundTiles() {

        List<Tile> tiless = new ArrayList<>(); 

        for(SUITS suit : SUITS.values()) {
            List<TileValueType> enumValues = Tile.getEnumValuesBySuit(suit);
            for(TileValueType value : enumValues) {
                for(int j = 0; j < 4; j++) {
                    Tile lol = new Tile(suit, value);
                    tiless.add( lol );
                    System.out.println( lol.toString() );
                }
            }
        }

        return tiless;
    }


}
