/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong.Fragments.factories;

import java.util.List;

import org.sabasco.riichimahjong.Fragments.*;
import org.sabasco.riichimahjong.Tile;

/**
 *
 * @author veham
 */
public class KongCreator extends SetCreator {

    @Override
    public Set create(List<Tile> tiles, boolean locked, boolean open, boolean unfinished) {
        Set kong = new Kong(tiles, locked, open, unfinished);
        kong.setFuAmount(kong.calculateFu());
        return kong;
    }
}