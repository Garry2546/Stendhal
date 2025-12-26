/* $Id$ */
/***************************************************************************
 *                   (C) Copyright 2003-2010 - Stendhal                    *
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

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import games.stendhal.common.Direction;
import games.stendhal.server.core.config.ZoneConfigurator;
import games.stendhal.server.core.engine.StendhalRPZone;
import games.stendhal.server.core.pathfinder.FixedPath;
import games.stendhal.server.core.pathfinder.Node;
import games.stendhal.server.entity.npc.SpeakerNPC;
import games.stendhal.server.entity.npc.behaviour.adder.ProducerAdder;
import games.stendhal.server.entity.npc.behaviour.impl.ProducerBehaviour;

/**
 * NPC who makes eggPie.
 *
 * @author Geetinder Singh
 */
public class SwedishChefNPC implements ZoneConfigurator {
	/**
	 * Configure a zone.
	 *
	 * @param	zone		The zone to be configured.
	 * @param	attributes	Configuration attributes.
	 */
	@Override
	public void configureZone(final StendhalRPZone zone, final Map<String, String> attributes) {
		buildNPC(zone);
	}

	private void buildNPC(final StendhalRPZone zone) {
		final SpeakerNPC npc = new SpeakerNPC("SwedishChef") {

			@Override
			protected void createPath() {
				final List<Node> nodes = new LinkedList<Node>();
				setPath(new FixedPath(nodes, true));
			}

			@Override
			protected void createDialog() {
				addJob("Hi I am Chef from sweden, I can cook you a #eggPie if you like.");
				addHelp("I find a lovely #eggPie sorts out all my problems.");
				addOffer("I will #bake you a fluffy #eggPie, if you like.");
				addQuest("You can talk to the Chef in the bakery, see what quests he gives you.");
				addGoodbye("Bye, See you later.");

				final Map<String, Integer> requiredResources = new TreeMap<String, Integer>();
				requiredResources.put("milk", 1);
				requiredResources.put("flour", 1);
				requiredResources.put("egg", 2);

				final ProducerBehaviour behaviour = new ProducerBehaviour("chef_bake_pie",
						"bake", "eggPie", requiredResources, 1 * 60); // say bake to cook eggPie and when npc asks do you have all items say yes

				new ProducerAdder().addProducer(this, behaviour,
						"Hallo! Glad to see you in my kitchen where I bake new food items.");
			}
		};
		npc.setDescription("You see Sweden Chef. He wears a cute swedish chef hat.");
		npc.setEntityClass("hotelchefnpc");
		npc.setDirection(Direction.DOWN);                            
		npc.setPosition(9, 8);
		npc.setVisibility(0); // to make the chef visible admin need to use "/alter SwedishChef set visibility 100" 
		zone.add(npc);
	}
}
