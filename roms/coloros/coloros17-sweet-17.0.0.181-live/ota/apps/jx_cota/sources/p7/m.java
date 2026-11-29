package p7;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f8271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8272c;

    public m(String str, List list, boolean z10) {
        this.f8270a = str;
        this.f8271b = list;
        this.f8272c = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        return new k7.d(iVar, bVar, this, aVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f8270a + "' Shapes: " + Arrays.toString(this.f8271b.toArray()) + '}';
    }
}
