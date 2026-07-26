/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author veham
 */
public class Game {

    private List<Player> players;

    private Round currentRound;

    public Game(boolean sanma, int startingPoints) {
        List<WINDS> tempWinds = new ArrayList<>(Arrays.asList(WINDS.values()));
        if(sanma) {
            tempWinds.remove(WINDS.NORTH);
        }
        System.out.println("bullshit");
        this.players = tempWinds.stream().map(wind -> new Player(wind, startingPoints)).toList();

    }

}
