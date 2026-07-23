/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.sabasco.riichimahjong;

public class RiichiMahjongJava {

    public static void main(String[] args) {
        Wall test = new Wall(true);
        test.drawKanTile();
        test.flipDora();

        System.out.println(test);
    }
}
