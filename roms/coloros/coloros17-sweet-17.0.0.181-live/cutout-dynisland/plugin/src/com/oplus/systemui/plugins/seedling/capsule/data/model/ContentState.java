package com.oplus.systemui.plugins.seedling.capsule.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ContentState {
    public static final ContentState b;
    public static final ContentState c;
    public static final ContentState d;
    public static final /* synthetic */ ContentState[] e;

    static {
        ContentState contentState = new ContentState("NORMAL", 0);
        b = contentState;
        ContentState contentState2 = new ContentState("MIN", 1);
        c = contentState2;
        ContentState contentState3 = new ContentState("HIDE", 2);
        d = contentState3;
        ContentState[] contentStateArr = {contentState, contentState2, contentState3};
        e = contentStateArr;
        kotlin.enums.a.a(contentStateArr);
    }

    public static ContentState valueOf(String str) {
        return (ContentState) Enum.valueOf(ContentState.class, str);
    }

    public static ContentState[] values() {
        return (ContentState[]) e.clone();
    }
}
