package com.rankednh;

import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.WorldType;

/** Native battle context and timer. Independent of API match state and game revision. */
final class ArenaCombat {
    static boolean inBattle(Client client){
        if(client.getGameState()!=GameState.LOGGED_IN || !client.getWorldType().contains(WorldType.PVP_ARENA))return false;
        try{
            return ArenaData.bit(client,14022)==1
            && (ArenaData.bit(client,14017)==1 || ArenaData.bit(client,14016)>0)
            // The challenge dialog is never a fight. Its shared-area flag can coexist with
            // timer/status values left over from the previous duel.
            && !ArenaSetup.visible(client,ArenaSetup.DUEL,0);
        }catch(RuntimeException unavailable){return false;}
    }
}
