package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LabelType {
    public static final LabelType b;
    public static final LabelType c;
    public static final LabelType d;
    public static final LabelType e;
    public static final LabelType f;
    public static final LabelType g;
    public static final /* synthetic */ LabelType[] h;

    static {
        LabelType labelType = new LabelType("TEXT", 0);
        b = labelType;
        LabelType labelType2 = new LabelType("ICON_LABEL", 1);
        c = labelType2;
        LabelType labelType3 = new LabelType("LABEL", 2);
        d = labelType3;
        LabelType labelType4 = new LabelType("TEXT_LABEL", 3);
        e = labelType4;
        LabelType labelType5 = new LabelType("STROKE_LABEL", 4);
        f = labelType5;
        LabelType labelType6 = new LabelType("ICON_AND_TEXT", 5);
        g = labelType6;
        LabelType[] labelTypeArr = {labelType, labelType2, labelType3, labelType4, labelType5, labelType6};
        h = labelTypeArr;
        kotlin.enums.a.a(labelTypeArr);
    }

    public static LabelType valueOf(String str) {
        return (LabelType) Enum.valueOf(LabelType.class, str);
    }

    public static LabelType[] values() {
        return (LabelType[]) h.clone();
    }
}
