package k;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements Map {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f10550h;

    public b(b bVar) {
        int i9 = bVar.c;
        b(i9);
        if (this.c != 0) {
            for (int i10 = 0; i10 < i9; i10++) {
                put(bVar.h(i10), bVar.j(i10));
            }
        } else if (i9 > 0) {
            System.arraycopy(bVar.f10575a, 0, this.f10575a, 0, i9);
            System.arraycopy(bVar.f10576b, 0, this.f10576b, 0, i9 << 1);
            this.c = i9;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f10550h == null) {
            this.f10550h = new a(this, 0);
        }
        a aVar = this.f10550h;
        if (((g) aVar.f2750a) == null) {
            aVar.f2750a = new g(aVar, 0);
        }
        return (g) aVar.f2750a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f10550h == null) {
            this.f10550h = new a(this, 0);
        }
        a aVar = this.f10550h;
        if (((g) aVar.f2751b) == null) {
            aVar.f2751b = new g(aVar, 1);
        }
        return (g) aVar.f2751b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f10550h == null) {
            this.f10550h = new a(this, 0);
        }
        a aVar = this.f10550h;
        if (((i) aVar.c) == null) {
            aVar.c = new i(aVar);
        }
        return (i) aVar.c;
    }
}
