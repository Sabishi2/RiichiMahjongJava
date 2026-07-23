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


    private List<Tile> wallTiles;

    public Wall(boolean sanma) {
        this.wallTiles = generateRoundTiles(sanma);
    }

    private List<Tile> generateRoundTiles(boolean sanma) {

        List<Tile> tiles = new ArrayList<>(); 

        for(SUITS suit : SUITS.values()) {
            List<TileValueType> enumValues = Tile.getEnumValuesBySuit(suit, sanma);
            for(TileValueType value : enumValues) {
                for(int j = 0; j < 4; j++) {
                    Tile newTile = new Tile(suit, value);
                    tiles.add( newTile );
                }
            }
        }

        //Collections.shuffle(tiles);

        tiles.forEach(tile -> {
            System.out.println( tile.toString() );
        });
        

        return tiles;
    }


}
