package com.google.common.collect;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class i implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f6382b;
    public Object c;
    public Object d;

    public i(StandardTable standardTable) {
        this.f6381a = 3;
        this.f6382b = standardTable.backingMap.entrySet().iterator();
        this.d = Iterators$EmptyModifiableIterator.INSTANCE;
    }

    public void a() {
        q qVar = (q) this.d;
        qVar.b();
        if (qVar.f6460b != ((Collection) this.c)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6381a) {
            case 0:
                return this.f6382b.hasNext();
            case 1:
                return this.f6382b.hasNext();
            case 2:
                a();
                return this.f6382b.hasNext();
            default:
                return this.f6382b.hasNext() || ((Iterator) this.d).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6381a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f6382b.next();
                this.c = (Collection) entry.getValue();
                return ((j) this.d).d(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f6382b.next();
                this.c = entry2;
                return entry2.getKey();
            case 2:
                a();
                return this.f6382b.next();
            default:
                if (!((Iterator) this.d).hasNext()) {
                    Map.Entry entry3 = (Map.Entry) this.f6382b.next();
                    this.c = entry3;
                    this.d = ((Map) entry3.getValue()).entrySet().iterator();
                }
                Objects.requireNonNull((Map.Entry) this.c);
                Map.Entry entry4 = (Map.Entry) ((Iterator) this.d).next();
                return new Tables$ImmutableCell(((Map.Entry) this.c).getKey(), entry4.getKey(), entry4.getValue());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6381a) {
            case 0:
                com.google.common.base.y.p("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                this.f6382b.remove();
                AbstractMapBasedMultimap.access$220(((j) this.d).f6393e, ((Collection) this.c).size());
                ((Collection) this.c).clear();
                this.c = null;
                break;
            case 1:
                com.google.common.base.y.p("no calls to next() since the last call to remove()", ((Map.Entry) this.c) != null);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                this.f6382b.remove();
                AbstractMapBasedMultimap.access$220((AbstractMapBasedMultimap) ((k) this.d).d, collection.size());
                collection.clear();
                this.c = null;
                break;
            case 2:
                this.f6382b.remove();
                q qVar = (q) this.d;
                AbstractMapBasedMultimap.access$210(qVar.f6461e);
                qVar.h();
                break;
            default:
                ((Iterator) this.d).remove();
                Map.Entry entry = (Map.Entry) this.c;
                Objects.requireNonNull(entry);
                if (((Map) entry.getValue()).isEmpty()) {
                    this.f6382b.remove();
                    this.c = null;
                }
                break;
        }
    }

    public i(q qVar) {
        this.f6381a = 2;
        this.d = qVar;
        Collection collection = qVar.f6460b;
        this.c = collection;
        this.f6382b = AbstractMapBasedMultimap.access$100(collection);
    }

    public i(q qVar, Iterator it) {
        this.f6381a = 2;
        this.d = qVar;
        this.c = qVar.f6460b;
        this.f6382b = it;
    }

    public i(k kVar, Iterator it) {
        this.f6381a = 1;
        this.f6382b = it;
        this.d = kVar;
    }

    public i(j jVar) {
        this.f6381a = 0;
        this.d = jVar;
        this.f6382b = jVar.d.entrySet().iterator();
    }
}
