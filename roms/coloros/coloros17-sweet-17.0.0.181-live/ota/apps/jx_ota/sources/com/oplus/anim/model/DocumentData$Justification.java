package com.oplus.anim.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DocumentData$Justification {
    public static final DocumentData$Justification CENTER;
    public static final DocumentData$Justification LEFT_ALIGN;
    public static final DocumentData$Justification RIGHT_ALIGN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DocumentData$Justification[] f7308a;

    static {
        DocumentData$Justification documentData$Justification = new DocumentData$Justification("LEFT_ALIGN", 0);
        LEFT_ALIGN = documentData$Justification;
        DocumentData$Justification documentData$Justification2 = new DocumentData$Justification("RIGHT_ALIGN", 1);
        RIGHT_ALIGN = documentData$Justification2;
        DocumentData$Justification documentData$Justification3 = new DocumentData$Justification("CENTER", 2);
        CENTER = documentData$Justification3;
        f7308a = new DocumentData$Justification[]{documentData$Justification, documentData$Justification2, documentData$Justification3};
    }

    public static DocumentData$Justification valueOf(String str) {
        return (DocumentData$Justification) Enum.valueOf(DocumentData$Justification.class, str);
    }

    public static DocumentData$Justification[] values() {
        return (DocumentData$Justification[]) f7308a.clone();
    }
}
