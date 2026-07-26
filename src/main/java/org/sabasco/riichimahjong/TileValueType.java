/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package org.sabasco.riichimahjong;

public interface TileValueType {

    public String getLabel();
    public int getNumberValue();
    public boolean isHonor();
    public boolean isTerminalOrHonor(); 
    public boolean isNumber();

}
