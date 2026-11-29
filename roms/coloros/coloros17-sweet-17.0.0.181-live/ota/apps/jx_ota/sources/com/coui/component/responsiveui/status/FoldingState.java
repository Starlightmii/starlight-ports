package com.coui.component.responsiveui.status;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/coui/component/responsiveui/status/FoldingState;", "", "", "toString", "()Ljava/lang/String;", "FOLD", "UNFOLD", "UNKNOWN", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FoldingState {
    public static final FoldingState FOLD;
    public static final FoldingState UNFOLD;
    public static final FoldingState UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ FoldingState[] f4876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f4877b;

    static {
        FoldingState foldingState = new FoldingState("FOLD", 0);
        FOLD = foldingState;
        FoldingState foldingState2 = new FoldingState("UNFOLD", 1);
        UNFOLD = foldingState2;
        FoldingState foldingState3 = new FoldingState("UNKNOWN", 2);
        UNKNOWN = foldingState3;
        FoldingState[] foldingStateArr = {foldingState, foldingState2, foldingState3};
        f4876a = foldingStateArr;
        f4877b = b.a(foldingStateArr);
    }

    public static a getEntries() {
        return f4877b;
    }

    public static FoldingState valueOf(String str) {
        return (FoldingState) Enum.valueOf(FoldingState.class, str);
    }

    public static FoldingState[] values() {
        return (FoldingState[]) f4876a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }
}
