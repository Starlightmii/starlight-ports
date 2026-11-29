package io.protostuff;

import io.protostuff.runtime.f1;
import java.util.Collection;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f9996b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9997a;

    static {
        CollectionSchema$MessageFactories[] collectionSchema$MessageFactoriesArrValues = CollectionSchema$MessageFactories.values();
        f9996b = new HashSet(collectionSchema$MessageFactoriesArrValues.length);
        for (CollectionSchema$MessageFactories collectionSchema$MessageFactories : collectionSchema$MessageFactoriesArrValues) {
            f9996b.add(collectionSchema$MessageFactories.name());
        }
    }

    public f(e eVar) {
        new d(this);
        this.f9997a = eVar;
    }

    @Override // io.protostuff.q
    public final /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // io.protostuff.q
    public final Class b() {
        return Collection.class;
    }

    @Override // io.protostuff.q
    public final void d(b bVar, Object obj) throws ProtostuffException {
        Collection collection = (Collection) obj;
        while (true) {
            int i9 = bVar.i();
            if (i9 == 0) {
                return;
            }
            if (i9 != 1) {
                throw new ProtostuffException("The collection was incorrectly serialized.");
            }
            ((f1) this).c.d(bVar, collection);
        }
    }

    @Override // io.protostuff.q
    public final void f(p pVar, Object obj) {
        for (Object obj2 : (Collection) obj) {
            if (obj2 != null) {
                ((f1) this).c.k(pVar, obj2);
            }
        }
    }

    @Override // io.protostuff.q
    public final Object newMessage() {
        return this.f9997a.newMessage();
    }
}
