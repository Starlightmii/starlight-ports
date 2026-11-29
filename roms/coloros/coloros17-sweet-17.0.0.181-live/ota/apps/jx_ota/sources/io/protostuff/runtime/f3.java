package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class f3 implements io.protostuff.q, p {
    public static final Set d = Collections.emptySet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f10063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f10064b;
    public final m1 c;

    public f3(Class cls, ArrayList arrayList, m1 m1Var) {
        Iterator it = arrayList.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            int i10 = ((o) it.next()).f10140a;
            if (i10 > i9) {
                i9 = i10;
            }
        }
        this.f10063a = (i9 <= 100 || i9 < arrayList.size() * 2) ? new q(arrayList, i9) : new q(arrayList);
        new q0(this);
        this.c = m1Var;
        this.f10064b = cls;
    }

    public static void h(LinkedHashMap linkedHashMap, Class cls) {
        if (Object.class != cls.getSuperclass()) {
            h(linkedHashMap, cls.getSuperclass());
        }
        for (Field field : cls.getDeclaredFields()) {
            int modifiers = field.getModifiers();
            if (!Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers) && field.getAnnotation(io.protostuff.g.class) == null) {
                linkedHashMap.put(field.getName(), field);
            }
        }
    }

    @Override // io.protostuff.q
    public final void a(Object obj) {
    }

    @Override // io.protostuff.q
    public final Class b() {
        return this.f10064b;
    }

    @Override // io.protostuff.runtime.p
    public final List c() {
        return this.f10063a.c();
    }

    @Override // io.protostuff.q
    public final void d(io.protostuff.b bVar, Object obj) throws ProtobufException {
        while (true) {
            int i9 = bVar.i();
            if (i9 == 0) {
                return;
            }
            o oVarE = this.f10063a.e(i9);
            if (oVarE == null) {
                bVar.s(bVar.d);
            } else {
                oVarE.b(bVar, obj);
            }
        }
    }

    @Override // io.protostuff.runtime.p
    public final o e(int i9) {
        return this.f10063a.e(i9);
    }

    @Override // io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) {
        Iterator it = this.f10063a.c().iterator();
        while (it.hasNext()) {
            ((o) it.next()).c(pVar, obj);
        }
    }

    @Override // io.protostuff.runtime.p
    public final int g() {
        return this.f10063a.g();
    }

    @Override // io.protostuff.q
    public final Object newMessage() {
        return this.c.b();
    }
}
