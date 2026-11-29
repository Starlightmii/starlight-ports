package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.n9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0396n9 extends C0667x1 {
    public final /* synthetic */ C0667x1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0396n9(C0667x1 c0667x1) {
        super(16);
        this.g = c0667x1;
    }

    @Override // com.oplus.systemui.plugins.r8.C0667x1
    public final Object k(Af af) {
        Float f = (Float) ((Yl) this.g.d);
        if (f == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * 2.55f);
    }
}
