package com.coui.appcompat.seekbar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class COUIIntentSeekBar$VisualState {
    public static final COUIIntentSeekBar$VisualState b;
    public static final COUIIntentSeekBar$VisualState c;
    public static final COUIIntentSeekBar$VisualState d;
    public static final COUIIntentSeekBar$VisualState e;
    public static final COUIIntentSeekBar$VisualState f;
    public static final /* synthetic */ COUIIntentSeekBar$VisualState[] g;

    static {
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState = new COUIIntentSeekBar$VisualState("STATIC", 0);
        b = cOUIIntentSeekBar$VisualState;
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState2 = new COUIIntentSeekBar$VisualState("PLAYING_CONE_LIGHT", 1);
        c = cOUIIntentSeekBar$VisualState2;
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState3 = new COUIIntentSeekBar$VisualState("DRAGGING_CONE_LIGHT", 2);
        d = cOUIIntentSeekBar$VisualState3;
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState4 = new COUIIntentSeekBar$VisualState("LOADING_FULL", 3);
        e = cOUIIntentSeekBar$VisualState4;
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState5 = new COUIIntentSeekBar$VisualState("LOADING_PARTIAL", 4);
        f = cOUIIntentSeekBar$VisualState5;
        COUIIntentSeekBar$VisualState[] cOUIIntentSeekBar$VisualStateArr = {cOUIIntentSeekBar$VisualState, cOUIIntentSeekBar$VisualState2, cOUIIntentSeekBar$VisualState3, cOUIIntentSeekBar$VisualState4, cOUIIntentSeekBar$VisualState5};
        g = cOUIIntentSeekBar$VisualStateArr;
        kotlin.enums.a.a(cOUIIntentSeekBar$VisualStateArr);
    }

    public static COUIIntentSeekBar$VisualState valueOf(String str) {
        return (COUIIntentSeekBar$VisualState) Enum.valueOf(COUIIntentSeekBar$VisualState.class, str);
    }

    public static COUIIntentSeekBar$VisualState[] values() {
        return (COUIIntentSeekBar$VisualState[]) g.clone();
    }
}
