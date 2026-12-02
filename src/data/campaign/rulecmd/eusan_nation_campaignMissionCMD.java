package data.campaign.rulecmd;

import com.fs.starfarer.api.campaign.InteractionDialogAPI;
import com.fs.starfarer.api.campaign.rules.MemoryAPI;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.rulecmd.BaseCommandPlugin;
import com.fs.starfarer.api.util.Misc;
import data.campaign.intel.Eusan_Nation_MessageIntel;
import java.util.List;
import java.util.Map;
/**
 *
 * @author Mayu
 */
public class eusan_nation_campaignMissionCMD extends BaseCommandPlugin{

    @Override
    public boolean execute(String ruleId, InteractionDialogAPI dialog, List<Misc.Token> params, Map<String, MemoryAPI> memoryMap) {
        String command = params.get(0).getString(memoryMap);

        if (command.equals("ArianeMessageNeuroRepo")) {
            PersonAPI person = dialog.getInteractionTarget().getActivePerson();

            Eusan_Nation_MessageIntel.arianeMessage_neuroRepo(person);
        }

        /// Below is the format you can use in rules.csv and this is also not limited to missions but other NPC interactions as well.
//        if (command.equals("ArianeMessagePenroseRecoveryQuest1")) {
//            PersonAPI person = dialog.getInteractionTarget().getActivePerson();
//
//            Eusan_Nation_MessageIntel.arianeMessage_neuroRepo(person);
//        }

        /// Sample ruleCMD and unused. Use this as a basis.
//        if (command.equals("HasEusanNationCommission")) {
//            String commissioningFaction = Misc.getCommissionFactionId();
//
//            if (commissioningFaction == null) {
//                return false;
//            }
//
//            if (commissioningFaction.equals("eusan_nation")) {
//                return true;
//            }
//        }

        /// Dito.
//        if (command.equals("FactionMaxRep")) {
//            FactionAPI faction = Global.getSector().getFaction("eusan_nation");
//
//            if (faction.getRelToPlayer().getRepInt() >= 100) {
//                return true;
//            }
//            else {
//                return false;
//            }
//        }

        return true;
    }
    
}