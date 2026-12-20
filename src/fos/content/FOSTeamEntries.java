package fos.content;

import arc.Core;
import arc.graphics.*;
import mindustry.game.Team;
import mindustry.graphics.*;
import mindustry.type.TeamEntry;

public class FOSTeamEntries {
    public static TeamEntry corrue, bessine, shardede;

    public static void load() {
        corrue = new FOSTeamEntry(FOSTeams.corru);
        bessine = new FOSTeamEntry(FOSTeams.bessin);
        shardede = new TeamEntry(Team.sharded){
            {
                localizedName = Team.sharded.localized();
            }

            @Override
            public void loadIcon() {
                fullIcon = uiIcon = Core.atlas.find("team-sharded");
            }
        };
    }

    static class FOSTeamEntry extends TeamEntry {
        public FOSTeamEntry(Team team) {
            super(team);
        }

        @Override
        public void createIcons(MultiPacker packer) {
            //color image
            Pixmap base = Core.atlas.getPixmap(uiIcon).crop();
            Pixmap tint = base;
            base.each((x, y) -> tint.setRaw(x, y, Color.muli(tint.getRaw(x, y), team.color.rgba())));

            //outline the image
            Pixmap container = new Pixmap(tint.width + 6, tint.height + 6);
            container.draw(base, 3, 3, true);
            base = container.outline(Pal.gray, 3);
            packer.add(MultiPacker.PageType.ui, name, base);
        }
    }
}
