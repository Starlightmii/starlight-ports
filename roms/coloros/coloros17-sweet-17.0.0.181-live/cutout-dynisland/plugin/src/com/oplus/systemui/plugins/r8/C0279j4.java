package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0279j4 extends Na {
    public final /* synthetic */ T3 a;
    public final /* synthetic */ InterfaceC0307k4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0279j4(String str, T3 t3, InterfaceC0307k4 interfaceC0307k4) {
        super(str);
        this.a = t3;
        this.b = interfaceC0307k4;
    }

    @Override // com.oplus.systemui.plugins.r8.Na
    public final float getValue(Object obj) {
        float f;
        switch (this.a.a) {
            case 0:
                f = ((V3) obj).s;
                break;
            case 1:
                f = ((V3) obj).t;
                break;
            case 2:
                f = ((E4) obj).q;
                break;
            case 3:
                f = ((M4) obj).r;
                break;
            default:
                f = ((M4) obj).s;
                break;
        }
        return Float.valueOf(f).floatValue();
    }

    @Override // com.oplus.systemui.plugins.r8.Na
    public final void setValue(Object obj, float f) {
        this.b.a(obj, f);
    }
}
