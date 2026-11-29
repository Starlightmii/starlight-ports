package com.coui.appcompat.seekbar.effect;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DrawPhase {
    public static final DrawPhase b;
    public static final DrawPhase c;
    public static final DrawPhase d;
    public static final /* synthetic */ DrawPhase[] e;

    static {
        DrawPhase drawPhase = new DrawPhase("ACTIVE_TRACK", 0);
        b = drawPhase;
        DrawPhase drawPhase2 = new DrawPhase("POST_DRAW", 1);
        c = drawPhase2;
        DrawPhase drawPhase3 = new DrawPhase("OVERLAY", 2);
        d = drawPhase3;
        DrawPhase[] drawPhaseArr = {drawPhase, drawPhase2, drawPhase3};
        e = drawPhaseArr;
        a.a(drawPhaseArr);
    }

    public static DrawPhase valueOf(String str) {
        return (DrawPhase) Enum.valueOf(DrawPhase.class, str);
    }

    public static DrawPhase[] values() {
        return (DrawPhase[]) e.clone();
    }
}
