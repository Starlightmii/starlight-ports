package defpackage;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class s8 extends p8 {
    public final f9 a;

    public s8() {
        k7 k7Var = f9.i;
        this.a = new f9(false);
    }

    public final void a(String str, String str2) {
        Object obj;
        if (str2 == null) {
            obj = r8.a;
        } else {
            u8 u8Var = new u8();
            u8Var.a = str2;
            obj = u8Var;
        }
        this.a.put(str, obj);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof s8) && ((s8) obj).a.equals(this.a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
