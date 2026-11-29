package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6370b;
    public final /* synthetic */ Map c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i9, Map map) {
        super(0);
        this.f6370b = i9;
        this.c = map;
    }

    @Override // com.google.common.collect.j6
    public final Map a() {
        switch (this.f6370b) {
            case 0:
                return (j) this.c;
            case 1:
                return (f0) this.c;
            case 2:
                return (l6) this.c;
            default:
                return (g8) this.c;
        }
    }

    @Override // com.google.common.collect.j6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f6370b) {
            case 0:
                Set setEntrySet = ((j) this.c).d.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f6370b) {
            case 0:
                return new i((j) this.c);
            case 1:
                return ((f0) this.c).d.b();
            case 2:
                return ((l6) this.c).a();
            default:
                g8 g8Var = (g8) this.c;
                Set setKeySet = ((b0) g8Var.f6367e).keySet();
                b0 b0Var = (b0) g8Var.f6367e;
                Objects.requireNonNull(b0Var);
                return new h4(setKeySet.iterator(), new f6(b0Var, 2), 1);
        }
    }

    @Override // com.google.common.collect.j6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f6370b) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractMapBasedMultimap.access$300(((j) this.c).f6393e, entry.getKey());
                return true;
            case 3:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                Objects.requireNonNull(entry2);
                ((b0) ((g8) this.c).f6367e).keySet().remove(entry2.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }
}
