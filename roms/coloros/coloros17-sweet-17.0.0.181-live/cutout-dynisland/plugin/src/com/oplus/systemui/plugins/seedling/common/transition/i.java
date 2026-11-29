package com.oplus.systemui.plugins.seedling.common.transition;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements g {
    public final /* synthetic */ j a;

    public i(j jVar) {
        this.a = jVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void a() {
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void b() {
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((g) it.next()).b();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void c() {
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c();
        }
    }
}
