package com.coui.animatekit.core.manager;

import android.view.View;
import com.coui.animatekit.core.engine.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.jvm.internal.j;
import kotlin.sequences.f;
import kotlin.sequences.n;
import kotlin.text.o;
import o9.e;
import z0.g;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f3173f = LazyKt.lazy(new sf.a() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$Companion$DEFAULT$2
        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final c mo43invoke() {
            return new c();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3174a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f3175b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f3176e = new d(this, 1);

    public final Integer a(final Object obj, g gVar) {
        Object next;
        CopyOnWriteArrayList copyOnWriteArrayList = this.d;
        j.g(copyOnWriteArrayList, "<this>");
        f fVar = new f(n.b0(new u(copyOnWriteArrayList, 0), new sf.b() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$resolveAlias$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // sf.b
            public final String invoke(a aVar) {
                Object target = obj;
                ((com.coui.animatekit.core.a) aVar).getClass();
                j.g(target, "target");
                View view = target instanceof View ? (View) target : null;
                if (view == null) {
                    return null;
                }
                Object tag = view.getTag(346611072);
                if (tag instanceof String) {
                    return (String) tag;
                }
                return null;
            }
        }));
        do {
            if (!fVar.hasNext()) {
                next = null;
                break;
            }
            next = fVar.next();
        } while (o.h0((String) next));
        String str = (String) next;
        if (str == null) {
            return null;
        }
        return Integer.valueOf((str.hashCode() * 31) + gVar.getKey());
    }

    public final int b(int i9, final Object target) {
        List<com.coui.animatekit.core.engine.c> listE;
        j.g(target, "target");
        synchronized (this.f3174a) {
            Collection collectionValues = this.f3175b.values();
            j.g(collectionValues, "<this>");
            kotlin.sequences.g gVar = new kotlin.sequences.g(new u(collectionValues, 0), true, new sf.b() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$cancelByTarget$toCancel$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // sf.b
                public final Boolean invoke(com.coui.animatekit.core.engine.c it) {
                    j.g(it, "it");
                    return Boolean.valueOf(it.g().a() == target);
                }
            });
            AnimationRegistry$cancelByTarget$toCancel$1$2 selector = new sf.b() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$cancelByTarget$toCancel$1$2
                @Override // sf.b
                public final Integer invoke(com.coui.animatekit.core.engine.c it) {
                    j.g(it, "it");
                    return Integer.valueOf(System.identityHashCode(it));
                }
            };
            j.g(selector, "selector");
            kotlin.sequences.b bVar = new kotlin.sequences.b(new f(gVar), selector);
            if (bVar.hasNext()) {
                Object next = bVar.next();
                if (bVar.hasNext()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    while (bVar.hasNext()) {
                        arrayList.add(bVar.next());
                    }
                    listE = arrayList;
                } else {
                    listE = e.E(next);
                }
            } else {
                listE = EmptyList.INSTANCE;
            }
            for (com.coui.animatekit.core.engine.c cVar : listE) {
                cVar.f3133b = true;
                c(cVar);
            }
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            ((com.coui.animatekit.core.engine.c) it.next()).f(i9);
        }
        return listE.size();
    }

    public final void c(com.coui.animatekit.core.engine.c cVar) {
        z0.f fVarG = cVar.g();
        Object objA = fVarG.a();
        g gVarB = fVarG.b();
        int iHashCode = (objA.hashCode() * 31) + gVarB.getKey();
        LinkedHashMap linkedHashMap = this.f3175b;
        if (linkedHashMap.get(Integer.valueOf(iHashCode)) == cVar) {
            linkedHashMap.remove(Integer.valueOf(iHashCode));
        }
        z0.f fVarG2 = cVar.g();
        Integer numA = a(fVarG2.a(), fVarG2.b());
        if (numA != null) {
            LinkedHashMap linkedHashMap2 = this.c;
            if (linkedHashMap2.get(numA) == cVar) {
                linkedHashMap2.remove(numA);
            }
        }
    }
}
