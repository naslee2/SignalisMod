package data.scripts.systems;

import java.awt.Color;
import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.CustomCampaignEntityAPI;
import com.fs.starfarer.api.campaign.JumpPointAPI;
import com.fs.starfarer.api.campaign.PlanetAPI;
import com.fs.starfarer.api.campaign.SectorAPI;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.campaign.StarSystemAPI;
import com.fs.starfarer.api.impl.campaign.econ.RecentUnrest;
import com.fs.starfarer.api.impl.campaign.ids.*;
import com.fs.starfarer.api.impl.campaign.procgen.NebulaEditor;
import com.fs.starfarer.api.impl.campaign.procgen.ProcgenUsedNames;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.impl.campaign.terrain.HyperspaceTerrainPlugin;
import com.fs.starfarer.api.util.Misc;
import com.fs.starfarer.api.impl.MusicPlayerPluginImpl;


public class Eusan_Nation_System {

    public void generate(SectorAPI sector){
        StarSystemAPI system = sector.createStarSystem("Alatyr");
        system.getLocation().set(-13640, 8415);
        system.setBackgroundTextureFilename("graphics/backgrounds/alatyr_background.png");
        float tarrif_rate = 0.15f;
    
        PlanetAPI signalisStar = system.initStar("Die Sonne", "star_yellow", 650f, 450); //initStar( Unique starId, planet type from planets.json, radius, corona radius from star edge)
        system.addCorona(signalisStar, 250f, 5f, 2f, 2f); //addCorona(SectorEntityToken star, float extraRadius, float windBurnLevel, float flareProbability, float crLossMult)

        system.getMemoryWithoutUpdate().set(MusicPlayerPluginImpl.MUSIC_SET_MEM_KEY,"electrictrojan_system_ambient");
        
        //Stable Location 1, 2 and 3
        SectorEntityToken relay_eusan = system.addCustomEntity("signalisStar_loc1", "Comm Relay 3NO", "comm_relay", "eusan_nation"); //3NO means 3 Note Oddity Number Stations
        SectorEntityToken loc2 = system.addCustomEntity("signalisStar_loc2", "Sensor Array Six", "sensor_array_makeshift", "eusan_nation"); //6 is the magic number
        SectorEntityToken loc3 = system.addCustomEntity("signalisStar_loc3", "Nav Buoy 84-21-A", "nav_buoy", "eusan_nation"); //Date when Falke became ill

        //Setting stable locations setCircularOrbitPointingDown(location/star/planet, angle, orbit raidus/range, orbit period)
        relay_eusan.setCircularOrbitPointingDown(signalisStar, 40f, 4200f, 220f);
        loc2.setCircularOrbitPointingDown(signalisStar, 310f, 7000f, 235f);
        loc3.setCircularOrbitPointingDown(signalisStar, 178f, 16300f, 921f);
        
        //-BUYAN - Toxic World-
        PlanetAPI buyan = system.addPlanet("eusan_nation_buyan", signalisStar , "Buyan", "toxic", 30f, 170f, 2100f, 225f);
        ProcgenUsedNames.notifyUsed("Buyan");
        buyan.setFaction(Factions.PIRATES);
        buyan.setCustomDescriptionId("eusan_nation_buyan_planet");
        buyan.setInteractionImage("illustrations", "buyan_market");
    
        MarketAPI buyan_market = Global.getFactory().createMarket("buyan_market", buyan.getName(), 5);
        buyan_market.setPrimaryEntity(buyan);
        buyan.setMarket(buyan_market);
        buyan_market.setFactionId(Factions.PIRATES);
        buyan_market.addCondition(Conditions.POPULATION_5);
        buyan_market.addCondition(Conditions.TOXIC_ATMOSPHERE);
        buyan_market.addCondition(Conditions.RARE_ORE_MODERATE);
        buyan_market.addCondition(Conditions.ORE_MODERATE);
        buyan_market.addCondition(Conditions.HOT);
        buyan_market.addCondition(Conditions.ORGANICS_COMMON);
        buyan_market.addCondition(Conditions.VOLATILES_DIFFUSE);
        buyan_market.addCondition(Conditions.RUINS_EXTENSIVE);
        buyan_market.addCondition("eusan_nation_protektor_cadres");
        buyan_market.addIndustry(Industries.POPULATION);
        buyan_market.addIndustry(Industries.WAYSTATION);
        buyan_market.addIndustry(Industries.MINING);
        buyan_market.addIndustry(Industries.REFINING);
        buyan_market.addIndustry(Industries.MEGAPORT);
        buyan_market.addIndustry(Industries.HEAVYBATTERIES);
        buyan_market.addIndustry(Industries.PATROLHQ);
        buyan_market.addIndustry(Industries.BATTLESTATION);
        buyan_market.addSubmarket(Submarkets.SUBMARKET_OPEN);
        buyan_market.addSubmarket(Submarkets.SUBMARKET_BLACK);
        buyan_market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        buyan_market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        buyan_market.getTariff().setBaseValue(tarrif_rate);
        sector.getEconomy().addMarket(buyan_market, false);

        //System Gate
        CustomCampaignEntityAPI signalis_system_gate = system.addCustomEntity("alatyr_gate", "Alatyr Gate", "inactive_gate", null);
        signalis_system_gate.setCircularOrbit(signalisStar, 347f, 2950f, 280f);

        //-VINETA AND THE SHATTERED MOON AND DEBRIS RING-Terran world? Water World?
        PlanetAPI vineta = system.addPlanet("eusan_nation_vineta", signalisStar, "Vineta", "flooded_world", 88f, 190f, 5000f, 360f);
        ProcgenUsedNames.notifyUsed("Vineta");
        vineta.setFaction("eusan_nation");
        vineta.getSpec().setTexture(Global.getSettings().getSpriteName("planets","vineta_planet"));
        vineta.getSpec().setGlowTexture(Global.getSettings().getSpriteName("hab_glows", "vineta_habglows"));
        vineta.getSpec().setCloudTexture(Global.getSettings().getSpriteName("cloud_layer", "vineta_clouds"));
        vineta.setCustomDescriptionId("eusan_nation_vineta_planet");
        vineta.setInteractionImage("illustrations", "vineta_market");
        vineta.applySpecChanges();

        MarketAPI vineta_market = Global.getFactory().createMarket("vineta_market", vineta.getName(), 6);
        vineta_market.setPrimaryEntity(vineta);
        vineta.setMarket(vineta_market);
        vineta_market.setFactionId("eusan_nation");
        vineta_market.addCondition(Conditions.POPULATION_6);
        vineta_market.addCondition(Conditions.HABITABLE);
        vineta_market.addCondition(Conditions.MILD_CLIMATE);
        vineta_market.addCondition(Conditions.RUINS_EXTENSIVE);
        vineta_market.addCondition(Conditions.ORE_MODERATE);
        vineta_market.addCondition(Conditions.ORGANICS_ABUNDANT);
        vineta_market.addCondition(Conditions.FARMLAND_ADEQUATE);
        vineta_market.addCondition("eusan_nation_protektor_cadres");
        vineta_market.addIndustry(Industries.POPULATION);
        vineta_market.addIndustry(Industries.MEGAPORT);
        vineta_market.addIndustry(Industries.FARMING);
        vineta_market.addIndustry(Industries.MINING);
        vineta_market.addIndustry(Industries.LIGHTINDUSTRY);
        vineta_market.addIndustry(Industries.HEAVYBATTERIES);
        vineta_market.addIndustry(Industries.WAYSTATION);
        vineta_market.addIndustry(Industries.PATROLHQ);
        vineta_market.addIndustry("eusan_nation_station2");
        vineta_market.addIndustry("eusan_nation_defense_coordination_center");
        //vineta_market.addSubmarket(Submarkets.SUBMARKET_OPEN);
        vineta_market.addSubmarket("eusan_nation_open_market");
        vineta_market.addSubmarket(Submarkets.SUBMARKET_BLACK);
        vineta_market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        vineta_market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        vineta_market.getTariff().setBaseValue(tarrif_rate);
        sector.getEconomy().addMarket(vineta_market, false);

        PlanetAPI shattered_moon = system.addPlanet("eusan_nation_shattered_moon", vineta, "Shattered Moon", "barren", 270f, 90f, 750f, 51f);
        shattered_moon.getMarket().addCondition(Conditions.LOW_GRAVITY);
        shattered_moon.getMarket().addCondition(Conditions.NO_ATMOSPHERE);
        shattered_moon.getMarket().addCondition(Conditions.METEOR_IMPACTS);
        shattered_moon.getMarket().addCondition(Conditions.RUINS_WIDESPREAD);
        shattered_moon.getMarket().setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        shattered_moon.setCustomDescriptionId("eusan_nation_shattered_moon");

        system.addAsteroidBelt(vineta, 400, 740f, 256f, 300f, 305f, Terrain.ASTEROID_BELT, "Asteroid Ring");
        system.addRingBand(vineta, "misc", "rings_asteroids0", 256f, 3, Color.gray, 256f, 740f, 305f);

        //Wrecked Station related to Vineta
        CustomCampaignEntityAPI wrecked_station = system.addCustomEntity("eusan_nation_wrecked_station", "Abandoned Orbital Complex Six", "station_side02", "neutral");
        wrecked_station.setCircularOrbitPointingDown(vineta, 45f, 900f, 55f);
        wrecked_station.setInteractionImage("illustrations", "abandoned_station2");
        wrecked_station.setCustomDescriptionId("eusan_nation_wrecked_station");
        Misc.setAbandonedStationMarket("eusan_nation_wrecked_station_market", wrecked_station);
        
        //Inner Jump Point related to Vineta
        JumpPointAPI innerJumpPoint = Global.getFactory().createJumpPoint("alatyr_jump_point", "Inner Jump Point");
        innerJumpPoint.setCircularOrbit(signalisStar, 266, 3200f, 296f);
        innerJumpPoint.setRelatedPlanet(vineta);
        system.addEntity(innerJumpPoint);

        //-KITEZH - Arid World-
        PlanetAPI kitezh = system.addPlanet("eusan_nation_kitezh", signalisStar, "Kitezh", "arid", 310f, 120f, 7000f, 687f);
        ProcgenUsedNames.notifyUsed("Kitezh");
        kitezh.setFaction("eusan_nation");
        kitezh.setCustomDescriptionId("eusan_nation_kitezh_planet");
        kitezh.getSpec().setTexture(Global.getSettings().getSpriteName("planets","kitezh_planet"));
        kitezh.getSpec().setGlowTexture(Global.getSettings().getSpriteName("hab_glows", "kitezh_habglows"));
        //kitezh.getSpec().setCloudTexture(Global.getSettings().getSpriteName("cloud_layer", ""));
        kitezh.setInteractionImage("illustrations", "kitezh_market");
        kitezh.applySpecChanges();

        MarketAPI kitezh_market = Global.getFactory().createMarket("kitezh_market", kitezh.getName(), 5);
        kitezh_market.setPrimaryEntity(kitezh);
        kitezh.setMarket(kitezh_market);
        kitezh_market.setFactionId("eusan_nation");
        kitezh_market.addCondition(Conditions.POPULATION_5);
        kitezh_market.addCondition(Conditions.HABITABLE);
        kitezh_market.addCondition(Conditions.FARMLAND_ADEQUATE);
        kitezh_market.addCondition(Conditions.ORE_MODERATE);
        kitezh_market.addCondition(Conditions.RARE_ORE_MODERATE);
        kitezh_market.addCondition(Conditions.LOW_GRAVITY);
        kitezh_market.addCondition("eusan_nation_protektor_cadres");
        RecentUnrest.get(kitezh_market).add(18, "Protests against the Nation");
        kitezh_market.addIndustry(Industries.FARMING);
        kitezh_market.addIndustry(Industries.MINING);
        kitezh_market.addIndustry(Industries.REFINING);
        kitezh_market.addIndustry(Industries.POPULATION);
        kitezh_market.addIndustry(Industries.WAYSTATION);
        kitezh_market.addIndustry(Industries.SPACEPORT);
        kitezh_market.addIndustry(Industries.PATROLHQ);
        kitezh_market.addIndustry(Industries.GROUNDDEFENSES);
        kitezh_market.addIndustry("eusan_nation_station2");
        //kitezh_market.addSubmarket(Submarkets.SUBMARKET_OPEN);
        kitezh_market.addSubmarket("eusan_nation_open_market");
        kitezh_market.addSubmarket(Submarkets.SUBMARKET_BLACK);
        kitezh_market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        kitezh_market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        kitezh_market.getTariff().setBaseValue(tarrif_rate);
        sector.getEconomy().addMarket(kitezh_market, false);

        //-AsteroidBelt- //starsector-core\graphics\planets
        system.addAsteroidBelt(signalisStar, 1000, 8000f, 256f, 300f, 350f, Terrain.ASTEROID_BELT, "Asteroid Ring");
        system.addRingBand(signalisStar, "misc", "rings_dust0", 256f, 0, Color.gray, 256f, 8200f, 400f);
        system.addRingBand(signalisStar, "misc", "rings_asteroids0", 256f, 0, Color.gray, 256f, 8000f, 400f);
        system.addRingBand(signalisStar, "misc", "rings_dust0", 256f, 2, Color.gray, 256f, 7800f, 400f);

        //-GAS GIANT 1, DUST RINGS AND ROTFRONT-
        PlanetAPI gas_giant1 = system.addPlanet("eusan_nation_gas_giant1", signalisStar, "Jove", "gas_giant", 234f, 400f, 9500f, 4330f);
        gas_giant1.getSpec().setTexture(Global.getSettings().getSpriteName("planets","gas_giant1"));
        gas_giant1.getMarket().addCondition(Conditions.DENSE_ATMOSPHERE);
        gas_giant1.getMarket().addCondition(Conditions.VOLATILES_TRACE);
        gas_giant1.getMarket().addCondition(Conditions.HIGH_GRAVITY);
        gas_giant1.applySpecChanges();
        gas_giant1.getMarket().setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        gas_giant1.setCustomDescriptionId("eusan_nation_gas_giant1_planet");

        PlanetAPI rotfront = system.addPlanet("eusan_nation_rotfront", gas_giant1, "Rotfront", "tundra", 0f, 90f, 800f, 22f);
        rotfront.setFaction("eusan_nation");
        rotfront.setCustomDescriptionId("eusan_nation_rotfront_planet");
        rotfront.setInteractionImage("illustrations", "rotfront_market");
        rotfront.getSpec().setTexture(Global.getSettings().getSpriteName("planets","rotfront_planet"));
        rotfront.getSpec().setGlowTexture(Global.getSettings().getSpriteName("hab_glows","rotfront_habglows"));
        rotfront.applySpecChanges();

        MarketAPI rotfront_market = Global.getFactory().createMarket("rotfront_market", rotfront.getName(), 6);
        rotfront_market.setPrimaryEntity(rotfront);
        rotfront.setMarket(rotfront_market);
        rotfront_market.setFactionId("eusan_nation");
        rotfront_market.addCondition(Conditions.POPULATION_6);
        rotfront_market.addCondition(Conditions.HABITABLE);
        rotfront_market.addCondition(Conditions.COLD);
        rotfront_market.addCondition(Conditions.FARMLAND_POOR);
        rotfront_market.addCondition(Conditions.ORGANICS_COMMON);
        rotfront_market.addCondition(Conditions.ORE_SPARSE);
        rotfront_market.addCondition(Conditions.LOW_GRAVITY);
        rotfront_market.addCondition(Conditions.LARGE_REFUGEE_POPULATION);
        rotfront_market.addCondition("eusan_nation_protektor_cadres");
        rotfront_market.addIndustry(Industries.POPULATION);
        rotfront_market.addIndustry(Industries.MEGAPORT);
        rotfront_market.addIndustry(Industries.WAYSTATION);
        rotfront_market.addIndustry(Industries.FARMING);
        rotfront_market.addIndustry(Industries.MINING);
        rotfront_market.addIndustry(Industries.LIGHTINDUSTRY);
        rotfront_market.addIndustry(Industries.REFINING);
        rotfront_market.addIndustry(Industries.PATROLHQ);
        rotfront_market.addIndustry(Industries.HEAVYBATTERIES);
        rotfront_market.addIndustry("eusan_nation_station2");
        rotfront_market.addIndustry("eusan_nation_Rotfront_Array");
        rotfront_market.addIndustry("eusan_nation_VEB_rotfront_hydroponik");
        //rotfront_market.addSubmarket(Submarkets.SUBMARKET_OPEN);
        rotfront_market.addSubmarket("eusan_nation_open_market");
        rotfront_market.addSubmarket(Submarkets.SUBMARKET_BLACK);
        rotfront_market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        rotfront_market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        rotfront_market.getTariff().setBaseValue(tarrif_rate);
        sector.getEconomy().addMarket(rotfront_market, true);

        system.addRingBand(gas_giant1, "misc", "rings_dust0", 256f, 2, Color.white, 256f, 1000f, 300f);
        
        //-GAS GIANT 2, PRETTY RINGS AND HEIMAT-
        PlanetAPI gas_giant2 = system.addPlanet("eusan_nation_gas_giant2", signalisStar, "Saturnus", "gas_giant", 90f, 370f, 13200f, 1076f);
        gas_giant2.getSpec().setTexture(Global.getSettings().getSpriteName("planets","gas_giant2"));
        gas_giant2.getMarket().addCondition(Conditions.DENSE_ATMOSPHERE);
        gas_giant2.getMarket().addCondition(Conditions.VOLATILES_TRACE);
        gas_giant2.getMarket().addCondition(Conditions.HIGH_GRAVITY);
        gas_giant2.getMarket().setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        gas_giant2.applySpecChanges();
        gas_giant2.setCustomDescriptionId("eusan_nation_gas_giant2_planet");

        PlanetAPI heimat = system.addPlanet("eusan_nation_heimat", gas_giant2, "Heimat", "toxic", 50f, 90f, 1100f, 56f);
        heimat.setFaction("eusan_nation");
        heimat.setCustomDescriptionId("eusan_nation_heimat_planet");
        heimat.setInteractionImage("illustrations", "heimat_market");

        MarketAPI heimat_market = Global.getFactory().createMarket("heimat_market", heimat.getName(), 6);
        heimat_market.setPrimaryEntity(heimat);
        heimat.setMarket(heimat_market);
        heimat_market.setFactionId("eusan_nation");
        heimat_market.addCondition(Conditions.POPULATION_6);
        heimat_market.addCondition(Conditions.ORGANICS_PLENTIFUL);
        heimat_market.addCondition(Conditions.VOLATILES_DIFFUSE);
        heimat_market.addCondition(Conditions.ORE_SPARSE);
        heimat_market.addCondition(Conditions.RARE_ORE_SPARSE);
        heimat_market.addCondition(Conditions.LOW_GRAVITY);
        heimat_market.addCondition(Conditions.TOXIC_ATMOSPHERE);
        heimat_market.addCondition(Conditions.REGIONAL_CAPITAL); //need to change to Headquarters condition when implemented in future Starsector versions
        heimat_market.addCondition("eusan_nation_herz_der_revolution");
        heimat_market.addIndustry(Industries.MINING);
        heimat_market.addIndustry(Industries.FUELPROD);
        heimat_market.addIndustry(Industries.ORBITALWORKS);
        heimat_market.addIndustry(Industries.HIGHCOMMAND);
        heimat_market.addIndustry(Industries.MEGAPORT);
        heimat_market.addIndustry(Industries.WAYSTATION);
        heimat_market.addIndustry(Industries.HEAVYBATTERIES);
        heimat_market.addIndustry(Industries.POPULATION);
        heimat_market.getIndustry(Industries.POPULATION).setImproved(true);
        heimat_market.addIndustry("eusan_nation_aeonHQ");
        heimat_market.addIndustry("eusan_nation_station3");
        //heimat_market.addSubmarket(Submarkets.SUBMARKET_OPEN);
        heimat_market.addSubmarket("eusan_nation_open_market");
        heimat_market.addSubmarket(Submarkets.SUBMARKET_BLACK);
        heimat_market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        heimat_market.addSubmarket(Submarkets.GENERIC_MILITARY);
        heimat_market.addSubmarket("eusan_nation_volksmarine_market");
        heimat_market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        heimat_market.getTariff().setBaseValue(tarrif_rate);
        sector.getEconomy().addMarket(heimat_market, true);

        system.addRingBand(gas_giant2, "misc", "rings_special0", 256f, 0, Color.white, 256f, 500f, 60f);
        system.addRingBand(gas_giant2, "misc", "rings_special0", 256f, 1, Color.white, 256f, 700f, 60f);
        
        //-LENG-
        PlanetAPI leng = system.addPlanet("eusan_nation_leng", signalisStar, "Leng", "barren", 180, 80f, 15100f, 3050f);
        ProcgenUsedNames.notifyUsed("Leng");
        leng.setFaction("eusan_nation");
        leng.setCustomDescriptionId("eusan_nation_leng_planet");
        leng.setInteractionImage("illustrations", "leng_market");

        MarketAPI leng_market = Global.getFactory().createMarket("leng_market", leng.getName(), 5);
        leng_market.setPrimaryEntity(leng);
        leng.setMarket(leng_market);
        leng_market.setFactionId("eusan_nation");
        leng_market.addCondition(Conditions.POPULATION_5);
        leng_market.addCondition(Conditions.COLD);
        leng_market.addCondition(Conditions.LOW_GRAVITY);
        leng_market.addCondition(Conditions.ORE_ABUNDANT);
        leng_market.addCondition(Conditions.NO_ATMOSPHERE);
        leng_market.addCondition(Conditions.RARE_ORE_MODERATE);
        leng_market.addCondition("eusan_nation_protektor_cadres");
        leng_market.addIndustry(Industries.SPACEPORT);
        leng_market.addIndustry(Industries.WAYSTATION);
        leng_market.addIndustry(Industries.GROUNDDEFENSES);
        leng_market.addIndustry(Industries.POPULATION);
        leng_market.addIndustry(Industries.MINING);
        leng_market.addIndustry(Industries.REFINING);
        leng_market.addIndustry(Industries.HEAVYINDUSTRY);
        leng_market.addIndustry(Industries.PATROLHQ);
        leng_market.addIndustry(Industries.ORBITALSTATION);
        leng_market.addIndustry("eusan_nation_aeon_facility");
        //leng_market.addSubmarket(Submarkets.SUBMARKET_OPEN);
        leng_market.addSubmarket("eusan_nation_open_market");
        leng_market.addSubmarket(Submarkets.SUBMARKET_BLACK);
        leng_market.addSubmarket(Submarkets.SUBMARKET_STORAGE);
        leng_market.setSurveyLevel(MarketAPI.SurveyLevel.FULL);
        leng_market.getTariff().setBaseValue(tarrif_rate);
        sector.getEconomy().addMarket(leng_market, true);

        cleanup(system); 
    }
    
    //Jump point generator
    void cleanup(StarSystemAPI system) {
        system.autogenerateHyperspaceJumpPoints(true, true);

        HyperspaceTerrainPlugin plugin = (HyperspaceTerrainPlugin) Misc.getHyperspaceTerrain().getPlugin();
        NebulaEditor editor = new NebulaEditor(plugin);
        float minRadius = plugin.getTileSize() * 2f;

        float radius = system.getMaxRadiusInHyperspace();
        editor.clearArc(system.getLocation().x, system.getLocation().y, 0, radius + minRadius * 0.5f, 0, 360f);
        editor.clearArc(system.getLocation().x, system.getLocation().y, 0, radius + minRadius, 0, 360f, 0.25f);
    }

}