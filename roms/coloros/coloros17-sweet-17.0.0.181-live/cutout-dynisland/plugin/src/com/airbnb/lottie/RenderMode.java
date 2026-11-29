package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RenderMode {
    public static final RenderMode b;
    public static final RenderMode c;
    public static final RenderMode d;
    public static final /* synthetic */ RenderMode[] e;

    static {
        RenderMode renderMode = new RenderMode("AUTOMATIC", 0);
        b = renderMode;
        RenderMode renderMode2 = new RenderMode("HARDWARE", 1);
        c = renderMode2;
        RenderMode renderMode3 = new RenderMode("SOFTWARE", 2);
        d = renderMode3;
        e = new RenderMode[]{renderMode, renderMode2, renderMode3};
    }

    public static RenderMode valueOf(String str) {
        return (RenderMode) Enum.valueOf(RenderMode.class, str);
    }

    public static RenderMode[] values() {
        return (RenderMode[]) e.clone();
    }
}
