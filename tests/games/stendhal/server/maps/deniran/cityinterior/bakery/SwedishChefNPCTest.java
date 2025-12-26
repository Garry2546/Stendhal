
/***************************************************************************
 *                   (C) Copyright 2003-2022 - Stendhal                    *
 ***************************************************************************
 ***************************************************************************
 *                                                                         *
 *   This program is free software; you can redistribute it and/or modify  *
 *   it under the terms of the GNU General Public License as published by  *
 *   the Free Software Foundation; either version 2 of the License, or     *
 *   (at your option) any later version.                                   *
 *                                                                         *
 ***************************************************************************/
package games.stendhal.server.maps.deniran.cityinterior.bakery;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static utilities.SpeakerNPCTestHelper.getReply;

import org.junit.After;
import org.junit.BeforeClass;
import org.junit.Test;

import games.stendhal.server.entity.npc.SpeakerNPC;
import games.stendhal.server.entity.npc.fsm.Engine;
import utilities.QuestHelper;
import utilities.ZonePlayerAndNPCTestImpl;
import games.stendhal.server.entity.player.Player;
import utilities.PlayerTestHelper;

public class SwedishChefNPCTest extends ZonePlayerAndNPCTestImpl {

    private static final String ZONE_NAME = "testzone";
    private Player player = null;
	private SpeakerNPC npc = null;
	private Engine en = null;

    public SwedishChefNPCTest() {
        setNpcNames("Patrick");
        setZoneForPlayer(ZONE_NAME);
        addZoneConfigurator(new ChefNPC(), ZONE_NAME);

    }

    @BeforeClass
    public static void setUpBeforeClass() throws Exception {
        QuestHelper.setUpBeforeClass();
        setupZone(ZONE_NAME);
    }

    @Override
    @After
    public void tearDown() throws Exception {
        super.tearDown();
    }

    @Test
    public void testInteraction() {
    	SpeakerNPC npc = getNPC("SwedishChef");
        en = npc.getEngine();
        en.step(player, "hi");
        assertTrue(npc.isTalking());
        assertEquals("Hallo! Glad to see you in my kitchen where I bake new food items.", getReply(npc));

        en.step(player, "job");
        assertTrue(npc.isTalking());
        assertEquals("Hi I am Chef from sweden, I can cook you a #eggPie if you like.", getReply(npc));
        
        en.step(player, "help");
        assertTrue(npc.isTalking());
        assertEquals("I find a lovely #eggPie sorts out all my problems.", getReply(npc));
        
        en.step(player, "offer");
        assertTrue(npc.isTalking());
        assertEquals("I will #bake you a fluffy #eggPie, if you like.", getReply(npc));
        
        en.step(player, "quest");
        assertTrue(npc.isTalking());
        assertEquals("You can talk to the Chef in the bakery, see what quests he gives you.", getReply(npc));

        en.step(player, "bye");
        assertEquals("Bye, See you later.", getReply(npc));

    }
    
    @Test
    public void testReturnPie() {
        SpeakerNPC npc = getNPC("SwedishChef");
        en = npc.getEngine();
        en.step(player, "hi");
        assertTrue(npc.isTalking());
        assertEquals("Hallo! Glad to see you in my kitchen where I bake new food items.", getReply(npc));

        en.step(player, "help");
        assertTrue(npc.isTalking());
        assertEquals("Hi I am Chef from sweden, I can cook you a #eggPie if you like.", getReply(npc));
        
		PlayerTestHelper.equipWithStackableItem(player, "flour", 1);
		PlayerTestHelper.equipWithStackableItem(player, "egg", 2);
		PlayerTestHelper.equipWithStackableItem(player, "milk", 1);
		
		en.step(player, "bake");
		assertEquals("I can only bake you an eggpie if you bring me 2 #eggs, a #bottle #of #milk, and a #sack #of #flour.", getReply(npc));
		en.step(player, "yes");
		assertEquals("OK, I will bake an eggpie for you, but that will take some time. Please come back in less than a minute.", getReply(npc));
		assertFalse(player.isEquipped("flour"));
		assertFalse(player.isEquipped("egg"));
		assertFalse(player.isEquipped("milk"));
		assertTrue(player.isEquipped("eggPie"));
    }
}