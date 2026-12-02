package data.campaign.intel;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.characters.PersonAPI;
import com.fs.starfarer.api.impl.campaign.intel.MessageIntel;
import com.fs.starfarer.api.impl.campaign.procgen.Constellation;
import com.fs.starfarer.api.ui.LabelAPI;
import com.fs.starfarer.api.ui.SectorMapAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Mayu
 */
public class Eusan_Nation_StoryIntelHandler extends MessageIntel {

    public Eusan_Nation_StoryIntelHandler(SectorEntityToken ent, String faction, List<String> descriptions, String mem) {
        planet = ent;
        this.faction = faction;
        this.descriptions = descriptions;
        memoryTrigger = mem;
    }

    public static class MessageLineData {
            protected String text;
            protected Color color;
            protected String[] highlights;
            protected Color[] colors;

            public MessageLineData(String text) {
                this(text, null, null, (Color[])null);
            }

            public MessageLineData(String text, Color color) {
                this(text, color, null, (Color[])null);
            }

            public MessageLineData(String text, Color color, String[] highlights, Color... colors) {
                this.text = text;
                this.color = color;
                this.highlights = highlights;
                this.colors = colors;
            }
    }

    protected String icon;
    protected String sound;
    public SectorEntityToken planet;
    public String faction;
    public List<String> descriptions;
    public String extraImage = "";
    PersonAPI person = null;
    public boolean isPotentialContact = true;
    public String memoryTrigger = "";
    public String title = "";
    protected boolean mustRemove = false;
    protected List<MessageLineData> lines = new ArrayList<>();
    public float daysTillExpire;
    public boolean doesExpire = false;

    public void setDaysTillExpire(float daysTillExpire) {
        this.daysTillExpire = daysTillExpire;
        doesExpire = true;
    }

    public void doStuffOnExpire() {
    }

    public void clearLines(){
        lines.clear();
    }

    public void setPlanet(SectorEntityToken ent) {
        planet = ent;
    }

    public void setExtraImage(String i) {
        extraImage = i;
    }

    public void setPotentialContract(boolean b) {
        isPotentialContact = b;
    }

    public void setPerson(PersonAPI person) {
        this.person = person;
    }

    public void setTitle(String t) {
        title = t;
    }

    @Override
    public SectorEntityToken getMapLocation(SectorMapAPI map) {
        Constellation c = planet.getConstellation();

        SectorEntityToken entity = null;

        if (c != null && map != null) {
            entity = map.getConstellationLabelEntity(c);
        }

        if (entity == null) {
            entity = planet;
        }

        return entity;
    }

    @Override
    protected String getName() {
        if (!title.isEmpty()) {
            return title;
        }

        return null;
    }

    @Override
    public void addLine(String text) {
        addLine(text, null, null, (Color []) null);
    }

    @Override
    public void addLine(String text, Color color) {
        addLine(text, color, null, (Color []) null);
    }

    @Override
    public void addLine(String text, Color color, String [] highlights, Color ... colors) {
        MessageLineData line = new MessageLineData(text, color, highlights, colors);
        this.lines.add(line);
    }

    @Override
    public Color getTitleColor(ListInfoMode mode) {
        return Global.getSector().getFaction("eusan_nation").getColor();
    }

    @Override
    public void createIntelInfo(TooltipMakerAPI info, ListInfoMode mode) {
        //Color h = Misc.getHighlightColor();
        Color g = Misc.getGrayColor();
        Color ct = getTitleColor(mode);
        float pad = 3f;
        //float opad = 10f;

        info.addPara(getName(), ct, 0f);
        boolean first = true;

        for (MessageLineData line : lines) {
            Color c = line.color;
            if (c == null) {
                c = g;
            }

            float currPad = pad;
            if (first) {
                currPad = 3f;
            }

            if (line.highlights != null) {
                LabelAPI label = info.addPara(line.text, currPad, c, c, line.highlights);
                label.setHighlight(line.highlights);
                label.setHighlightColors(line.colors);
            }
            else {
                info.addPara(line.text, c, currPad);
            }

            if (!first) {
                pad = 0f;
            }

            first = false;
        }
    }

    @Override
    public void advance(float amount) {
        super.advance(amount);
    }

    @Override
    protected void advanceImpl(float amount) {
        if (doesExpire) {
            daysTillExpire-=Global.getSector().getClock().convertToDays(amount);

            if (daysTillExpire<=0) {
                doesExpire = false;

                doStuffOnExpire();
            }
        }

        super.advanceImpl(amount);
    }

    @Override
    public void createSmallDescription(TooltipMakerAPI info, float width, float height) {
        float opad = 10f;
        //float opad2 = 5f;
        Color col = Global.getSector().getFaction("eusan_nation").getColor();

        if (person == null) {
            info.addImage(Global.getSector().getFaction(faction).getLogo(), width, 128, opad);
        }
        else {
            info.addTitle(person.getRank() + " "+person.getNameString(), col);

            // In the event of that person has a different faction, use the if statement.
            // Saved for special NPCs.
            // Examples are down below, commented it for now:
//            if (person.getId().equals("eusan_nation_special_agent")) {
//                info.addImages(width, 128, opad, opad, Global.getSector().getFaction("eusan_nation_vineta").getLogo(), person.getPortraitSprite());
//            }
//            else if (person.getId().equals("eusan_nation_officer_yeong")) {
//                info.addImages(width, 128, opad, opad, Global.getSector().getFaction("eusan_nation_rotfront").getLogo(), person.getPortraitSprite());
//            }
//            else if (person.getId().equals("eusan_nation_great_revolutionary")) {
//                info.addImages(width, 128, opad, opad, Global.getSector().getFaction(faction).getLogo(), person.getPortraitSprite());
//            }
//            else {
//                info.addImages(width, 128, opad, opad, Global.getSector().getFaction(faction).getLogo(), person.getPortraitSprite());
//            }

            info.addImages(width, 128, opad, opad, Global.getSector().getFaction(faction).getLogo(), person.getPortraitSprite());
            info.addImportanceIndicator(person.getImportance(), width, opad);
        }

        // Used for potential contact just in case
//        if (isPotentialContact && person != null) {
//            if (person.getId().equals("eusan_nation_officer_yeong")) {
//                info.addPara("Custom Text", col, opad2);
//            }
//            else {
//                info.addImportanceIndicator(person.getImportance(), width, opad);
//                info.addPara("Potential Contact Opportunity", col, opad2);
//            }
//            bullet(info);
//            info.addPara("Faction: "+ Global.getSector().getFaction(faction).getDisplayNameLong(), opad2);
//            info.addPara("Location: "+ planet.getFullName(), opad2);
//            unindent(info);
//        }

        for (String s : descriptions) {
            info.addPara(s, opad);
        }

        addDeleteButton(info, width);
    }

    @Override
    public boolean shouldRemoveIntel() {
        if (mustRemove) {
            return super.shouldRemoveIntel();
        }
        else {
            return (!isImportant() && !isNew()) || super.shouldRemoveIntel();
        }
    }

    @Override
    protected void addDeleteButton(TooltipMakerAPI info, float width) {
        super.addDeleteButton(info, width);
    }

}