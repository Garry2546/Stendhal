package games.stendhal.server.maps.kalavan.citygardens;

import static org.junit.Assert.assertEquals;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static utilities.SpeakerNPCTestHelper.getReply;

import org.junit.BeforeClass;
import org.junit.Test;


import games.stendhal.server.entity.npc.SpeakerNPC;
import games.stendhal.server.entity.npc.fsm.Engine;
import utilities.QuestHelper;
import utilities.ZonePlayerAndNPCTestImpl;

/**
 * Test Baelin's responce.
 *
 * @author Umi Akiyama
 */
public class FishermanNPCTest extends ZonePlayerAndNPCTestImpl{

	private static final String ZONE_NAME = "0_kalavan_city_gardens";

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		QuestHelper.setUpBeforeClass();

		setupZone(ZONE_NAME);
	}

	public FishermanNPCTest()
	{
		setNpcNames("Baelin");
		setZoneForPlayer(ZONE_NAME);
		addZoneConfigurator(new FishermanNPC(), ZONE_NAME);
	}
	
	@Test
	public void testHiandBye() {
		final SpeakerNPC npc = getNPC("Baelin");
		assertNotNull(npc);
		final Engine en = npc.getEngine();

		assertTrue(en.step(player, "hello"));
		assertEquals("Nice day for fishing, ain't it? Hua hah!", getReply(npc));

		assertTrue(en.step(player, "bye"));
		assertEquals("Have a nice fishing day!", getReply(npc));
	}
	

	
	@Test
	public void testQuest() {
		final SpeakerNPC npc = getNPC("Baelin");
		assertNotNull(npc);
		final Engine en = npc.getEngine();

		assertTrue(en.step(player, "hello"));
		assertEquals("Nice day for fishing, ain't it? Hua hah!", getReply(npc));
		
		assertTrue(en.step(player, "quest"));
		assertEquals("I'm satisfied with my fishing life. Thank you.", getReply(npc));

	}
	
	@Test
	public void testOffer() {
		final SpeakerNPC npc = getNPC("Baelin");
		assertNotNull(npc);
		final Engine en = npc.getEngine();

		
		assertTrue(en.step(player, "hello"));
		assertEquals("Nice day for fishing, ain't it? Hua hah!", getReply(npc));
		
		assertTrue(en.step(player, "offer"));
		assertEquals("Sorry, I haven't fished anything yet today.", getReply(npc));

	}
	
	@Test
	public void testJob() {
		final SpeakerNPC npc = getNPC("Baelin");
		assertNotNull(npc);
		final Engine en = npc.getEngine();

		
		assertTrue(en.step(player, "hello"));
		assertEquals("Nice day for fishing, ain't it? Hua hah!", getReply(npc));
		
		assertTrue(en.step(player, "job"));
		assertEquals("I'm a fisherman as you can see!", getReply(npc));

	}
	
	@Test
	public void testHelp() {
		final SpeakerNPC npc = getNPC("Baelin");
		assertNotNull(npc);
		final Engine en = npc.getEngine();

		assertTrue(en.step(player, "hello"));
		assertEquals("Nice day for fishing, ain't it? Hua hah!", getReply(npc));
		
		assertTrue(en.step(player, "help"));
		assertEquals("My apology, I'm busy fishing.", getReply(npc));

	}

}
