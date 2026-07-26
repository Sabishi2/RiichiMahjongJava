/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 *
 * @author veham
 */
public interface DeckFragment {
    public enum FRAGMENT_TYPES {
        PAIR,
        CHOW,
        PUNG,
        KONG
    }

    public enum FRAGMENT_VALIDITY {
        VALID,
        UNFINISHED,
        INVALID
    }

    public boolean isASet();
    public FRAGMENT_TYPES getFragmentType();

    public static FRAGMENT_VALIDITY tilesMatch(List<Tile> tiles, int max) {
        if(!tiles.stream().allMatch(tile -> tile.getSuit().equals(tiles.get(0).getSuit()))) {
            return FRAGMENT_VALIDITY.INVALID;
        }
        if(tiles.size() > max || tiles.size() < 1) {
            return FRAGMENT_VALIDITY.INVALID;
        }

        boolean allMatch = tiles.stream().allMatch(tile -> tiles.get(0).getValue().equals(tile.getValue()));
        
        if(!allMatch) {
            return FRAGMENT_VALIDITY.INVALID;
        }

        if(tiles.size() == max) {
            return FRAGMENT_VALIDITY.VALID;
        }

        return FRAGMENT_VALIDITY.UNFINISHED;
        
    }

    public static Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> areTilesValidForFragmentTypesOf(List<FRAGMENT_TYPES> types, Tile... tiles) {
        Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> map = 
        Arrays.asList(FRAGMENT_TYPES.values()).stream().collect(Collectors.toMap(Function.identity(), k -> FRAGMENT_VALIDITY.INVALID ));
        
        FRAGMENT_VALIDITY chowValidity = Chow.tilesAreValid(Arrays.asList(tiles));
        System.out.println(chowValidity);

        return map;
    }

}
