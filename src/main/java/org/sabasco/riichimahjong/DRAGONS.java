/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

package org.sabasco.riichimahjong;

import lombok.Getter;

public enum DRAGONS implements TileValueType {
    GREEN("Green"),
    WHITE("White"),
    RED("Red");

    @Override
    public boolean isHonor() {
        return true;
    }

    @Getter
    public final String label;

    DRAGONS(String label) {
        this.label = label;
    }

}