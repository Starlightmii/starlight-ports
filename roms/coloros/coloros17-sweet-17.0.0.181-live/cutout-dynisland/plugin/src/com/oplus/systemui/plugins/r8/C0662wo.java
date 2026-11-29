package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0662wo implements I7, R2 {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final ShapeTrimPath$Type c;
    public final Ma d;
    public final Ma e;
    public final Ma f;

    public C0662wo(X2 x2, C0462pj c0462pj) {
        c0462pj.getClass();
        this.a = c0462pj.d;
        this.c = (ShapeTrimPath$Type) c0462pj.b;
        V2 v2A = c0462pj.c.a();
        this.d = (Ma) v2A;
        V2 v2A2 = ((F0) c0462pj.e).a();
        this.e = (Ma) v2A2;
        V2 v2A3 = ((F0) c0462pj.f).a();
        this.f = (Ma) v2A3;
        x2.e(v2A);
        x2.e(v2A2);
        x2.e(v2A3);
        v2A.a(this);
        v2A2.a(this);
        v2A3.a(this);
    }

    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((R2) arrayList.get(i)).b();
            i++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.I7
    public final void c(List list, List list2) {
    }

    public final void d(R2 r2) {
        this.b.add(r2);
    }
}
