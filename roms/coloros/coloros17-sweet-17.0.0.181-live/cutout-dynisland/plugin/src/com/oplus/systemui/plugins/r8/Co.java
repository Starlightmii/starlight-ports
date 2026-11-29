package com.oplus.systemui.plugins.r8;

/* JADX INFO: loaded from: classes.dex */
public final class Co implements Ao {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ AbstractC0746zo d;

    public /* synthetic */ Co(Object obj, AbstractC0746zo abstractC0746zo, int i) {
        this.b = i;
        this.c = obj;
        this.d = abstractC0746zo;
    }

    @Override // com.oplus.systemui.plugins.r8.Ao
    public final AbstractC0746zo a(Tb tb, Go go) {
        switch (this.b) {
            case 0:
                if (go.a == ((Class) this.c)) {
                    return this.d;
                }
                return null;
            case 1:
                Class cls = (Class) this.c;
                Class<?> cls2 = go.a;
                if (cls.isAssignableFrom(cls2)) {
                    return new D2(this, cls2);
                }
                return null;
            default:
                if (go.equals((Go) this.c)) {
                    return this.d;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return "Factory[type=" + ((Class) this.c).getName() + ",adapter=" + this.d + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.c).getName() + ",adapter=" + this.d + "]";
            default:
                return super.toString();
        }
    }
}
