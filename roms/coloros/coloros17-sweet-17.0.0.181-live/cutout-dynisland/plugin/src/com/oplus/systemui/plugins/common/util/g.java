package com.oplus.systemui.plugins.common.util;

import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final char[] a;
    public static final LruCache b;

    static {
        char[] charArray = "0123456789abcdef".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        a = charArray;
        b = new LruCache(2);
    }
}
