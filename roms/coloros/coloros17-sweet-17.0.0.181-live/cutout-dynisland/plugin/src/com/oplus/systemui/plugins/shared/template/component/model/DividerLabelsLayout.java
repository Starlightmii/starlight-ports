package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class DividerLabelsLayout {
    public static final DividerLabelsLayout b;
    public static final DividerLabelsLayout c;
    public static final /* synthetic */ DividerLabelsLayout[] d;

    static {
        DividerLabelsLayout dividerLabelsLayout = new DividerLabelsLayout("DEF", 0);
        b = dividerLabelsLayout;
        DividerLabelsLayout dividerLabelsLayout2 = new DividerLabelsLayout("SYD", 1);
        c = dividerLabelsLayout2;
        DividerLabelsLayout[] dividerLabelsLayoutArr = {dividerLabelsLayout, dividerLabelsLayout2};
        d = dividerLabelsLayoutArr;
        kotlin.enums.a.a(dividerLabelsLayoutArr);
    }

    public static DividerLabelsLayout valueOf(String str) {
        return (DividerLabelsLayout) Enum.valueOf(DividerLabelsLayout.class, str);
    }

    public static DividerLabelsLayout[] values() {
        return (DividerLabelsLayout[]) d.clone();
    }
}
