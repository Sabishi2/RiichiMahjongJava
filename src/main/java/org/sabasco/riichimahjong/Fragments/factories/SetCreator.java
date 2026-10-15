/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong.Fragments.factories;

import java.util.List;

import org.sabasco.riichimahjong.Fragments.Set;
import org.sabasco.riichimahjong.Tile;

/**
 *
 * @author veham
 */
abstract class SetCreator {
    public abstract Set create(List<Tile> tiles, boolean locked, boolean open, boolean unfinished);
}
