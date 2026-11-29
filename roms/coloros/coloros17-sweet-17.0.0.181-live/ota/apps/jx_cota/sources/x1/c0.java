package x1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends m0 implements f0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c0 f10257i = new c0();
    public static final int j = o0.c(new o0[]{o0.BrowserCompatible, o0.WriteNonStringKeyAsString, o0.BrowserSecure});

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        g(xVar, obj, obj2, type, i7, false);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[PHI: r3
      0x0022: PHI (r3v35 java.util.Map) = (r3v2 java.util.Map), (r3v2 java.util.Map), (r3v2 java.util.Map), (r3v1 java.util.Map) binds: [B:16:0x002e, B:18:0x0032, B:205:0x0022, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x0269  */
    /* JADX WARN: Code duplicated, block: B:192:0x027f  */
    public final void g(x xVar, Object obj, Object obj2, Type type, int i7, boolean z10) {
        Map treeMap;
        boolean z11;
        Class<?> cls;
        f0 f0VarE;
        x xVar2;
        Type type2;
        f0 f0Var;
        i iVar;
        x xVar3 = xVar;
        int i10 = i7;
        n0 n0Var = xVar3.j;
        if (obj == null) {
            n0Var.N();
            return;
        }
        Map map = (Map) obj;
        int i11 = o0.MapSortField.f10352a;
        if ((n0Var.f10318c & i11) == 0 && (i11 & i10) == 0) {
            treeMap = map;
        } else {
            if (map instanceof s1.e) {
                map = ((s1.e) map).f8783i;
            }
            if ((map instanceof SortedMap) || (map instanceof LinkedHashMap)) {
                treeMap = map;
            } else {
                try {
                    treeMap = new TreeMap(map);
                } catch (Exception unused) {
                    treeMap = map;
                }
            }
        }
        if (xVar.g(obj)) {
            xVar.p(obj);
            return;
        }
        i0 i0Var = xVar3.f10378n;
        xVar3.l(i0Var, obj, obj2, 0);
        if (!z10) {
            try {
                n0Var.write(123);
            } catch (Throwable th) {
                th = th;
                xVar2 = xVar3;
                xVar2.f10378n = i0Var;
                throw th;
            }
        }
        char c5 = 1;
        xVar3.f10375k++;
        boolean zO = n0Var.o(o0.WriteClassName);
        k0 k0Var = xVar3.f10374i;
        if (zO) {
            String str = k0Var.f10297c;
            Class<?> cls2 = treeMap.getClass();
            if ((cls2 == s1.e.class || cls2 == HashMap.class || cls2 == LinkedHashMap.class) && treeMap.containsKey(str)) {
                z11 = true;
            } else {
                n0Var.F(str);
                n0Var.Q(obj.getClass().getName());
                z11 = false;
            }
        } else {
            z11 = true;
        }
        i iVar2 = null;
        Class<?> cls3 = null;
        f0 f0Var2 = null;
        for (Map.Entry entry : treeMap.entrySet()) {
            Object value = entry.getValue();
            Object key = entry.getKey();
            c5 = c5;
            ArrayList arrayList = xVar3.f10310f;
            if (arrayList != null && arrayList.size() > 0) {
                if (key == null || (key instanceof String)) {
                    d(xVar);
                } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                    s1.a.h(key);
                    d(xVar);
                }
            }
            ArrayList arrayList2 = this.f10310f;
            if (arrayList2 != null && arrayList2.size() > 0) {
                if (key == null || (key instanceof String)) {
                    d(xVar);
                } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                    s1.a.h(key);
                    d(xVar);
                }
            }
            ArrayList arrayList3 = xVar3.f10308c;
            if (arrayList3 != null && arrayList3.size() > 0) {
                if (key == null || (key instanceof String)) {
                    b(xVar);
                } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                    s1.a.h(key);
                    b(xVar);
                }
            }
            ArrayList arrayList4 = this.f10308c;
            if (arrayList4 != null && arrayList4.size() > 0) {
                if (key == null || (key instanceof String)) {
                    b(xVar);
                } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                    s1.a.h(key);
                    b(xVar);
                }
            }
            ArrayList arrayList5 = xVar3.f10309e;
            Object obj3 = key;
            if (arrayList5 != null && arrayList5.size() > 0) {
                if (key == null || (key instanceof String)) {
                    String str2 = (String) key;
                    e(xVar3, str2);
                    obj3 = str2;
                } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                    obj3 = key;
                    String strH = s1.a.h(key);
                    e(xVar3, strH);
                    obj3 = strH;
                }
            }
            obj3 = key;
            obj3 = key;
            ArrayList arrayList6 = this.f10309e;
            Object obj4 = obj3;
            if (arrayList6 != null && arrayList6.size() > 0) {
                if (obj3 == null || (obj3 instanceof String)) {
                    String str3 = (String) obj3;
                    e(xVar3, str3);
                    obj4 = str3;
                } else if (obj3.getClass().isPrimitive() || (obj3 instanceof Number)) {
                    obj4 = obj3;
                    String strH2 = s1.a.h(obj3);
                    e(xVar3, strH2);
                    obj4 = strH2;
                }
            }
            if (obj4 == null || (obj4 instanceof String)) {
                value = f(xVar3, iVar2, value, i10);
            } else if (!(obj4 instanceof Map) && !(obj4 instanceof Collection)) {
                s1.a.h(obj4);
                value = f(xVar3, iVar2, value, i10);
            }
            if (value != null || o0.a(n0Var.f10318c, i10, o0.WriteMapNullValue)) {
                if (obj4 instanceof String) {
                    String str4 = (String) obj4;
                    if (!z11) {
                        n0Var.write(44);
                    }
                    if (n0Var.o(o0.PrettyFormat)) {
                        xVar3.k();
                    }
                    n0Var.F(str4);
                } else {
                    if (!z11) {
                        n0Var.write(44);
                    }
                    if ((n0Var.n(j) || o0.b(i10, o0.WriteNonStringKeyAsString)) && !(obj4 instanceof Enum)) {
                        xVar3.n(s1.a.h(obj4));
                    } else {
                        xVar3.m(obj4);
                    }
                    n0Var.write(58);
                }
                if (value == null) {
                    n0Var.N();
                    z11 = false;
                } else {
                    Class<?> cls4 = value.getClass();
                    if (cls4 != cls3) {
                        cls = cls4;
                        f0VarE = k0Var.e(cls4);
                    } else {
                        cls = cls3;
                        f0VarE = f0Var2;
                    }
                    f0 f0Var3 = f0VarE;
                    if (o0.b(i10, o0.WriteClassName)) {
                        try {
                            if (f0Var3 instanceof y) {
                                if (type instanceof ParameterizedType) {
                                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                    if (actualTypeArguments.length == 2) {
                                        type2 = actualTypeArguments[c5];
                                    } else {
                                        type2 = null;
                                    }
                                } else {
                                    type2 = null;
                                }
                                f0Var = f0Var3;
                                Object obj5 = value;
                                iVar = null;
                                ((y) f0Var3).m(xVar3, obj5, obj4, type2, i10, false);
                                xVar3 = xVar;
                            } else {
                                f0 f0Var4 = f0Var3;
                                Object obj6 = value;
                                iVar = null;
                                x xVar4 = xVar;
                                f0Var4.a(xVar4, obj6, obj4, null, i7);
                                xVar3 = xVar4;
                                f0Var = f0Var4;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            xVar2 = xVar;
                            xVar2.f10378n = i0Var;
                            throw th;
                        }
                    } else {
                        f0 f0Var5 = f0Var3;
                        Object obj7 = value;
                        iVar = null;
                        x xVar5 = xVar;
                        f0Var5.a(xVar5, obj7, obj4, null, i7);
                        xVar3 = xVar5;
                        f0Var = f0Var5;
                    }
                    i10 = i7;
                    iVar2 = iVar;
                    cls3 = cls;
                    f0Var2 = f0Var;
                    z11 = false;
                    c5 = c5;
                }
            }
            iVar2 = null;
        }
        xVar3.f10378n = i0Var;
        xVar3.f10375k--;
        if (n0Var.o(o0.PrettyFormat) && treeMap.size() > 0) {
            xVar3.k();
        }
        if (z10) {
            return;
        }
        n0Var.write(125);
    }
}
