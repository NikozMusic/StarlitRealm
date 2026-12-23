package net.zmods.starlit.enums;

//The class dictates how the enemy is damaged
/*
* MELEE     - Damages through physical contact
* RANGED    - Damages through projectiles (in the case of a weapon it may be its own projectile e.g. javelins)
* MAGIC     - Damages through channeling mana
* SUMMONER  - Damages indirectly through minions or summons
*/
public enum DamageClass {
    MELEE, RANGED, MAGIC, SUMMONER, UNCLASSED
}