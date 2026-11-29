package com.oplus.systemui.plugins.seedling.animatorscenes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class SimpleSceneBuilder$JankState {
    public static final SimpleSceneBuilder$JankState b;
    public static final SimpleSceneBuilder$JankState c;
    public static final SimpleSceneBuilder$JankState d;
    public static final /* synthetic */ SimpleSceneBuilder$JankState[] e;

    static {
        SimpleSceneBuilder$JankState simpleSceneBuilder$JankState = new SimpleSceneBuilder$JankState("DISABLED", 0);
        b = simpleSceneBuilder$JankState;
        SimpleSceneBuilder$JankState simpleSceneBuilder$JankState2 = new SimpleSceneBuilder$JankState("STARTED", 1);
        c = simpleSceneBuilder$JankState2;
        SimpleSceneBuilder$JankState simpleSceneBuilder$JankState3 = new SimpleSceneBuilder$JankState("FINISHED", 2);
        d = simpleSceneBuilder$JankState3;
        SimpleSceneBuilder$JankState[] simpleSceneBuilder$JankStateArr = {simpleSceneBuilder$JankState, simpleSceneBuilder$JankState2, simpleSceneBuilder$JankState3};
        e = simpleSceneBuilder$JankStateArr;
        kotlin.enums.a.a(simpleSceneBuilder$JankStateArr);
    }

    public static SimpleSceneBuilder$JankState valueOf(String str) {
        return (SimpleSceneBuilder$JankState) Enum.valueOf(SimpleSceneBuilder$JankState.class, str);
    }

    public static SimpleSceneBuilder$JankState[] values() {
        return (SimpleSceneBuilder$JankState[]) e.clone();
    }
}
