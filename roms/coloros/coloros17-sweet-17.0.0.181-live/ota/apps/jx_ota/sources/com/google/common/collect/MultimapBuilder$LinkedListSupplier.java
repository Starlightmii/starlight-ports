package com.google.common.collect;

import java.util.LinkedList;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class MultimapBuilder$LinkedListSupplier implements com.google.common.base.e0 {
    public static final MultimapBuilder$LinkedListSupplier INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ MultimapBuilder$LinkedListSupplier[] f6230a;

    static {
        MultimapBuilder$LinkedListSupplier multimapBuilder$LinkedListSupplier = new MultimapBuilder$LinkedListSupplier("INSTANCE", 0);
        INSTANCE = multimapBuilder$LinkedListSupplier;
        f6230a = new MultimapBuilder$LinkedListSupplier[]{multimapBuilder$LinkedListSupplier};
    }

    public static <V> com.google.common.base.e0 instance() {
        return INSTANCE;
    }

    public static MultimapBuilder$LinkedListSupplier valueOf(String str) {
        return (MultimapBuilder$LinkedListSupplier) Enum.valueOf(MultimapBuilder$LinkedListSupplier.class, str);
    }

    public static MultimapBuilder$LinkedListSupplier[] values() {
        return (MultimapBuilder$LinkedListSupplier[]) f6230a.clone();
    }

    @Override // com.google.common.base.e0
    public List<?> get() {
        return new LinkedList();
    }
}
