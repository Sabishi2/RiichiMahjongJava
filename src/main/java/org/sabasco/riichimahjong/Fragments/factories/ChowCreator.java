/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong.Fragments.factories;

import java.util.List;

import org.sabasco.riichimahjong.Tile;
import org.sabasco.riichimahjong.Fragments.Chow;
import org.sabasco.riichimahjong.Fragments.Set;

/**
 *
 * @author veham
 */
public class ChowCreator extends SetCreator {

    @Override
    public Set create(List<Tile> tiles, boolean locked, boolean open, boolean unfinished) {
        Set chow = new Chow(tiles, locked, open, unfinished);
        chow.setFuAmount(chow.calculateFu());
        return chow;
    }
}