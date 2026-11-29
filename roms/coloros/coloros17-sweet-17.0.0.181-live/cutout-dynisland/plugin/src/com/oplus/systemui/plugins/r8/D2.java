package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class D2 extends AbstractC0746zo {
    public static final C2 d = new C2(0);
    public final /* synthetic */ int a = 2;
    public final Object b;
    public final Object c;

    public D2(Tb tb, AbstractC0746zo abstractC0746zo, Class cls) {
        this.b = new Bo(tb, abstractC0746zo, cls);
        this.c = cls;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        switch (this.a) {
            case 0:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                c0456pd.a();
                while (c0456pd.G()) {
                    arrayList.add(((AbstractC0746zo) ((Bo) this.b).c).a(c0456pd));
                }
                c0456pd.A();
                int size = arrayList.size();
                Class cls = (Class) this.c;
                if (!cls.isPrimitive()) {
                    return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
                }
                Object objNewInstance = Array.newInstance((Class<?>) cls, size);
                for (int i = 0; i < size; i++) {
                    Array.set(objNewInstance, i, arrayList.get(i));
                }
                return objNewInstance;
            case 1:
                if (c0456pd.T() == JsonToken.j) {
                    c0456pd.P();
                    return null;
                }
                Collection collection = (Collection) ((InterfaceC0348lh) this.c).m();
                c0456pd.a();
                while (c0456pd.G()) {
                    collection.add(((AbstractC0746zo) ((Bo) this.b).c).a(c0456pd));
                }
                c0456pd.A();
                return collection;
            default:
                Object objA = ((Co) this.b).d.a(c0456pd);
                if (objA != null) {
                    Class cls2 = (Class) this.c;
                    if (!cls2.isInstance(objA)) {
                        throw new JsonSyntaxException("Expected a " + cls2.getName() + " but was " + objA.getClass().getName() + "; at path " + c0456pd.F());
                    }
                }
                return objA;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                if (obj == null) {
                    c0595ud.E();
                } else {
                    c0595ud.b();
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        ((Bo) this.b).b(c0595ud, Array.get(obj, i));
                    }
                    c0595ud.A();
                }
                break;
            case 1:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    c0595ud.E();
                } else {
                    c0595ud.b();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((Bo) this.b).b(c0595ud, it.next());
                    }
                    c0595ud.A();
                }
                break;
            default:
                ((Co) this.b).d.b(c0595ud, obj);
                break;
        }
    }

    public D2(Tb tb, Type type, AbstractC0746zo abstractC0746zo, InterfaceC0348lh interfaceC0348lh) {
        this.b = new Bo(tb, abstractC0746zo, type);
        this.c = interfaceC0348lh;
    }

    public D2(Co co, Class cls) {
        this.b = co;
        this.c = cls;
    }
}
