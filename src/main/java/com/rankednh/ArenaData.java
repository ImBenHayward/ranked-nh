package com.rankednh;

import java.util.Arrays;
import net.runelite.api.Client;
import net.runelite.api.EnumComposition;
import net.runelite.api.ItemComposition;
import net.runelite.api.VarbitComposition;

/** Checks the data we read, independently of the game's overall revision. */
final class ArenaData {
    static final class Unavailable extends IllegalStateException {
        Unavailable(String message){super(message);}
    }
    static EnumComposition integerEnum(Client client,int id){
        EnumComposition values=client.getEnum(id);
        if(values==null || values.getKeys()==null || values.getIntVals()==null || values.getKeys().length==0 ||
            values.getKeys().length!=values.getIntVals().length)
            throw new Unavailable("The Arena item or spellbook list is unavailable.");
        return values;
    }
    static int enumValue(EnumComposition values,int key){
        // getIntValue alone returns a default for unknown selectors, which can look like an empty slot.
        int[] keys=values.getKeys(),items=values.getIntVals();
        for(int i=0;i<keys.length;i++)if(keys[i]==key)return items[i];
        throw new Unavailable("An Arena item or spellbook selection could not be read.");
    }
    static ItemComposition item(Client client,int id){
        ItemComposition item=client.getItemDefinition(id);
        if(item==null || item.getName()==null || item.getName().isBlank() || "null".equalsIgnoreCase(item.getName()))
            throw new Unavailable("An Arena item definition is unavailable.");
        return item;
    }
    static int bit(Client client,int id){
        VarbitComposition definition=client.getVarbit(id);
        int[] varps=client.getVarps();
        if(definition==null || varps==null || definition.getIndex()<=0 || definition.getIndex()>=varps.length ||
            definition.getLeastSignificantBit()<0 || definition.getMostSignificantBit()<definition.getLeastSignificantBit() ||
            definition.getMostSignificantBit()>31)
            throw new Unavailable("An Arena setting could not be read.");
        return client.getVarbitValue(id);
    }
    static int varp(Client client,int id){
        int[] varps=client.getVarps();
        if(varps==null || id<0 || id>=varps.length)throw new Unavailable("The Arena rune settings are unavailable.");
        return client.getVarpValue(id);
    }
    static void requireReference(Client client,ArenaKit reference){
        // Missing battle definitions must not let a verified kit enter an unreadable fight.
        bit(client,14022);bit(client,14017);bit(client,14016);
        int[] available=integerEnum(client,4390).getIntVals();
        for(int id:reference.itemTotals().keySet()){
            if(Arrays.stream(available).noneMatch(value->value==id))
                throw new Unavailable("An approved item is missing from the Arena supplies list.");
            item(client,id);
        }
        if(Arrays.stream(integerEnum(client,4389).getIntVals()).noneMatch(value->value==reference.spellbook))
            throw new Unavailable("The required spellbook is missing from the Arena setup.");
    }
}
