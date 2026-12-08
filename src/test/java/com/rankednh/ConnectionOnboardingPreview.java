package com.rankednh;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;

/** Real RuneLite Swing components with synthetic data; no live connection. */
public class ConnectionOnboardingPreview {
    public static void main(String[] args)throws Exception{
        javax.swing.UIManager.setLookAndFeel(new net.runelite.client.ui.laf.RuneLiteLAF());
        SwingUtilities.invokeAndWait(()->{
            try{
                BufferedImage states=new BufferedImage(747,780,BufferedImage.TYPE_INT_RGB);
                Graphics2D g=states.createGraphics();g.setColor(new Color(20,23,26));g.fillRect(0,0,747,780);
                for(int i=0;i<3;i++){
                    RankedNhPanel panel=new RankedNhPanel(ConnectionOnboardingTest.actions(new ArrayList<>()));
                    if(i==1){ConnectionOnboardingTest.key(panel).setText("synthetic-private-key");ConnectionOnboardingTest.consent(panel).doClick();}
                    if(i==2)panel.render(ConnectionOnboardingTest.status(),"",false,true,"");
                    panel.setSize(225,756);layout(panel);
                    if(i==0){BufferedImage first=new BufferedImage(225,756,BufferedImage.TYPE_INT_RGB);Graphics2D p=first.createGraphics();panel.printAll(p);p.dispose();ImageIO.write(first,"png",new File(args[0]+"/onboarding.png"));}
                    g.translate(12+i*249,12);panel.printAll(g);g.translate(-12-i*249,-12);panel.dispose();
                }
                g.dispose();ImageIO.write(states,"png",new File(args[0]+"/states.png"));
            }catch(Exception e){throw new RuntimeException(e);}
        });
    }
    private static void layout(Container parent){parent.doLayout();for(Component c:parent.getComponents())if(c instanceof Container)layout((Container)c);}
}
