package com.oplus.systemui.plugins.shared.template.section.media;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class MediaPlayerImmersiveSection$ImmersiveLayoutMode {
    public static final MediaPlayerImmersiveSection$ImmersiveLayoutMode b;
    public static final MediaPlayerImmersiveSection$ImmersiveLayoutMode c;
    public static final MediaPlayerImmersiveSection$ImmersiveLayoutMode d;
    public static final MediaPlayerImmersiveSection$ImmersiveLayoutMode e;
    public static final MediaPlayerImmersiveSection$ImmersiveLayoutMode f;
    public static final MediaPlayerImmersiveSection$ImmersiveLayoutMode g;
    public static final /* synthetic */ MediaPlayerImmersiveSection$ImmersiveLayoutMode[] h;

    static {
        MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutMode = new MediaPlayerImmersiveSection$ImmersiveLayoutMode("DEFAULT", 0);
        b = mediaPlayerImmersiveSection$ImmersiveLayoutMode;
        MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutMode2 = new MediaPlayerImmersiveSection$ImmersiveLayoutMode("TABLET_PORTRAIT", 1);
        c = mediaPlayerImmersiveSection$ImmersiveLayoutMode2;
        MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutMode3 = new MediaPlayerImmersiveSection$ImmersiveLayoutMode("TABLET_PORTRAIT_SMALL", 2);
        d = mediaPlayerImmersiveSection$ImmersiveLayoutMode3;
        MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutMode4 = new MediaPlayerImmersiveSection$ImmersiveLayoutMode("TABLET_LANDSCAPE", 3);
        e = mediaPlayerImmersiveSection$ImmersiveLayoutMode4;
        MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutMode5 = new MediaPlayerImmersiveSection$ImmersiveLayoutMode("TABLET_LANDSCAPE_SMALL", 4);
        f = mediaPlayerImmersiveSection$ImmersiveLayoutMode5;
        MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutMode6 = new MediaPlayerImmersiveSection$ImmersiveLayoutMode("FOLD_LARGE", 5);
        g = mediaPlayerImmersiveSection$ImmersiveLayoutMode6;
        MediaPlayerImmersiveSection$ImmersiveLayoutMode[] mediaPlayerImmersiveSection$ImmersiveLayoutModeArr = {mediaPlayerImmersiveSection$ImmersiveLayoutMode, mediaPlayerImmersiveSection$ImmersiveLayoutMode2, mediaPlayerImmersiveSection$ImmersiveLayoutMode3, mediaPlayerImmersiveSection$ImmersiveLayoutMode4, mediaPlayerImmersiveSection$ImmersiveLayoutMode5, mediaPlayerImmersiveSection$ImmersiveLayoutMode6};
        h = mediaPlayerImmersiveSection$ImmersiveLayoutModeArr;
        kotlin.enums.a.a(mediaPlayerImmersiveSection$ImmersiveLayoutModeArr);
    }

    public static MediaPlayerImmersiveSection$ImmersiveLayoutMode valueOf(String str) {
        return (MediaPlayerImmersiveSection$ImmersiveLayoutMode) Enum.valueOf(MediaPlayerImmersiveSection$ImmersiveLayoutMode.class, str);
    }

    public static MediaPlayerImmersiveSection$ImmersiveLayoutMode[] values() {
        return (MediaPlayerImmersiveSection$ImmersiveLayoutMode[]) h.clone();
    }
}
