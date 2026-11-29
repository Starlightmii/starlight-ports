package com.oplus.systemui.plugins.r8;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.JsonIOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.zj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0741zj implements Ao {
    public final /* synthetic */ int b = 0;
    public final Object c;
    public final Object d;
    public final Object e;

    public C0741zj(C0667x1 c0667x1, C0313ka c0313ka, G6 g6, List list) {
        this.c = c0667x1;
        this.d = c0313ka;
        this.e = list;
    }

    @Override // com.oplus.systemui.plugins.r8.Ao
    public final AbstractC0746zo a(Tb tb, Go go) {
        switch (this.b) {
            case 0:
                Class cls = go.a;
                if (!Object.class.isAssignableFrom(cls)) {
                    return null;
                }
                Hc.l((List) this.e);
                return AbstractC0601uj.a.r(cls) ? new C0713yj(cls, b(tb, go, cls, true)) : new C0685xj(((C0667x1) this.c).i(go), b(tb, go, cls, false));
            default:
                Class cls2 = (Class) this.c;
                Class cls3 = go.a;
                if (cls3 == cls2 || cls3 == ((Class) this.d)) {
                    return (AbstractC0746zo) this.e;
                }
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:60:0x0117  */
    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Code duplicated, block: B:64:0x0130  */
    /* JADX WARN: Code duplicated, block: B:67:0x0135  */
    /* JADX WARN: Code duplicated, block: B:68:0x0138  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0168 A[SYNTHETIC] */
    public LinkedHashMap b(Tb tb, Go go, Class cls, boolean z) {
        Type type;
        boolean z2;
        Method methodH;
        List list;
        List listSingletonList;
        int size;
        C0629vj c0629vj;
        int i;
        int i2;
        int i3;
        C0629vj c0629vj2;
        boolean z3;
        Go go2;
        Class cls2;
        boolean z4;
        int modifiers;
        boolean z5;
        InterfaceC0288jd interfaceC0288jd;
        AbstractC0746zo abstractC0746zoF;
        boolean z6;
        C0629vj c0629vj3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Go go3 = go;
            Class cls3 = cls;
            while (cls3 != Object.class) {
                Field[] declaredFields = cls3.getDeclaredFields();
                if (cls3 != cls && declaredFields.length > 0) {
                    Hc.l((List) this.e);
                }
                int length = declaredFields.length;
                boolean z7 = false;
                int i4 = 0;
                while (true) {
                    type = go3.b;
                    if (i4 < length) {
                        int i5 = length;
                        Field field = declaredFields[i4];
                        boolean zC = this.c(field, true);
                        boolean zC2 = this.c(field, z7);
                        if (zC || zC2) {
                            if (!z) {
                                z2 = true;
                                methodH = null;
                            } else if (Modifier.isStatic(field.getModifiers())) {
                                zC2 = z7;
                                z2 = true;
                                methodH = null;
                            } else {
                                z2 = true;
                                methodH = AbstractC0601uj.a.h(cls3, field);
                                AbstractC0601uj.e(methodH);
                                if (methodH.getAnnotation(InterfaceC0631vl.class) != null && field.getAnnotation(InterfaceC0631vl.class) == null) {
                                    throw new JsonIOException(com.heytap.log.a.C("@SerializedName on ", AbstractC0601uj.d(methodH, z7), " is not supported"));
                                }
                            }
                            if (methodH == null) {
                                AbstractC0601uj.e(field);
                            }
                            Type typeG = com.google.gson.internal.a.g(type, cls3, field.getGenericType(), new HashMap());
                            InterfaceC0631vl interfaceC0631vl = (InterfaceC0631vl) field.getAnnotation(InterfaceC0631vl.class);
                            if (interfaceC0631vl == null) {
                                listSingletonList = Collections.singletonList(FieldNamingPolicy.b.a(field));
                            } else {
                                String strValue = interfaceC0631vl.value();
                                String[] strArrAlternate = interfaceC0631vl.alternate();
                                if (strArrAlternate.length == 0) {
                                    listSingletonList = Collections.singletonList(strValue);
                                } else {
                                    ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
                                    arrayList.add(strValue);
                                    Collections.addAll(arrayList, strArrAlternate);
                                    list = arrayList;
                                }
                                size = list.size();
                                c0629vj = null;
                                i = 0;
                                while (i < size) {
                                    String str = (String) list.get(i);
                                    if (i != 0) {
                                        zC = false;
                                    }
                                    List list2 = list;
                                    go2 = new Go(typeG);
                                    Type type2 = typeG;
                                    cls2 = go2.a;
                                    if (cls2 == null && cls2.isPrimitive()) {
                                        z4 = z2;
                                    } else {
                                        z4 = false;
                                    }
                                    modifiers = field.getModifiers();
                                    if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                                        z5 = false;
                                    } else {
                                        z5 = z2;
                                    }
                                    int i6 = i4;
                                    interfaceC0288jd = (InterfaceC0288jd) field.getAnnotation(InterfaceC0288jd.class);
                                    Field field2 = field;
                                    if (interfaceC0288jd != null) {
                                        abstractC0746zoF = G6.b((C0667x1) this.c, tb, go2, interfaceC0288jd);
                                    } else {
                                        abstractC0746zoF = null;
                                    }
                                    int i7 = i5;
                                    if (abstractC0746zoF != null) {
                                        z6 = z2;
                                    } else {
                                        z6 = false;
                                    }
                                    if (abstractC0746zoF == null) {
                                        abstractC0746zoF = tb.f(go2);
                                    }
                                    Method method = methodH;
                                    int i8 = i;
                                    c0629vj3 = c0629vj;
                                    field = field2;
                                    int i9 = size;
                                    boolean z8 = zC;
                                    boolean z9 = z2;
                                    c0629vj = (C0629vj) linkedHashMap.put(str, new C0629vj(str, field, z8, zC2, method, z6, abstractC0746zoF, tb, go2, z4, z5));
                                    if (c0629vj3 == null) {
                                        c0629vj = c0629vj3;
                                    }
                                    tb = tb;
                                    zC = z8;
                                    zC2 = zC2;
                                    methodH = method;
                                    i5 = i7;
                                    z2 = z9;
                                    typeG = type2;
                                    list = list2;
                                    i4 = i6;
                                    size = i9;
                                    i = i8 + 1;
                                    this = this;
                                }
                                i2 = i4;
                                i3 = i5;
                                c0629vj2 = c0629vj;
                                z3 = false;
                                if (c0629vj2 == null) {
                                    throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + c0629vj2.a + "'; conflict is caused by fields " + AbstractC0601uj.c(c0629vj2.b) + " and " + AbstractC0601uj.c(field));
                                }
                            }
                            list = listSingletonList;
                            size = list.size();
                            c0629vj = null;
                            i = 0;
                            while (i < size) {
                                String str2 = (String) list.get(i);
                                if (i != 0) {
                                    zC = false;
                                }
                                List list3 = list;
                                go2 = new Go(typeG);
                                Type type3 = typeG;
                                cls2 = go2.a;
                                if (cls2 == null) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                modifiers = field.getModifiers();
                                if (Modifier.isStatic(modifiers)) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                int i10 = i4;
                                interfaceC0288jd = (InterfaceC0288jd) field.getAnnotation(InterfaceC0288jd.class);
                                Field field3 = field;
                                if (interfaceC0288jd != null) {
                                    abstractC0746zoF = G6.b((C0667x1) this.c, tb, go2, interfaceC0288jd);
                                } else {
                                    abstractC0746zoF = null;
                                }
                                int i11 = i5;
                                if (abstractC0746zoF != null) {
                                    z6 = z2;
                                } else {
                                    z6 = false;
                                }
                                if (abstractC0746zoF == null) {
                                    abstractC0746zoF = tb.f(go2);
                                }
                                Method method2 = methodH;
                                int i12 = i;
                                c0629vj3 = c0629vj;
                                field = field3;
                                int i13 = size;
                                boolean z10 = zC;
                                boolean z11 = z2;
                                c0629vj = (C0629vj) linkedHashMap.put(str2, new C0629vj(str2, field, z10, zC2, method2, z6, abstractC0746zoF, tb, go2, z4, z5));
                                if (c0629vj3 == null) {
                                    c0629vj = c0629vj3;
                                }
                                tb = tb;
                                zC = z10;
                                zC2 = zC2;
                                methodH = method2;
                                i5 = i11;
                                z2 = z11;
                                typeG = type3;
                                list = list3;
                                i4 = i10;
                                size = i13;
                                i = i12 + 1;
                                this = this;
                            }
                            i2 = i4;
                            i3 = i5;
                            c0629vj2 = c0629vj;
                            z3 = false;
                            if (c0629vj2 == null) {
                                throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + c0629vj2.a + "'; conflict is caused by fields " + AbstractC0601uj.c(c0629vj2.b) + " and " + AbstractC0601uj.c(field));
                            }
                        } else {
                            z3 = z7;
                            i2 = i4;
                            i3 = i5;
                        }
                        i4 = i2 + 1;
                        this = this;
                        tb = tb;
                        length = i3;
                        declaredFields = declaredFields;
                        z7 = z3;
                    }
                }
                go3 = new Go(com.google.gson.internal.a.g(type, cls3, cls3.getGenericSuperclass(), new HashMap()));
                cls3 = go3.a;
            }
        }
        return linkedHashMap;
    }

    public boolean c(Field field, boolean z) {
        Class<?> type = field.getType();
        C0313ka c0313ka = (C0313ka) this.d;
        c0313ka.getClass();
        if (C0313ka.c(type)) {
            return false;
        }
        c0313ka.b(z);
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || C0313ka.c(field.getType())) {
            return false;
        }
        List list = z ? c0313ka.b : c0313ka.c;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public String toString() {
        switch (this.b) {
            case 1:
                return "Factory[type=" + ((Class) this.d).getName() + "+" + ((Class) this.c).getName() + ",adapter=" + ((AbstractC0746zo) this.e) + "]";
            default:
                return super.toString();
        }
    }

    public C0741zj(Class cls, Class cls2, AbstractC0746zo abstractC0746zo) {
        this.c = cls;
        this.d = cls2;
        this.e = abstractC0746zo;
    }
}
