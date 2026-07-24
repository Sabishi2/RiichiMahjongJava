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

    public static Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> areTilesValidForFragmentTypesOf(List<FRAGMENT_TYPES> types, Tile... tiles) {
        Map<FRAGMENT_TYPES, FRAGMENT_VALIDITY> map = 
        Arrays.asList(FRAGMENT_TYPES.values()).stream().collect(Collectors.toMap(Function.identity(), k -> FRAGMENT_VALIDITY.INVALID ));
        
        if(tiles.length > 3) {
            return map;
        }


        return map;


    }

}
