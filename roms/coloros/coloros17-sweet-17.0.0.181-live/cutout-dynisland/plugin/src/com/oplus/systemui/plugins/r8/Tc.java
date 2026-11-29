package com.oplus.systemui.plugins.r8;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class Tc {
    public final int[] a;
    public final String[] b;
    public final C0228h8 c;
    public final Set d;

    public Tc(C0228h8 c0228h8, int[] iArr, String[] strArr) {
        this.c = c0228h8;
        this.a = iArr;
        this.b = strArr;
        if (iArr.length != 1) {
            this.d = null;
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(strArr[0]);
        this.d = Collections.unmodifiableSet(hashSet);
    }
}
