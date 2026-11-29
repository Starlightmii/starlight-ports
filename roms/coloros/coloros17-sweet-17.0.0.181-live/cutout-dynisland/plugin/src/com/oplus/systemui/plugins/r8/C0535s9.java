package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.s9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0535s9 extends AbstractC0423o8 {
    public final /* synthetic */ C0563t9 a1;

    public C0535s9(C0563t9 c0563t9) {
        this.a1 = c0563t9;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0423o8
    public final void E(Throwable th) {
        this.a1.a.d(th);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0423o8
    public final void F(R7 r7) {
        C0563t9 c0563t9 = this.a1;
        c0563t9.c = r7;
        c0563t9.b = new C0667x1(c0563t9.c, new C0730z8(3), c0563t9.a.h);
        C0675x9 c0675x9 = c0563t9.a;
        c0675x9.getClass();
        ArrayList arrayList = new ArrayList();
        c0675x9.a.writeLock().lock();
        try {
            c0675x9.c = 1;
            arrayList.addAll(c0675x9.b);
            c0675x9.b.clear();
            c0675x9.a.writeLock().unlock();
            c0675x9.d.post(new RunnableC0619v9(arrayList, c0675x9.c, null));
        } catch (Throwable th) {
            c0675x9.a.writeLock().unlock();
            throw th;
        }
    }
}
