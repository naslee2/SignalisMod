package data.campaign.econ.impl;

import com.fs.starfarer.api.campaign.SpecialItemData;
import com.fs.starfarer.api.campaign.econ.Industry;
import com.fs.starfarer.api.campaign.econ.InstallableIndustryItemPlugin;
import com.fs.starfarer.api.impl.campaign.econ.impl.BaseInstallableItemEffect;
import com.fs.starfarer.api.impl.campaign.econ.impl.BoostIndustryInstallableItemEffect;
import com.fs.starfarer.api.impl.campaign.econ.impl.InstallableItemEffect;
import com.fs.starfarer.api.impl.campaign.econ.impl.ItemEffectsRepo;
import com.fs.starfarer.api.impl.campaign.ids.Stats;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import java.util.HashMap;
import java.util.Map;
import static com.fs.starfarer.api.impl.campaign.econ.impl.ItemEffectsRepo.*;
import static data.campaign.ids.Eusan_Nation_ItemStrings.EUSAN_FULLRENE_SPOOL;
import static data.campaign.ids.Eusan_Nation_ItemStrings.EUSAN_NANOFORGE;
/**
 * For Eusan Nation's custom colony items!
 * @author Mayu
 */
public class eusan_nation_SpecialItemEffectsRepo {

    public static float EUSAN_FULLERENE_SPOOL_ACCESS_BONUS = 0.25f; // 25%
    public static float EUSAN_NANOFORGE_QUALITY_BONUS = 0.30f; // 30%
    
    public static void addItemEffectsToVanillaRepo() {
        ItemEffectsRepo.ITEM_EFFECTS.putAll(ITEM_EFFECTS);
    }

    public static final Map<String, InstallableItemEffect> ITEM_EFFECTS = new HashMap<String, InstallableItemEffect>() {{

//        put(EUSAN_NANOFORGE, new BoostIndustryInstallableItemEffect(
//                EUSAN_NANOFORGE, 0, 0) {
//
//            public void apply(Industry industry) {
//                super.apply(industry);
//                industry.getMarket().getStats().getDynamic().getMod(Stats.PRODUCTION_QUALITY_MOD)
//                        .modifyFlat("nanoforge", EUSAN_NANOFORGE_QUALITY_BONUS, Misc.ucFirst(spec.getName().toLowerCase()));
//            }
//
//            public void unapply(Industry industry) {
//                super.unapply(industry);
//                industry.getMarket().getStats().getDynamic().getMod(Stats.PRODUCTION_QUALITY_MOD).unmodifyFlat("nanoforge");
//            }
//
//            protected void addItemDescriptionImpl(Industry industry, TooltipMakerAPI text, SpecialItemData data,
//                                                  InstallableIndustryItemPlugin.InstallableItemDescriptionMode mode, String pre, float pad) {
//                String heavyIndustry = "heavy industry ";
//                if (mode == InstallableIndustryItemPlugin.InstallableItemDescriptionMode.MANAGE_ITEM_DIALOG_LIST) {
//                    heavyIndustry = "";
//                }
//                text.addPara(pre + "Increases ship and weapon production quality by %s.",
//                        pad, Misc.getHighlightColor(),
//                        "" + Math.round(EUSAN_NANOFORGE_QUALITY_BONUS * 100f) + "%");
//            }
//        });

        put(EUSAN_NANOFORGE, new BaseInstallableItemEffect(EUSAN_NANOFORGE) {
            @Override
            public void apply(Industry industry) {
                industry.getMarket().getStats().getDynamic().getMod(Stats.PRODUCTION_QUALITY_MOD).modifyFlat(
                        "eusan_nation_nanoforge", EUSAN_NANOFORGE_QUALITY_BONUS, Misc.ucFirst(spec.getName().toLowerCase()));
            }

            @Override
            public void unapply(Industry industry) {
                industry.getMarket().getStats().getDynamic().getMod(Stats.PRODUCTION_QUALITY_MOD).unmodifyFlat("eusan_nation_nanoforge");
            }

            @Override
            protected void addItemDescriptionImpl(Industry industry, TooltipMakerAPI text, SpecialItemData data, InstallableIndustryItemPlugin.InstallableItemDescriptionMode mode, String pre, float pad) {
                text.addPara(pre + "Increases ship and weapon production quality by %s.",
                        pad, Misc.getHighlightColor(), Math.round(EUSAN_NANOFORGE_QUALITY_BONUS * 100f) + "%");
            }

        });

        put(EUSAN_FULLRENE_SPOOL, new BaseInstallableItemEffect(EUSAN_FULLRENE_SPOOL) {
            @Override
            public void apply(Industry industry) {
                industry.getMarket().getAccessibilityMod().modifyFlat(spec.getId(), EUSAN_FULLERENE_SPOOL_ACCESS_BONUS, Misc.ucFirst(spec.getName().toLowerCase()));
            }

            @Override
            public void unapply(Industry industry) {
                industry.getMarket().getAccessibilityMod().unmodifyFlat(spec.getId());
            }

            @Override
            protected void addItemDescriptionImpl(Industry industry, TooltipMakerAPI text, SpecialItemData data, InstallableIndustryItemPlugin.InstallableItemDescriptionMode mode, String pre, float pad) {
                text.addPara(pre + "Increases colony accessibility by %s.",
                        pad, Misc.getHighlightColor(), Math.round(EUSAN_FULLERENE_SPOOL_ACCESS_BONUS * 100f) + "%");
            }

            // You can turn this off for no restrictions whatsoever.
            // Currently off.
            @Override
            public String[] getSimpleReqs(Industry industry) {
                return new String [] {NOT_A_GAS_GIANT, NOT_EXTREME_WEATHER, NOT_EXTREME_TECTONIC_ACTIVITY};
            }
        });

    }};
    
}