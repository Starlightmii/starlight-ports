package com.google.gson.internal.bind;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.internal.Excluder;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements com.google.gson.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a5.g f6990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FieldNamingPolicy f6991b;
    public final Excluder c;
    public final List d;

    public static abstract class Adapter<T, A> extends com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f6992a;

        public Adapter(LinkedHashMap linkedHashMap) {
            this.f6992a = linkedHashMap;
        }

        @Override // com.google.gson.l
        public final Object b(s7.b bVar) throws IOException {
            if (bVar.x() == JsonToken.NULL) {
                bVar.t();
                return null;
            }
            Object objD = d();
            try {
                bVar.b();
                while (bVar.k()) {
                    j jVar = (j) this.f6992a.get(bVar.r());
                    if (jVar == null || !jVar.f7031e) {
                        bVar.D();
                    } else {
                        f(objD, bVar, jVar);
                    }
                }
                bVar.f();
                return e(objD);
            } catch (IllegalAccessException e3) {
                v6.a aVar = q7.c.f12646a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
            } catch (IllegalStateException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // com.google.gson.l
        public final void c(s7.c cVar, Object obj) throws IOException {
            if (obj == null) {
                cVar.i();
                return;
            }
            cVar.c();
            try {
                Iterator it = this.f6992a.values().iterator();
                while (it.hasNext()) {
                    ((j) it.next()).a(cVar, obj);
                }
                cVar.f();
            } catch (IllegalAccessException e3) {
                v6.a aVar = q7.c.f12646a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
            }
        }

        public abstract Object d();

        public abstract Object e(Object obj);

        public abstract void f(Object obj, s7.b bVar, j jVar);
    }

    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.gson.internal.i f6993b;

        public FieldReflectionAdapter(com.google.gson.internal.i iVar, LinkedHashMap linkedHashMap) {
            super(linkedHashMap);
            this.f6993b = iVar;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return this.f6993b.l();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, s7.b bVar, j jVar) throws IllegalAccessException {
            Object objB = jVar.f7035i.b(bVar);
            if (objB == null && jVar.f7038l) {
                return;
            }
            Field field = jVar.f7030b;
            if (jVar.f7032f) {
                ReflectiveTypeAdapterFactory.a(obj, field);
            } else if (jVar.f7039m) {
                throw new JsonIOException(androidx.view.e.D("Cannot set value of 'static final' ", q7.c.d(field, false)));
            }
            field.set(obj, objB);
        }
    }

    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HashMap f6994e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Constructor f6995b;
        public final Object[] c;
        public final HashMap d;

        static {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            f6994e = map;
        }

        public RecordAdapter(Class cls, LinkedHashMap linkedHashMap, boolean z10) {
            super(linkedHashMap);
            this.d = new HashMap();
            v6.a aVar = q7.c.f12646a;
            Constructor constructorT = aVar.t(cls);
            this.f6995b = constructorT;
            if (z10) {
                ReflectiveTypeAdapterFactory.a(null, constructorT);
            } else {
                q7.c.e(constructorT);
            }
            String[] strArrY = aVar.y(cls);
            for (int i9 = 0; i9 < strArrY.length; i9++) {
                this.d.put(strArrY[i9], Integer.valueOf(i9));
            }
            Class<?>[] parameterTypes = this.f6995b.getParameterTypes();
            this.c = new Object[parameterTypes.length];
            for (int i10 = 0; i10 < parameterTypes.length; i10++) {
                this.c[i10] = f6994e.get(parameterTypes[i10]);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return (Object[]) this.c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            Object[] objArr = (Object[]) obj;
            Constructor constructor = this.f6995b;
            try {
                return constructor.newInstance(objArr);
            } catch (IllegalAccessException e3) {
                v6.a aVar = q7.c.f12646a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
            } catch (IllegalArgumentException | InstantiationException e10) {
                throw new RuntimeException("Failed to invoke constructor '" + q7.c.b(constructor) + "' with args " + Arrays.toString(objArr), e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to invoke constructor '" + q7.c.b(constructor) + "' with args " + Arrays.toString(objArr), e11.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, s7.b bVar, j jVar) {
            Object[] objArr = (Object[]) obj;
            HashMap map = this.d;
            String str = jVar.c;
            Integer num = (Integer) map.get(str);
            if (num == null) {
                throw new IllegalStateException("Could not find the index in the constructor '" + q7.c.b(this.f6995b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
            }
            int iIntValue = num.intValue();
            Object objB = jVar.f7035i.b(bVar);
            if (objB != null || !jVar.f7038l) {
                objArr[iIntValue] = objB;
            } else {
                StringBuilder sbV = androidx.view.e.v("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                sbV.append(bVar.h());
                throw new JsonParseException(sbV.toString());
            }
        }
    }

    public ReflectiveTypeAdapterFactory(a5.g gVar, FieldNamingPolicy fieldNamingPolicy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.f6990a = gVar;
        this.f6991b = fieldNamingPolicy;
        this.c = excluder;
        this.d = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!com.google.gson.internal.l.f7080a.a(obj, accessibleObject)) {
            throw new JsonIOException(androidx.view.e.l(q7.c.d(accessibleObject, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    @Override // com.google.gson.m
    public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
        Class cls = aVar.f12769a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultE = com.google.gson.internal.a.e(this.d);
        if (reflectionAccessFilter$FilterResultE != ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
            boolean z10 = reflectionAccessFilter$FilterResultE == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE;
            return q7.c.f12646a.D(cls) ? new RecordAdapter(cls, c(bVar, aVar, cls, z10, true), z10) : new FieldReflectionAdapter(this.f6990a.b(aVar), c(bVar, aVar, cls, z10, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:0x013e  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0153  */
    /* JADX WARN: Code duplicated, block: B:76:0x0161  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x016c  */
    /* JADX WARN: Code duplicated, block: B:80:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0171  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:99:0x0204 A[SYNTHETIC] */
    public final LinkedHashMap c(com.google.gson.b bVar, r7.a aVar, Class cls, boolean z10, boolean z11) {
        boolean z12;
        Method method;
        Type typeK;
        o7.b bVar2;
        String strValue;
        String[] strArrAlternate;
        List listSingletonList;
        List list;
        int size;
        boolean z13;
        j jVar;
        int i9;
        List list2;
        Field field;
        int i10;
        int i11;
        boolean z14;
        Field[] fieldArr;
        Class cls2;
        r7.a aVar2;
        LinkedHashMap linkedHashMap;
        j jVar2;
        boolean z15;
        j jVar3;
        boolean z16;
        r7.a aVar3;
        Class cls3;
        boolean z17;
        int modifiers;
        boolean z18;
        o7.a aVar4;
        com.google.gson.l lVarG;
        boolean z19;
        j jVar4;
        Class cls4 = cls;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap2;
        }
        r7.a aVar5 = aVar;
        boolean z20 = z10;
        Class cls5 = cls4;
        while (cls5 != Object.class) {
            Field[] declaredFields = cls5.getDeclaredFields();
            boolean z21 = true;
            boolean z22 = false;
            if (cls5 != cls4 && declaredFields.length > 0) {
                ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultE = com.google.gson.internal.a.e(this.d);
                if (reflectionAccessFilter$FilterResultE == ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls5 + " (supertype of " + cls4 + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z20 = reflectionAccessFilter$FilterResultE == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE;
            }
            boolean z23 = z20;
            int length = declaredFields.length;
            int i12 = 0;
            while (i12 < length) {
                Field field2 = declaredFields[i12];
                boolean zD = this.d(field2, z21);
                boolean zD2 = this.d(field2, z22);
                if (zD || zD2) {
                    if (z11) {
                        if (Modifier.isStatic(field2.getModifiers())) {
                            z12 = z22;
                        } else {
                            Method methodR = q7.c.f12646a.r(cls5, field2);
                            if (!z23) {
                                q7.c.e(methodR);
                            }
                            if (methodR.getAnnotation(o7.b.class) != null && field2.getAnnotation(o7.b.class) == null) {
                                throw new JsonIOException(dc.a.u("@SerializedName on ", q7.c.d(methodR, z22), " is not supported"));
                            }
                            z12 = zD2;
                            method = methodR;
                        }
                        if (!z23 && method == null) {
                            q7.c.e(field2);
                        }
                        typeK = com.google.gson.internal.a.k(aVar5.f12770b, cls5, field2.getGenericType(), new HashMap());
                        bVar2 = (o7.b) field2.getAnnotation(o7.b.class);
                        if (bVar2 == null) {
                            listSingletonList = Collections.singletonList(this.f6991b.translateName(field2));
                        } else {
                            strValue = bVar2.value();
                            strArrAlternate = bVar2.alternate();
                            if (strArrAlternate.length == 0) {
                                listSingletonList = Collections.singletonList(strValue);
                            } else {
                                ArrayList arrayList = new ArrayList(strArrAlternate.length + (z21 ? 1 : 0));
                                arrayList.add(strValue);
                                Collections.addAll(arrayList, strArrAlternate);
                                list = arrayList;
                            }
                            size = list.size();
                            z13 = zD;
                            jVar = null;
                            i9 = 0;
                            list2 = list;
                            while (i9 < size) {
                                jVar3 = jVar;
                                String str = (String) list2.get(i9);
                                if (i9 != 0) {
                                    z16 = false;
                                } else {
                                    z16 = z13;
                                }
                                aVar3 = new r7.a(typeK);
                                cls3 = aVar3.f12769a;
                                if (cls3 == null && cls3.isPrimitive()) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                modifiers = field2.getModifiers();
                                if (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) {
                                    z18 = false;
                                } else {
                                    z18 = true;
                                }
                                aVar4 = (o7.a) field2.getAnnotation(o7.a.class);
                                int i13 = i9;
                                if (aVar4 != null) {
                                    lVarG = JsonAdapterAnnotationTypeAdapterFactory.a(this.f6990a, bVar, aVar3, aVar4);
                                } else {
                                    lVarG = null;
                                }
                                if (lVarG != null) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                if (lVarG == null) {
                                    lVarG = bVar.g(aVar3);
                                }
                                int i14 = size;
                                List list3 = list2;
                                Field field3 = field2;
                                int i15 = i12;
                                int i16 = length;
                                Type type = typeK;
                                Field[] fieldArr2 = declaredFields;
                                Class cls6 = cls5;
                                r7.a aVar6 = aVar5;
                                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                jVar4 = (j) linkedHashMap3.put(str, new j(str, field2, z16, z12, z23, method, z19, lVarG, bVar, aVar3, z17, z18));
                                if (jVar3 == null) {
                                    jVar = jVar4;
                                } else {
                                    jVar = jVar3;
                                }
                                i9 = i13 + 1;
                                this = this;
                                cls5 = cls6;
                                linkedHashMap2 = linkedHashMap3;
                                z13 = z16;
                                z21 = true;
                                aVar5 = aVar6;
                                declaredFields = fieldArr2;
                                size = i14;
                                list2 = list3;
                                field2 = field3;
                                i12 = i15;
                                length = i16;
                                typeK = type;
                                bVar = bVar;
                            }
                            field = field2;
                            i10 = i12;
                            i11 = length;
                            z14 = z21;
                            fieldArr = declaredFields;
                            cls2 = cls5;
                            aVar2 = aVar5;
                            linkedHashMap = linkedHashMap2;
                            jVar2 = jVar;
                            z15 = false;
                            if (jVar2 == null) {
                                throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + jVar2.f7029a + "'; conflict is caused by fields " + q7.c.c(jVar2.f7030b) + " and " + q7.c.c(field));
                            }
                        }
                        list = listSingletonList;
                        size = list.size();
                        z13 = zD;
                        jVar = null;
                        i9 = 0;
                        list2 = list;
                        while (i9 < size) {
                            jVar3 = jVar;
                            String str2 = (String) list2.get(i9);
                            if (i9 != 0) {
                                z16 = false;
                            } else {
                                z16 = z13;
                            }
                            aVar3 = new r7.a(typeK);
                            cls3 = aVar3.f12769a;
                            if (cls3 == null) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            modifiers = field2.getModifiers();
                            if (Modifier.isStatic(modifiers)) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            aVar4 = (o7.a) field2.getAnnotation(o7.a.class);
                            int i17 = i9;
                            if (aVar4 != null) {
                                lVarG = JsonAdapterAnnotationTypeAdapterFactory.a(this.f6990a, bVar, aVar3, aVar4);
                            } else {
                                lVarG = null;
                            }
                            if (lVarG != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (lVarG == null) {
                                lVarG = bVar.g(aVar3);
                            }
                            int i18 = size;
                            List list4 = list2;
                            Field field4 = field2;
                            int i19 = i12;
                            int i110 = length;
                            Type type2 = typeK;
                            Field[] fieldArr3 = declaredFields;
                            Class cls7 = cls5;
                            r7.a aVar7 = aVar5;
                            LinkedHashMap linkedHashMap4 = linkedHashMap2;
                            jVar4 = (j) linkedHashMap4.put(str2, new j(str2, field2, z16, z12, z23, method, z19, lVarG, bVar, aVar3, z17, z18));
                            if (jVar3 == null) {
                                jVar = jVar4;
                            } else {
                                jVar = jVar3;
                            }
                            i9 = i17 + 1;
                            this = this;
                            cls5 = cls7;
                            linkedHashMap2 = linkedHashMap4;
                            z13 = z16;
                            z21 = true;
                            aVar5 = aVar7;
                            declaredFields = fieldArr3;
                            size = i18;
                            list2 = list4;
                            field2 = field4;
                            i12 = i19;
                            length = i110;
                            typeK = type2;
                            bVar = bVar;
                        }
                        field = field2;
                        i10 = i12;
                        i11 = length;
                        z14 = z21;
                        fieldArr = declaredFields;
                        cls2 = cls5;
                        aVar2 = aVar5;
                        linkedHashMap = linkedHashMap2;
                        jVar2 = jVar;
                        z15 = false;
                        if (jVar2 == null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + jVar2.f7029a + "'; conflict is caused by fields " + q7.c.c(jVar2.f7030b) + " and " + q7.c.c(field));
                        }
                    } else {
                        z12 = zD2;
                    }
                    method = null;
                    if (!z23) {
                        q7.c.e(field2);
                    }
                    typeK = com.google.gson.internal.a.k(aVar5.f12770b, cls5, field2.getGenericType(), new HashMap());
                    bVar2 = (o7.b) field2.getAnnotation(o7.b.class);
                    if (bVar2 == null) {
                        listSingletonList = Collections.singletonList(this.f6991b.translateName(field2));
                    } else {
                        strValue = bVar2.value();
                        strArrAlternate = bVar2.alternate();
                        if (strArrAlternate.length == 0) {
                            listSingletonList = Collections.singletonList(strValue);
                        } else {
                            ArrayList arrayList2 = new ArrayList(strArrAlternate.length + (z21 ? 1 : 0));
                            arrayList2.add(strValue);
                            Collections.addAll(arrayList2, strArrAlternate);
                            list = arrayList2;
                        }
                        size = list.size();
                        z13 = zD;
                        jVar = null;
                        i9 = 0;
                        list2 = list;
                        while (i9 < size) {
                            jVar3 = jVar;
                            String str3 = (String) list2.get(i9);
                            if (i9 != 0) {
                                z16 = false;
                            } else {
                                z16 = z13;
                            }
                            aVar3 = new r7.a(typeK);
                            cls3 = aVar3.f12769a;
                            if (cls3 == null) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            modifiers = field2.getModifiers();
                            if (Modifier.isStatic(modifiers)) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            aVar4 = (o7.a) field2.getAnnotation(o7.a.class);
                            int i111 = i9;
                            if (aVar4 != null) {
                                lVarG = JsonAdapterAnnotationTypeAdapterFactory.a(this.f6990a, bVar, aVar3, aVar4);
                            } else {
                                lVarG = null;
                            }
                            if (lVarG != null) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (lVarG == null) {
                                lVarG = bVar.g(aVar3);
                            }
                            int i112 = size;
                            List list5 = list2;
                            Field field5 = field2;
                            int i113 = i12;
                            int i114 = length;
                            Type type3 = typeK;
                            Field[] fieldArr4 = declaredFields;
                            Class cls8 = cls5;
                            r7.a aVar8 = aVar5;
                            LinkedHashMap linkedHashMap5 = linkedHashMap2;
                            jVar4 = (j) linkedHashMap5.put(str3, new j(str3, field2, z16, z12, z23, method, z19, lVarG, bVar, aVar3, z17, z18));
                            if (jVar3 == null) {
                                jVar = jVar4;
                            } else {
                                jVar = jVar3;
                            }
                            i9 = i111 + 1;
                            this = this;
                            cls5 = cls8;
                            linkedHashMap2 = linkedHashMap5;
                            z13 = z16;
                            z21 = true;
                            aVar5 = aVar8;
                            declaredFields = fieldArr4;
                            size = i112;
                            list2 = list5;
                            field2 = field5;
                            i12 = i113;
                            length = i114;
                            typeK = type3;
                            bVar = bVar;
                        }
                        field = field2;
                        i10 = i12;
                        i11 = length;
                        z14 = z21;
                        fieldArr = declaredFields;
                        cls2 = cls5;
                        aVar2 = aVar5;
                        linkedHashMap = linkedHashMap2;
                        jVar2 = jVar;
                        z15 = false;
                        if (jVar2 == null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + jVar2.f7029a + "'; conflict is caused by fields " + q7.c.c(jVar2.f7030b) + " and " + q7.c.c(field));
                        }
                    }
                    list = listSingletonList;
                    size = list.size();
                    z13 = zD;
                    jVar = null;
                    i9 = 0;
                    list2 = list;
                    while (i9 < size) {
                        jVar3 = jVar;
                        String str4 = (String) list2.get(i9);
                        if (i9 != 0) {
                            z16 = false;
                        } else {
                            z16 = z13;
                        }
                        aVar3 = new r7.a(typeK);
                        cls3 = aVar3.f12769a;
                        if (cls3 == null) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        modifiers = field2.getModifiers();
                        if (Modifier.isStatic(modifiers)) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        aVar4 = (o7.a) field2.getAnnotation(o7.a.class);
                        int i115 = i9;
                        if (aVar4 != null) {
                            lVarG = JsonAdapterAnnotationTypeAdapterFactory.a(this.f6990a, bVar, aVar3, aVar4);
                        } else {
                            lVarG = null;
                        }
                        if (lVarG != null) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (lVarG == null) {
                            lVarG = bVar.g(aVar3);
                        }
                        int i116 = size;
                        List list6 = list2;
                        Field field6 = field2;
                        int i117 = i12;
                        int i118 = length;
                        Type type4 = typeK;
                        Field[] fieldArr5 = declaredFields;
                        Class cls9 = cls5;
                        r7.a aVar9 = aVar5;
                        LinkedHashMap linkedHashMap6 = linkedHashMap2;
                        jVar4 = (j) linkedHashMap6.put(str4, new j(str4, field2, z16, z12, z23, method, z19, lVarG, bVar, aVar3, z17, z18));
                        if (jVar3 == null) {
                            jVar = jVar4;
                        } else {
                            jVar = jVar3;
                        }
                        i9 = i115 + 1;
                        this = this;
                        cls5 = cls9;
                        linkedHashMap2 = linkedHashMap6;
                        z13 = z16;
                        z21 = true;
                        aVar5 = aVar9;
                        declaredFields = fieldArr5;
                        size = i116;
                        list2 = list6;
                        field2 = field6;
                        i12 = i117;
                        length = i118;
                        typeK = type4;
                        bVar = bVar;
                    }
                    field = field2;
                    i10 = i12;
                    i11 = length;
                    z14 = z21;
                    fieldArr = declaredFields;
                    cls2 = cls5;
                    aVar2 = aVar5;
                    linkedHashMap = linkedHashMap2;
                    jVar2 = jVar;
                    z15 = false;
                    if (jVar2 == null) {
                        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + jVar2.f7029a + "'; conflict is caused by fields " + q7.c.c(jVar2.f7030b) + " and " + q7.c.c(field));
                    }
                } else {
                    i10 = i12;
                    i11 = length;
                    z15 = z22;
                    z14 = z21 ? 1 : 0;
                    fieldArr = declaredFields;
                    cls2 = cls5;
                    aVar2 = aVar5;
                    linkedHashMap = linkedHashMap2;
                }
                i12 = i10 + 1;
                this = this;
                cls5 = cls2;
                linkedHashMap2 = linkedHashMap;
                z21 = z14;
                aVar5 = aVar2;
                declaredFields = fieldArr;
                length = i11;
                z22 = z15;
                bVar = bVar;
            }
            Class cls10 = cls5;
            aVar5 = new r7.a(com.google.gson.internal.a.k(aVar5.f12770b, cls10, cls10.getGenericSuperclass(), new HashMap()));
            cls5 = aVar5.f12769a;
            cls4 = cls;
            linkedHashMap2 = linkedHashMap2;
            z20 = z23;
        }
        return linkedHashMap2;
    }

    public final boolean d(Field field, boolean z10) {
        Class<?> type = field.getType();
        Excluder excluder = this.c;
        excluder.getClass();
        if (!Excluder.d(type)) {
            excluder.c(z10);
            if ((field.getModifiers() & 136) == 0 && !field.isSynthetic() && !Excluder.d(field.getType())) {
                List list = z10 ? excluder.f6961a : excluder.f6962b;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        throw androidx.view.e.e(it);
                    }
                }
                return true;
            }
        }
        return false;
    }
}
