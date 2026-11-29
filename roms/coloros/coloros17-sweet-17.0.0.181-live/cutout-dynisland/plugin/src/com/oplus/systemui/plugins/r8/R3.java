package com.oplus.systemui.plugins.r8;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class R3 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final Q3 c = new Q3(this);
    public int d;
    public int e;

    static {
        Log.isLoggable("ComposeMotionAnimator", 3);
    }

    public final void a(AbstractC0335l4 abstractC0335l4) {
        int i;
        ArrayList arrayList = this.a;
        if (!arrayList.contains(abstractC0335l4)) {
            arrayList.add(abstractC0335l4);
            if (abstractC0335l4.c == null) {
                abstractC0335l4.c = (C0587u5) this;
                Un un = ((C0587u5) this).j;
                abstractC0335l4.b = un;
                if (un != null) {
                    abstractC0335l4.a = un.c();
                }
                abstractC0335l4.m();
            } else if (AbstractC0335l4.o) {
                Log.d("COUIITouchMotionUnit", "bind repeat");
            }
        }
        int i2 = this.d;
        if (i2 == 0 || (i = this.e) == 0) {
            return;
        }
        abstractC0335l4.g = i2;
        abstractC0335l4.h = i;
        abstractC0335l4.f();
    }

    public abstract void b();

    public final void c(Object obj) {
        Q3 q3 = this.c;
        ArrayList arrayList = (ArrayList) q3.b;
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
            ((AtomicInteger) q3.c).incrementAndGet();
        }
        if (q3.a) {
            q3.b();
        }
    }
}
