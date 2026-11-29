package l;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b extends l implements Map {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f6834h;

    public b(b bVar) {
        i(bVar);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f6834h == null) {
            this.f6834h = new a(0, this);
        }
        a aVar = this.f6834h;
        if (((h) aVar.f6864a) == null) {
            aVar.f6864a = new h(aVar, 0);
        }
        return (h) aVar.f6864a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f6834h == null) {
            this.f6834h = new a(0, this);
        }
        a aVar = this.f6834h;
        if (((h) aVar.f6865b) == null) {
            aVar.f6865b = new h(aVar, 1);
        }
        return (h) aVar.f6865b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f6872c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f6834h == null) {
            this.f6834h = new a(0, this);
        }
        a aVar = this.f6834h;
        if (((j) aVar.f6866c) == null) {
            aVar.f6866c = new j(aVar);
        }
        return (j) aVar.f6866c;
    }
}
