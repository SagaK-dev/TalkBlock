package hahaha.talkblock;

import java.util.Locale;

/** The documented TalkBlock scope includes chat and the vanilla emote command. */
final class CommandPolicy {
    private CommandPolicy() {}

    static boolean blocksEmote(String message) {
        String command = message.strip().toLowerCase(Locale.ROOT).split("\\s+", 2)[0];
        return command.equals("/me") || command.equals("/minecraft:me") || command.equals("/bukkit:me");
    }
}
