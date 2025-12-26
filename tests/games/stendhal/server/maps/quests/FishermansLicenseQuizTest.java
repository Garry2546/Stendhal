package games.stendhal.server.maps.quests;

import static org.junit.Assert.assertEquals;
import static utilities.SpeakerNPCTestHelper.getReply;

import java.util.Arrays;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import games.stendhal.server.core.engine.SingletonRepository;
import games.stendhal.server.core.engine.StendhalRPZone;
import games.stendhal.server.entity.npc.SpeakerNPC;
import games.stendhal.server.entity.npc.fsm.Engine;
import games.stendhal.server.entity.player.Player;
import games.stendhal.server.maps.MockStendlRPWorld;
import games.stendhal.server.maps.ados.fishermans_hut.TeacherNPC;
import utilities.PlayerTestHelper;
import utilities.QuestHelper;
import utilities.ZonePlayerAndNPCTestImpl;

public class FishermansLicenseQuizTest extends ZonePlayerAndNPCTestImpl{

	private Player player = null;
	private SpeakerNPC npc = null;
	private Engine en = null;
	
	private AbstractQuest quest;
	private final List<String> speciesList = Arrays.asList("trout", "perch",
			"mackerel", "cod", "roach", "char", "clownfish", "surgeonfish");
	
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		QuestHelper.setUpBeforeClass();
	}
	
	@Override
	@Before
	public void setUp() {
		final StendhalRPZone zone = new StendhalRPZone("int_ados_fishermans_hut_west");
		MockStendlRPWorld.get().addRPZone(zone);
		new TeacherNPC().configureZone(zone, null);
		
		quest = new FishermansLicenseQuiz();
		quest.addToWorld();

		
		player = PlayerTestHelper.createPlayer("bob");
		System.setProperty("dd", "true");
	}
	
	@Override
	@After
	public void tearDown() {
		System.clearProperty("dd");
	}
	
	
	@Test
	public void testQuest() {
		
		npc = SingletonRepository.getNPCList().get("Santiago");
		en = npc.getEngine();

		en.step(player, "hi");
		assertEquals("Hello greenhorn!", getReply(npc));	
		en.step(player, "exam");
		assertEquals("Are you ready for the first part of your exam?", getReply(npc));	
		en.step(player, "yes");
		assertEquals("Fine. The first question is: What kind of fish is this?", getReply(npc));		
		
		
		for (String species : speciesList) {
	        switch (species) {
            case "trout":
            	en.step(player, "trout!"); //special character at the last index
            	assertEquals("Correct! So, what kind of fish is this?", getReply(npc));
                break;
            case "perch":
            	en.step(player, "PeRcH"); //Capital letter mixed
            	assertEquals("Correct! So, what kind of fish is this?", getReply(npc));
                break;
            case "mackerel":
            	en.step(player, "mackrel"); //missing one character
            	assertEquals("Correct! So, what kind of fish is this?", getReply(npc));
                break;
            case "cod":
            	en.step(player, "c  od"); //whitespaces in between
            	assertEquals("Correct! So, what kind of fish is this?", getReply(npc));
                break;
            case "roach":
            	en.step(player, " roach"); //whitespace at the first index
            	assertEquals("Correct! So, what kind of fish is this?", getReply(npc));
                break;
            case "char":
            	en.step(player, "char "); //whitespace at the last index
            	assertEquals("Correct! So, what kind of fish is this?", getReply(npc));
                break;
            case "clownfish":
            	en.step(player, "clown-fish"); //one unalphanumerical character
            	assertEquals("Correct! So, what kind of fish is this?", getReply(npc));
                break;
            case "surgeonfish":
            	en.step(player, "sergeongfish"); //two words
            	assertEquals("Correct! Congratulations, you have passed the first part of the #exam.", getReply(npc));
            	break;
            	

        }
    }
		}

	}
	



