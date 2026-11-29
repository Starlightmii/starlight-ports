package d3;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class z implements t, l3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f5416a;

    public /* synthetic */ z(Resources resources) {
        this.f5416a = resources;
    }

    @Override // l3.a
    public z2.z a(z2.z zVar, x2.i iVar) {
        if (zVar == null) {
            return null;
        }
        return new g3.d(this.f5416a, zVar);
    }

    @Override // d3.t
    public s n(y yVar) {
        return new b(this.f5416a, c0.f5363b);
    }
}
