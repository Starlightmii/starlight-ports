package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Sb extends AbstractC0603ul {
    public AbstractC0746zo a;

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) {
        AbstractC0746zo abstractC0746zo = this.a;
        if (abstractC0746zo != null) {
            return abstractC0746zo.a(c0456pd);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) {
        AbstractC0746zo abstractC0746zo = this.a;
        if (abstractC0746zo == null) {
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
        abstractC0746zo.b(c0595ud, obj);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0603ul
    public final AbstractC0746zo c() {
        AbstractC0746zo abstractC0746zo = this.a;
        if (abstractC0746zo != null) {
            return abstractC0746zo;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }
}
