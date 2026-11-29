package com.google.common.graph;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ElementOrder$Type {
    public static final ElementOrder$Type INSERTION;
    public static final ElementOrder$Type SORTED;
    public static final ElementOrder$Type STABLE;
    public static final ElementOrder$Type UNORDERED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ElementOrder$Type[] f6574a;

    static {
        ElementOrder$Type elementOrder$Type = new ElementOrder$Type("UNORDERED", 0);
        UNORDERED = elementOrder$Type;
        ElementOrder$Type elementOrder$Type2 = new ElementOrder$Type("STABLE", 1);
        STABLE = elementOrder$Type2;
        ElementOrder$Type elementOrder$Type3 = new ElementOrder$Type("INSERTION", 2);
        INSERTION = elementOrder$Type3;
        ElementOrder$Type elementOrder$Type4 = new ElementOrder$Type("SORTED", 3);
        SORTED = elementOrder$Type4;
        f6574a = new ElementOrder$Type[]{elementOrder$Type, elementOrder$Type2, elementOrder$Type3, elementOrder$Type4};
    }

    public static ElementOrder$Type valueOf(String str) {
        return (ElementOrder$Type) Enum.valueOf(ElementOrder$Type.class, str);
    }

    public static ElementOrder$Type[] values() {
        return (ElementOrder$Type[]) f6574a.clone();
    }
}
