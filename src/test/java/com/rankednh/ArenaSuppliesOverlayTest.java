package com.rankednh;

import net.runelite.api.coords.LocalPoint;
import org.junit.Test;
import static org.junit.Assert.*;

public class ArenaSuppliesOverlayTest {
    @SuppressWarnings("unchecked") private static <T> T proxy(Class<T> type,java.util.function.BiFunction<String,Object[],Object> call){
        return (T)java.lang.reflect.Proxy.newProxyInstance(type.getClassLoader(),new Class<?>[]{type},(p,m,args)->call.apply(m.getName(),args));
    }
    @Test public void crateGuidanceWorksWithoutReadingTheGameRevisionOrKitData() throws Exception {
        ArenaOnboarding.Step[] step={ArenaOnboarding.Step.CRATE};
        RankedNhPlugin plugin=new RankedNhPlugin(){@Override ArenaOnboarding.Step onboardingStep(){return step[0];}};
        net.runelite.api.coords.WorldPoint location=new net.runelite.api.coords.WorldPoint(3300,3200,0);
        net.runelite.api.GameObject crate=proxy(net.runelite.api.GameObject.class,(m,a)->m.equals("getId")?123:location);
        net.runelite.api.Tile tile=proxy(net.runelite.api.Tile.class,(m,a)->new net.runelite.api.GameObject[]{crate});
        net.runelite.api.Scene scene=proxy(net.runelite.api.Scene.class,(m,a)->new net.runelite.api.Tile[][][]{{{tile}}});
        net.runelite.api.Player player=proxy(net.runelite.api.Player.class,(m,a)->location);
        net.runelite.api.Client client=proxy(net.runelite.api.Client.class,(m,a)->{
            switch(m){
                case "getGameState":return net.runelite.api.GameState.LOGGED_IN;
                case "getLocalPlayer":return player;
                case "getScene":return scene;
                case "getPlane":return 0;
                case "getObjectDefinition":return proxy(net.runelite.api.ObjectComposition.class,(name,args)->"Supplies");
                default:throw new AssertionError("Crate guidance must not read "+m);
            }
        });
        ArenaSuppliesOverlay overlay=new ArenaSuppliesOverlay(client,plugin,null);
        java.lang.reflect.Field target=ArenaSuppliesOverlay.class.getDeclaredField("crate");target.setAccessible(true);
        overlay.update();assertSame(crate,target.get(overlay));
        step[0]=ArenaOnboarding.Step.READY;overlay.update();assertNull(target.get(overlay));
    }
    @Test public void groundArrowPointsTowardTheCrateAndStopsBeforeIt(){
        LocalPoint from=new LocalPoint(2000,2000,-1);
        for(int[] offset:new int[][]{{512,0},{0,-512},{512,512},{-256,128}}){
            LocalPoint to=from.plus(offset[0],offset[1]);LocalPoint[] arrow=ArenaSuppliesOverlay.arrow(from,to);
            assertEquals(7,arrow.length);
            double dx=to.getX()-from.getX(),dy=to.getY()-from.getY(),distance=Math.hypot(dx,dy);
            LocalPoint tip=arrow[3];double tx=tip.getX()-from.getX(),ty=tip.getY()-from.getY();
            assertEquals("Tip follows the target direction",0,(tx*dy-ty*dx)/distance,1);
            double along=(tx*dx+ty*dy)/distance;
            assertTrue(along>80);assertTrue(along<=273);assertTrue(distance-along>=95);
            for(LocalPoint point:arrow)assertEquals(from.getWorldView(),point.getWorldView());
        }
    }
    @Test public void noArrowWhenAlreadyAtTheCrateOrCoordinatesAreUnavailable(){
        LocalPoint from=new LocalPoint(2000,2000,-1);
        assertEquals(0,ArenaSuppliesOverlay.arrow(from,from).length);
        assertEquals(0,ArenaSuppliesOverlay.arrow(from,from.plus(128,0)).length);
        assertEquals(0,ArenaSuppliesOverlay.arrow(from,new LocalPoint(2500,2000,1)).length);
        assertEquals(0,ArenaSuppliesOverlay.arrow(null,from).length);
        assertEquals(0,ArenaSuppliesOverlay.arrow(from,null).length);
    }
}
