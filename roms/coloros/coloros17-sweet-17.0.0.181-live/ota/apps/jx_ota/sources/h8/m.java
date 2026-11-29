package h8;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9555b;
    public final boolean c;

    public m(String str, List list, boolean z10) {
        this.f9554a = str;
        this.f9555b = list;
        this.c = z10;
    }

    @Override // h8.b
    public final c8.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, i8.c cVar) {
        return new c8.d(iVar, cVar, this, aVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f9554a + "' Shapes: " + Arrays.toString(this.f9555b.toArray()) + '}';
    }
}
