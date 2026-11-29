package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ProgressModel$TrackPosition {
    public static final ProgressModel$TrackPosition b;
    public static final ProgressModel$TrackPosition c;
    public static final /* synthetic */ ProgressModel$TrackPosition[] d;

    static {
        ProgressModel$TrackPosition progressModel$TrackPosition = new ProgressModel$TrackPosition("TOP", 0);
        b = progressModel$TrackPosition;
        ProgressModel$TrackPosition progressModel$TrackPosition2 = new ProgressModel$TrackPosition("CENTER", 1);
        c = progressModel$TrackPosition2;
        ProgressModel$TrackPosition[] progressModel$TrackPositionArr = {progressModel$TrackPosition, progressModel$TrackPosition2};
        d = progressModel$TrackPositionArr;
        kotlin.enums.a.a(progressModel$TrackPositionArr);
    }

    public static ProgressModel$TrackPosition valueOf(String str) {
        return (ProgressModel$TrackPosition) Enum.valueOf(ProgressModel$TrackPosition.class, str);
    }

    public static ProgressModel$TrackPosition[] values() {
        return (ProgressModel$TrackPosition[]) d.clone();
    }
}
