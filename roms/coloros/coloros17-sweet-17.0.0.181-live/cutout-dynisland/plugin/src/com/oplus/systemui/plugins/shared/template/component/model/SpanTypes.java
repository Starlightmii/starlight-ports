package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class SpanTypes {
    public static final SpanTypes b;
    public static final SpanTypes c;
    public static final /* synthetic */ SpanTypes[] d;

    static {
        SpanTypes spanTypes = new SpanTypes("FOREGROUND_COLOR_SPAN", 0);
        b = spanTypes;
        SpanTypes spanTypes2 = new SpanTypes("STRIKETHROUGH_SPAN", 1);
        c = spanTypes2;
        SpanTypes[] spanTypesArr = {spanTypes, spanTypes2};
        d = spanTypesArr;
        kotlin.enums.a.a(spanTypesArr);
    }

    public static SpanTypes valueOf(String str) {
        return (SpanTypes) Enum.valueOf(SpanTypes.class, str);
    }

    public static SpanTypes[] values() {
        return (SpanTypes[]) d.clone();
    }
}
