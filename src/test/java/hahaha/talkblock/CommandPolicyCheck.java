package hahaha.talkblock;

/** Framework-free regression check executed by the build workflow. */
public final class CommandPolicyCheck {
    public static void main(String[] args) {
        for (String command : new String[]{"/me", "/me hello", "/ME hello", "/minecraft:me hello",
                "/MINECRAFT:ME", "/bukkit:me hi", "/me\thello"}) {
            if (!CommandPolicy.blocksEmote(command)) throw new AssertionError("Expected blocked: " + command);
        }
        for (String command : new String[]{"/meow", "/msg friend hello", "/minecraft:msg friend hello",
                "/another:me hello", "/help me", ""}) {
            if (CommandPolicy.blocksEmote(command)) throw new AssertionError("Expected allowed: " + command);
        }
        System.out.println("TalkBlock emote command policy: 13 cases passed");
    }
}
