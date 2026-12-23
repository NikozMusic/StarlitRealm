package net.zmods.starlit.enums;

public enum WeaponType {

    SWORD(DamageClass.MELEE),
    AXE(DamageClass.MELEE),
    BOW(DamageClass.RANGED),
    GUN(DamageClass.MAGIC),
    TOME(DamageClass.MAGIC),
    STAFF(DamageClass.SUMMONER);

    public final DamageClass weaponClass;

    WeaponType(DamageClass weaponClass) {
        this.weaponClass = weaponClass;
    }
}
