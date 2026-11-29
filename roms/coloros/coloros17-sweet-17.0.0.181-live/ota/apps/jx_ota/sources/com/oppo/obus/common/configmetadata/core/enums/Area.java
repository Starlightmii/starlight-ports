package com.oppo.obus.common.configmetadata.core.enums;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class Area {
    public static final Area CN;
    public static final Area EU;
    public static final Area IN;
    public static final Area RU;
    public static final Area SG;
    public static final Area US;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Area[] f8405a;

    static {
        Area area = new Area("CN", 0);
        CN = area;
        Area area2 = new Area("IN", 1);
        IN = area2;
        Area area3 = new Area("SG", 2);
        SG = area3;
        Area area4 = new Area("EU", 3);
        EU = area4;
        Area area5 = new Area("RU", 4);
        RU = area5;
        Area area6 = new Area("US", 5);
        US = area6;
        f8405a = new Area[]{area, area2, area3, area4, area5, area6};
    }

    public static Area valueOf(String str) {
        return (Area) Enum.valueOf(Area.class, str);
    }

    public static Area[] values() {
        return (Area[]) f8405a.clone();
    }
}
