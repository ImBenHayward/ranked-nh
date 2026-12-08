package com.rankednh;

import java.awt.Component;
import java.awt.Container;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.SwingUtilities;
import org.junit.Test;
import static org.junit.Assert.*;

public class ConnectionOnboardingTest {
    @Test public void newPlayerSeesConnectionStepsWithoutMatchmakingOrAccountControls()throws Exception{
        SwingUtilities.invokeAndWait(()->{
            RankedNhPanel panel=new RankedNhPanel(actions(new ArrayList<>()));
            assertTrue(visibleText(panel,"Connect your character"));
            assertTrue(visibleText(panel,"1. Join the Discord"));assertTrue(visibleText(panel,"4. Agree and connect"));
            assertFalse(visibleText(panel,"Find a match"));assertFalse(visibleText(panel,"Matchmaking"));
            assertFalse(visibleText(panel,"Unranked"));assertFalse(visible(button(panel,"Match history")));
            assertFalse(visible(button(panel,"Preview ranks")));assertEquals(1,children(panel).stream().filter(c->
                c instanceof JButton && "Join Discord".equals(((JButton)c).getText()) && visible(c)).count());
            assertFalse(consent(panel).isSelected());assertFalse(button(panel,"Connect").isEnabled());
            panel.dispose();
        });
    }
    @Test public void privateKeyAndExplicitConsentAreRequiredAndBusyBlocksRepeatSubmissions()throws Exception{
        SwingUtilities.invokeAndWait(()->{
            List<String> calls=new ArrayList<>();RankedNhPanel panel=new RankedNhPanel(actions(calls));
            JButton connect=button(panel,"Connect");JPasswordField key=key(panel);JCheckBox consent=consent(panel);
            key.setText("synthetic-private-key");assertFalse(connect.isEnabled());
            consent.doClick();assertTrue(connect.isEnabled());
            key.setText("  ");assertFalse(connect.isEnabled());key.setText("synthetic-private-key");
            key.postActionEvent();assertEquals(List.of("connect synthetic-private-key"),calls);
            assertEquals(0,key.getPassword().length);assertFalse(connect.isEnabled());
            assertFalse(key.isEnabled());assertFalse(consent.isEnabled());connect.doClick();assertEquals(1,calls.size());
            panel.render(null,"This key has expired. Run /nh key in Discord.",false,false,"");
            assertTrue(key.isEnabled());assertTrue(consent.isEnabled());assertFalse(connect.isEnabled());
            key.setText("replacement-key");assertTrue(connect.isEnabled());panel.dispose();
        });
    }
    @Test public void connectionProgressAndFailuresStayVisibleWhileMatchmakingIsHidden()throws Exception{
        SwingUtilities.invokeAndWait(()->{
            RankedNhPanel panel=new RankedNhPanel(actions(new ArrayList<>()));
            panel.render(null,"",true,false,"");panel.renderRequest("Connecting…");
            assertTrue(visibleText(panel,"Connecting…"));assertFalse(visibleText(panel,"Find a match"));
            panel.render(null,"This key has expired. Run /nh key in Discord.",false,false,"");
            assertTrue(visibleText(panel,"This key has expired. Run /nh key in Discord."));
            assertFalse(visibleText(panel,"Find a match"));panel.dispose();
        });
    }
    @Test public void matchmakingAppearsOnlyAfterSuccessAndHidesAgainOnDisconnect()throws Exception{
        SwingUtilities.invokeAndWait(()->{
            RankedNhPanel panel=new RankedNhPanel(actions(new ArrayList<>()));
            panel.render(status(),"",false,true,"");
            assertTrue(visible(button(panel,"Find a match")));assertTrue(visible(button(panel,"Match history")));
            assertFalse(visibleText(panel,"Connect your character"));assertFalse(visible(key(panel)));
            panel.render(null,"Reconnect with your private key.",false,false,"");
            assertFalse(visible(button(panel,"Find a match")));assertFalse(visible(button(panel,"Match history")));
            assertTrue(visibleText(panel,"Connect your character"));assertTrue(visibleText(panel,"Reconnect with your private key."));panel.dispose();
        });
    }
    static RankedNhPanel.Actions actions(List<String> calls){return (RankedNhPanel.Actions)Proxy.newProxyInstance(
        RankedNhPanel.Actions.class.getClassLoader(),new Class<?>[]{RankedNhPanel.Actions.class},(proxy,method,args)->{
            if("connect".equals(method.getName()))calls.add("connect "+new String((char[])args[0]));
            else calls.add(method.getName());return null;
        });}
    static Models.Status status(){
        Models.Status s=new Models.Status();s.mode="pilot";s.player=new Models.Player();s.player.id="preview-player";s.player.rsn="Test Main";
        s.player.rank=new Models.Rank();s.player.rank.name="Unranked";s.player.rank.badge="unranked";s.regions=List.of("EU","US");return s;
    }
    static List<Component> children(Container root){List<Component> all=new ArrayList<>();for(Component c:root.getComponents()){all.add(c);if(c instanceof Container)all.addAll(children((Container)c));}return all;}
    static boolean visible(Component c){for(Component p=c;p!=null;p=p.getParent())if(!p.isVisible())return false;return true;}
    static JButton button(Container panel,String text){return (JButton)children(panel).stream().filter(c->c instanceof JButton && text.equals(((JButton)c).getText())).findFirst().orElseThrow();}
    static JPasswordField key(Container panel){return (JPasswordField)children(panel).stream().filter(c->c instanceof JPasswordField).findFirst().orElseThrow();}
    static JCheckBox consent(Container panel){return (JCheckBox)children(panel).stream().filter(c->c instanceof JCheckBox && "Share match observations".equals(((JCheckBox)c).getText())).findFirst().orElseThrow();}
    static boolean visibleText(Container panel,String text){return children(panel).stream().anyMatch(c->visible(c) &&
        (c instanceof JLabel && ((JLabel)c).getText()!=null && ((JLabel)c).getText().contains(text) || c instanceof AbstractButton && text.equals(((AbstractButton)c).getText())));}
}
