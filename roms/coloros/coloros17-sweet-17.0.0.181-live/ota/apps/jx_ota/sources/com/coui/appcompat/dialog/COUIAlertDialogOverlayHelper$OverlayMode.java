package com.coui.appcompat.dialog;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUIAlertDialogOverlayHelper$OverlayMode {
    public static final COUIAlertDialogOverlayHelper$OverlayMode BLUR_ACTIVE;
    public static final COUIAlertDialogOverlayHelper$OverlayMode BLUR_DEGRADED;
    public static final COUIAlertDialogOverlayHelper$OverlayMode OVERLAY_ONLY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ COUIAlertDialogOverlayHelper$OverlayMode[] f3468a;

    static {
        COUIAlertDialogOverlayHelper$OverlayMode cOUIAlertDialogOverlayHelper$OverlayMode = new COUIAlertDialogOverlayHelper$OverlayMode("OVERLAY_ONLY", 0);
        OVERLAY_ONLY = cOUIAlertDialogOverlayHelper$OverlayMode;
        COUIAlertDialogOverlayHelper$OverlayMode cOUIAlertDialogOverlayHelper$OverlayMode2 = new COUIAlertDialogOverlayHelper$OverlayMode("BLUR_ACTIVE", 1);
        BLUR_ACTIVE = cOUIAlertDialogOverlayHelper$OverlayMode2;
        COUIAlertDialogOverlayHelper$OverlayMode cOUIAlertDialogOverlayHelper$OverlayMode3 = new COUIAlertDialogOverlayHelper$OverlayMode("BLUR_DEGRADED", 2);
        BLUR_DEGRADED = cOUIAlertDialogOverlayHelper$OverlayMode3;
        f3468a = new COUIAlertDialogOverlayHelper$OverlayMode[]{cOUIAlertDialogOverlayHelper$OverlayMode, cOUIAlertDialogOverlayHelper$OverlayMode2, cOUIAlertDialogOverlayHelper$OverlayMode3};
    }

    public static COUIAlertDialogOverlayHelper$OverlayMode valueOf(String str) {
        return (COUIAlertDialogOverlayHelper$OverlayMode) Enum.valueOf(COUIAlertDialogOverlayHelper$OverlayMode.class, str);
    }

    public static COUIAlertDialogOverlayHelper$OverlayMode[] values() {
        return (COUIAlertDialogOverlayHelper$OverlayMode[]) f3468a.clone();
    }
}
