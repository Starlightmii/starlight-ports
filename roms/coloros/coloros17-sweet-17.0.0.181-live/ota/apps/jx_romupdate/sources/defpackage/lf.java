package defpackage;

import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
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

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class lf implements kf {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ lf(int i) {
        this.a = i;
    }

    @Override // defpackage.kf
    public final jf a(bc bcVar, pf pfVar) {
        jf jfVar;
        switch (this.a) {
            case 0:
                if (pfVar.a == ((Class) this.b)) {
                    return (jf) this.c;
                }
                return null;
            case 1:
                Class<?> cls = pfVar.a;
                if (!((Class) this.b).isAssignableFrom(cls)) {
                    return null;
                }
                t3 t3Var = new t3(2);
                t3Var.b = this;
                t3Var.c = cls;
                VarHandle.storeStoreFence();
                return t3Var;
            default:
                Class cls2 = pfVar.a;
                if (!Object.class.isAssignableFrom(cls2)) {
                    return null;
                }
                List list = Collections.EMPTY_LIST;
                yb.l();
                g8 g8Var = lc.a;
                if (g8Var.C(cls2)) {
                    pc pcVar = new pc(b(bcVar, pfVar, cls2, true));
                    pcVar.d = new HashMap();
                    Constructor constructorK = g8Var.k(cls2);
                    pcVar.b = constructorK;
                    lc.e(constructorK);
                    String[] strArrZ = g8Var.z(cls2);
                    for (int i = 0; i < strArrZ.length; i++) {
                        pcVar.d.put(strArrZ[i], Integer.valueOf(i));
                    }
                    Class<?>[] parameterTypes = pcVar.b.getParameterTypes();
                    pcVar.c = new Object[parameterTypes.length];
                    for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                        pcVar.c[i2] = pc.e.get(parameterTypes[i2]);
                    }
                    VarHandle.storeStoreFence();
                    jfVar = pcVar;
                } else {
                    jb jbVarH = ((i1) this.b).h(pfVar);
                    oc ocVar = new oc(b(bcVar, pfVar, cls2, false));
                    ocVar.b = jbVarH;
                    VarHandle.storeStoreFence();
                    jfVar = ocVar;
                }
                return jfVar;
        }
    }

    public LinkedHashMap b(bc bcVar, pf pfVar, Class cls, boolean z) {
        boolean z2;
        Method methodH;
        Field[] fieldArr;
        List listSingletonList;
        int i;
        int i2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            pf pfVar2 = pfVar;
            Class cls2 = cls;
            while (true) {
                Type type = pfVar2.b;
                if (cls2 == Object.class) {
                    break;
                }
                Field[] declaredFields = cls2.getDeclaredFields();
                if (cls2 != cls && declaredFields.length > 0) {
                    List list = Collections.EMPTY_LIST;
                    yb.l();
                }
                int length = declaredFields.length;
                boolean z3 = false;
                int i3 = 0;
                while (i3 < length) {
                    Field field = declaredFields[i3];
                    boolean zC = this.c(field, true);
                    boolean zC2 = this.c(field, z3);
                    if (zC || zC2) {
                        if (!z) {
                            z2 = true;
                            methodH = null;
                        } else if (Modifier.isStatic(field.getModifiers())) {
                            zC2 = z3;
                            z2 = true;
                            methodH = null;
                        } else {
                            z2 = true;
                            methodH = lc.a.h(cls2, field);
                            lc.e(methodH);
                            if (methodH.getAnnotation(rd.class) != null && field.getAnnotation(rd.class) == null) {
                                throw new q8(a9.d("@SerializedName on ", lc.d(methodH, z3), " is not supported"));
                            }
                        }
                        if (methodH == null) {
                            lc.e(field);
                        }
                        Type typeG = g8.G(type, cls2, field.getGenericType(), new HashMap());
                        rd rdVar = (rd) field.getAnnotation(rd.class);
                        if (rdVar == null) {
                            listSingletonList = Collections.singletonList(field.getName());
                            fieldArr = declaredFields;
                        } else {
                            String strValue = rdVar.value();
                            String[] strArrAlternate = rdVar.alternate();
                            fieldArr = declaredFields;
                            if (strArrAlternate.length == 0) {
                                listSingletonList = Collections.singletonList(strValue);
                            } else {
                                ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
                                arrayList.add(strValue);
                                Collections.addAll(arrayList, strArrAlternate);
                                listSingletonList = arrayList;
                            }
                        }
                        int size = listSingletonList.size();
                        int i4 = 0;
                        mc mcVar = null;
                        while (i4 < size) {
                            int i5 = size;
                            String str = (String) listSingletonList.get(i4);
                            if (i4 != 0) {
                                zC = false;
                            }
                            int i6 = i4;
                            pf pfVar3 = new pf(typeG);
                            int i7 = length;
                            Class cls3 = pfVar3.a;
                            boolean z4 = (cls3 == null || !cls3.isPrimitive()) ? false : z2;
                            int modifiers = field.getModifiers();
                            boolean z5 = (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) ? z2 : false;
                            int i8 = i3;
                            n8 n8Var = (n8) field.getAnnotation(n8.class);
                            List list2 = listSingletonList;
                            jf jfVarB = n8Var != null ? g5.b((i1) this.b, bcVar, pfVar3, n8Var) : null;
                            boolean z6 = jfVarB != null ? z2 : false;
                            if (jfVarB == null) {
                                jfVarB = bcVar.e(pfVar3);
                            }
                            mc mcVar2 = new mc();
                            mcVar2.f = methodH;
                            mcVar2.g = z6;
                            mcVar2.h = jfVarB;
                            mcVar2.i = bcVar;
                            mcVar2.j = pfVar3;
                            mcVar2.k = z4;
                            mcVar2.l = z5;
                            mcVar2.a = str;
                            mcVar2.b = field;
                            mcVar2.c = field.getName();
                            mcVar2.d = zC;
                            mcVar2.e = zC2;
                            VarHandle.storeStoreFence();
                            mc mcVar3 = (mc) linkedHashMap.put(str, mcVar2);
                            if (mcVar == null) {
                                mcVar = mcVar3;
                            }
                            i4 = i6 + 1;
                            this = this;
                            size = i5;
                            length = i7;
                            typeG = typeG;
                            i3 = i8;
                            listSingletonList = list2;
                        }
                        i = length;
                        i2 = i3;
                        if (mcVar != null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + mcVar.a + "'; conflict is caused by fields " + lc.c(mcVar.b) + " and " + lc.c(field));
                        }
                    } else {
                        fieldArr = declaredFields;
                        i = length;
                        i2 = i3;
                    }
                    i3 = i2 + 1;
                    this = this;
                    declaredFields = fieldArr;
                    length = i;
                    z3 = false;
                }
                pfVar2 = new pf(g8.G(type, cls2, cls2.getGenericSuperclass(), new HashMap()));
                cls2 = pfVar2.a;
            }
        }
        return linkedHashMap;
    }

    public boolean c(Field field, boolean z) {
        m6 m6Var = (m6) this.c;
        Class<?> type = field.getType();
        m6Var.getClass();
        if (m6.c(type)) {
            return false;
        }
        m6Var.b(z);
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || m6.c(field.getType())) {
            return false;
        }
        List list = z ? m6Var.a : m6Var.b;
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
        switch (this.a) {
            case 0:
                return "Factory[type=" + ((Class) this.b).getName() + ",adapter=" + ((jf) this.c) + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.b).getName() + ",adapter=" + ((jf) this.c) + "]";
            default:
                return super.toString();
        }
    }
}
