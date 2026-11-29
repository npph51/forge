package forge.ai;

import com.google.common.collect.ImmutableSet;

import forge.game.player.Player;

import java.util.Set;

/**
 * Cardshire's own AI fixes as a switch per seat: the AI profile property CS_FIXES (on unless a profile says false).
 * A seat with it off plays as Forge did before the fixes, so seats with and without them can sit at one table and
 * the fixes' effect on winning is measured directly (the same decks, the same games, only the player differs).
 */
public final class CsFixes {
    private CsFixes() { }

    /** The Commander staples whose AI:RemoveDeck:All line the fixes took out: a seat without the fixes treats them as marked again. */
    public static final Set<String> UNMARKED = ImmutableSet.of("Beast Within", "Conjurer's Closet", "Faithless Looting",
            "Gitaxian Probe", "Goblin Bombardment", "Psychosis Crawler", "Rakdos Charm", "Sylvan Library", "Viscera Seer", "Windfall");

    /** Whether this player's AI plays with the fixes (any player that is not an AI, or no player, counts as with). */
    public static boolean on(final Player p) {
        if (p == null || !(p.getController() instanceof PlayerControllerAi)) {
            return true;
        }
        return AiProfileUtil.getBoolProperty(p, AiProps.CS_FIXES);
    }
}
