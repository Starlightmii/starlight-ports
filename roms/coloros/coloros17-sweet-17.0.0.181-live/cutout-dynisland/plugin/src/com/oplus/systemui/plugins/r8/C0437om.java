package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0437om {
    public static int k;
    public C0465pm a;
    public final String b;
    public double f;
    public final Q3 j;
    public final C0381mm c = new C0381mm();
    public final C0381mm d = new C0381mm();
    public final C0381mm e = new C0381mm();
    public boolean g = true;
    public final CopyOnWriteArraySet h = new CopyOnWriteArraySet();
    public double i = 0.0d;

    public C0437om(Q3 q3) {
        this.j = q3;
        StringBuilder sb = new StringBuilder("spring:");
        int i = k;
        k = i + 1;
        sb.append(i);
        this.b = sb.toString();
        C0465pm c0465pm = C0465pm.c;
        if (c0465pm == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        this.a = c0465pm;
    }

    public final boolean a() {
        C0381mm c0381mm = this.c;
        if (Math.abs(c0381mm.b) <= 0.005d) {
            return Math.abs(this.f - c0381mm.a) <= 0.005d || this.a.b == 0.0d;
        }
        return false;
    }

    public final void b(double d) {
        if (this.f == d && a()) {
            return;
        }
        this.f = d;
        this.j.a(this.b);
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((S4) it.next()).getClass();
            Intrinsics.checkNotNullParameter(this, "spring");
        }
    }
}
