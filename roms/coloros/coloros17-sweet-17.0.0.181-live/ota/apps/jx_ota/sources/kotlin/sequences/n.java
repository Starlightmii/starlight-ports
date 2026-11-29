package kotlin.sequences;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends hg.c {
    public static j a0(final Type type, sf.b nextFunction) {
        kotlin.jvm.internal.j.g(nextFunction, "nextFunction");
        return type == null ? e.f10947a : new i(new sf.a() { // from class: kotlin.sequences.SequencesKt__SequencesKt$generateSequence$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Object mo43invoke() {
                return type;
            }
        }, nextFunction);
    }

    public static g b0(u uVar, sf.b bVar) {
        i iVar = new i(uVar, bVar);
        SequencesKt___SequencesKt$filterNotNull$1 predicate = new sf.b() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1
            @Override // sf.b
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj == null);
            }
        };
        kotlin.jvm.internal.j.g(predicate, "predicate");
        return new g(iVar, false, predicate);
    }

    public static List c0(j jVar) {
        Iterator it = jVar.iterator();
        if (!it.hasNext()) {
            return EmptyList.INSTANCE;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return o9.e.E(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
