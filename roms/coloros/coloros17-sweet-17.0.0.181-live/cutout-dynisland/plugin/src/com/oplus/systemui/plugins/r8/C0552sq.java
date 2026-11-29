package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0552sq {
    public BaseInterpolator c;
    public Hc d;
    public boolean e;
    public long b = -1;
    public final Rn f = new Rn(this);
    public final ArrayList a = new ArrayList();

    public final void a() {
        if (this.e) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((C0524rq) obj).b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0524rq c0524rq = (C0524rq) obj;
            long j = this.b;
            if (j >= 0) {
                c0524rq.c(j);
            }
            BaseInterpolator baseInterpolator = this.c;
            if (baseInterpolator != null && (view = (View) c0524rq.a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.d != null) {
                c0524rq.d(this.f);
            }
            View view2 = (View) c0524rq.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
