package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i6 extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6388a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f6389b;
    public final /* synthetic */ Object c;

    public i6(g4 g4Var, Map.Entry entry) {
        this.f6389b = entry;
        this.c = g4Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f6388a) {
            case 0:
                break;
        }
        return this.f6389b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.f6388a) {
            case 0:
                Map.Entry entry = this.f6389b;
                entry.getKey();
                return ((k6) this.c).a(entry.getValue());
            default:
                return ((Map) this.f6389b.getValue()).get(((c8) ((g4) this.c).f6363e).d);
        }
    }

    @Override // com.google.common.collect.y, java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f6388a) {
            case 1:
                Map map = (Map) this.f6389b.getValue();
                Object obj2 = ((c8) ((g4) this.c).f6363e).d;
                obj.getClass();
                return map.put(obj2, obj);
            default:
                return super.setValue(obj);
        }
    }

    public i6(Map.Entry entry, k6 k6Var) {
        this.f6389b = entry;
        this.c = k6Var;
    }
}
