package org.apache.commons.io.monitor;

import org.apache.commons.io.IOCase;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12341a;

    static {
        int[] iArr = new int[IOCase.values().length];
        f12341a = iArr;
        try {
            iArr[IOCase.SYSTEM.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12341a[IOCase.INSENSITIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
