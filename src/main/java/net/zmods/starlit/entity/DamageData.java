package net.zmods.starlit.entity;
import net.zmods.starlit.enums.*;

public record DamageData(
        long amount,
        DamageClass damageClass,
        DamageElement damageElement
) {
}
