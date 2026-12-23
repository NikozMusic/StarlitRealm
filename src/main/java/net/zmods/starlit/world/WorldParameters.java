package net.zmods.starlit.world;

import net.zmods.starlit.enums.*;

import java.util.Objects;

public record WorldParameters(
        DifficultyLevel difficultyLevel,
        ChallengeLevel challengeLevel
) {
    public WorldParameters{
        Objects.requireNonNull(difficultyLevel);
        Objects.requireNonNull(challengeLevel);
    }

}
