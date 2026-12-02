package data.campaign.intel;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.util.Misc;
import java.util.ArrayList;
import java.util.List;
//import org.apache.log4j.Logger;
/**
 *
 * @author Homete | Modified by Mayu
 *
 * Basically, call the class and the void for example: (Eusan_Nation_MessageIntel arianeMessage_neuroRepo)
 */
public class Eusan_Nation_MessageIntel {

    //static Logger logger = Global.getLogger(Eusan_Nation_MessageIntel.class);
    static String messageIntel_header = "Message from Ariane";
    static String messageIntel_line1 = "\"I sent word to our agent on Vineta. He is expecting you. " +
            "If you succeed in this very simple task, the Nation will be grateful of course.\"";

    // Old and original version
//    public static void arianeMessage_neuroRepo(){
//        if (Global.getSector().getMemoryWithoutUpdate().getBoolean("$officeryeong_neuralrepositorystart")){
//           //logger.info("Logger active. Report MessageIntel is: " + "true@!");
//           MessageIntel arianeMessage_neuroRepo_a = new MessageIntel(messageIntel_header,Misc.getBasePlayerColor());
//
//           arianeMessage_neuroRepo_a.setIcon("graphics/portraits/eusan_nation_officer_yeong.png");
//           arianeMessage_neuroRepo_a.addLine(messageIntel_line1);
//           Global.getSector().getIntelManager().addIntel(arianeMessage_neuroRepo_a);
//
//           //todo: override .createSmallDescription()
//        }
//    }

    // OFFICER_YEONG_NEURALREPOSITORY_QUEST
    public static void arianeMessage_neuroRepo(PersonAPI person) {
        //Color col = Global.getSector().getFaction("eusan_nation").getColor();

        // Optional message here.
        Global.getSector().getCampaignUI().addMessage("You have received a notification from Ariane Yeong.");

        // Ariane's message.
        List<String> desc_ariane = new ArrayList<>();
        // The text header goes here:
        desc_ariane.add(messageIntel_line1);

        // Extra text here, if you want.
        // desc_ariane.add("Placeholder extra text.");

        Eusan_Nation_StoryIntelHandler arianeMessage_neuroRepo_a = new Eusan_Nation_StoryIntelHandler(
                Global.getSector().getEntityById("eusan_nation_vineta"),
                "eusan_nation",
                desc_ariane,
                "$metOfficerYeong"
        );

        // The text header goes here:
        arianeMessage_neuroRepo_a.setTitle(messageIntel_header);
        //

        arianeMessage_neuroRepo_a.addLine("\"Meet up with our agent at Vineta. Do not make him wait that long.\"");
        arianeMessage_neuroRepo_a.setNew(true);
        arianeMessage_neuroRepo_a.setImportant(true);

        /// Removable if needed.
        arianeMessage_neuroRepo_a.setPostingLocation(Global.getSector().getEntityById("eusan_nation_vineta"));
        ///

        arianeMessage_neuroRepo_a.setIcon(person.getPortraitSprite());
        arianeMessage_neuroRepo_a.setExtraImage(person.getPortraitSprite());
        arianeMessage_neuroRepo_a.setPerson(person);

        //arianeMessage_neuroRepo_a.setPerson(Global.getSector().getImportantPeople().getPerson("eusan_nation_test"));

        Global.getSector().getIntelManager().addIntel(arianeMessage_neuroRepo_a);
    }


    /// Sample here, if you want to make another intel for other things such as missions or interactions
    // PENROSE RECOVERY 1
    public static void arianeMessage_penroseRecoveryQuest1(PersonAPI person) {
        // Optional mem gates here
//        if (Global.getSector().getCharacterData().getMemoryWithoutUpdate().getBoolean("$eusan_nation_neuralrepo_returnInfo")){
//            return;
//        }
//        Global.getSector().getCharacterData().getMemoryWithoutUpdate().set("$eusan_nation_neuralrepo_returnInfo", true);
        //

        // Color col = Global.getSector().getFaction("eusan_nation").getColor();
        // Optional message here - you can edit the color of this text as you can see right below.
        Global.getSector().getCampaignUI().addMessage("You have received a notification from Ariane Yeong.", Misc.getGrayColor());

        // Ariane's message.
        List<String> desc_ariane = new ArrayList<>();

        // The text header goes here:
        desc_ariane.add(messageIntel_line1);

        // Extra text here - this will appear below the message above.
        // desc_ariane.add("Placeholder extra text.");

        Eusan_Nation_StoryIntelHandler arianeMessage_penroseRecoveryQuest1 = new Eusan_Nation_StoryIntelHandler(
                Global.getSector().getEntityById("eusan_nation_heimat"),
                "eusan_nation",
                desc_ariane,
                "$metOfficerYeong"
        );

        // The text header goes here:
        arianeMessage_penroseRecoveryQuest1.setTitle(messageIntel_header);
        //
        arianeMessage_penroseRecoveryQuest1.addLine("\"Placeholder text that pops out in the campaign layer.\"");
        arianeMessage_penroseRecoveryQuest1.setNew(true);
        arianeMessage_penroseRecoveryQuest1.setImportant(true);

        /// Possible to omit this if needed!
        // arianeMessage_penroseRecoveryQuest1.setPostingLocation(Global.getSector().getEntityById("eusan_nation_vineta"));
        ///

        arianeMessage_penroseRecoveryQuest1.setIcon(person.getPortraitSprite());
        arianeMessage_penroseRecoveryQuest1.setExtraImage(person.getPortraitSprite());
        arianeMessage_penroseRecoveryQuest1.setPerson(person);

        Global.getSector().getIntelManager().addIntel(arianeMessage_penroseRecoveryQuest1);
    }

}