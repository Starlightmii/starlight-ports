package com.coui.animatekit.core.dsl;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/coui/animatekit/core/dsl/PlayMode;", "", "PARALLEL", "SEQUENTIAL", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlayMode {
    public static final PlayMode PARALLEL;
    public static final PlayMode SEQUENTIAL;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ PlayMode[] f3103a;

    static {
        PlayMode playMode = new PlayMode("PARALLEL", 0);
        PARALLEL = playMode;
        PlayMode playMode2 = new PlayMode("SEQUENTIAL", 1);
        SEQUENTIAL = playMode2;
        f3103a = new PlayMode[]{playMode, playMode2};
    }

    public static PlayMode valueOf(String str) {
        return (PlayMode) Enum.valueOf(PlayMode.class, str);
    }

    public static PlayMode[] values() {
        return (PlayMode[]) f3103a.clone();
    }
}
