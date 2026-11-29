package com.coui.component.responsiveui.status;

import da.a;
import da.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FoldingState {
    public static final FoldingState FOLD;
    public static final FoldingState UNFOLD;
    public static final FoldingState UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ FoldingState[] f4155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ b f4156b;

    static {
        FoldingState foldingState = new FoldingState("FOLD", 0);
        FOLD = foldingState;
        FoldingState foldingState2 = new FoldingState("UNFOLD", 1);
        UNFOLD = foldingState2;
        FoldingState foldingState3 = new FoldingState("UNKNOWN", 2);
        UNKNOWN = foldingState3;
        FoldingState[] foldingStateArr = {foldingState, foldingState2, foldingState3};
        f4155a = foldingStateArr;
        f4156b = new b(foldingStateArr);
    }

    public static a getEntries() {
        return f4156b;
    }

    public static FoldingState valueOf(String str) {
        return (FoldingState) Enum.valueOf(FoldingState.class, str);
    }

    public static FoldingState[] values() {
        return (FoldingState[]) f4155a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }
}
