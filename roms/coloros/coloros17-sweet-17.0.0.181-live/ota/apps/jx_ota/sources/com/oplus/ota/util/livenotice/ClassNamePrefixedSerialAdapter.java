package com.oplus.ota.util.livenotice;

import android.util.Log;
import com.google.gson.JsonParseException;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.j;
import com.heytap.mcssdk.mode.Message;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class ClassNamePrefixedSerialAdapter implements j, com.google.gson.e {
    public static String c(Field field) {
        o7.b bVar = (o7.b) field.getAnnotation(o7.b.class);
        if (bVar != null) {
            return bVar.value();
        }
        String name = field.getName();
        if (name.length() <= 1 || !name.startsWith("m") || !Character.isUpperCase(name.charAt(1))) {
            return name;
        }
        return Character.toLowerCase(name.charAt(1)) + name.substring(2);
    }

    @Override // com.google.gson.e
    public final Object a(com.google.gson.f fVar, Type type, a0.d dVar) {
        com.google.gson.f fVar2;
        Log.d("AAA-ComponentSerialAdapter", "deserialize: " + fVar + ", type: " + type);
        try {
            Class<?> cls = Class.forName(type.getTypeName());
            if (!cls.isInterface() && AreaLayout.class.isAssignableFrom(cls)) {
                try {
                    Class<?> cls2 = Class.forName(type.getTypeName());
                    return com.google.gson.internal.a.m(cls2).cast(new com.google.gson.b().b(fVar, new r7.a(cls2)));
                } catch (ClassNotFoundException e3) {
                    throw new JsonParseException("Failed to deserialize AreaLayout subclass: " + type.getTypeName(), e3);
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        String typeName = type.getTypeName();
        if (typeName.equals(CapsuleLayout.class.getName()) || typeName.equals(CardHeaderLayout.class.getName()) || typeName.equals(CardSubDataLayout.class.getName()) || typeName.equals(CardExtensionDataLayout.class.getName()) || typeName.equals(CardPrimaryDataLayout.class.getName())) {
            fVar.getClass();
            Object objL = null;
            if ((fVar instanceof h) && (fVar2 = (com.google.gson.f) fVar.a().f6959a.get(Message.TYPE)) != null && (fVar2 instanceof i)) {
                String strB = fVar2.b();
                if (dVar != null) {
                    strB.getClass();
                    switch (strB) {
                        case "t_component":
                            objL = dVar.l(fVar, ComponentLayout.class);
                            break;
                        case "t_standard":
                            objL = dVar.l(fVar, StandardLayout.class);
                            break;
                        case "t_sym":
                            objL = dVar.l(fVar, SymLayout.class);
                            break;
                        case "t_sym_action":
                            objL = dVar.l(fVar, SymActionLayout.class);
                            break;
                        case "t_custom":
                            objL = dVar.l(fVar, CustomLayout.class);
                            break;
                        case "t_actions":
                            objL = dVar.l(fVar, ActionsLayout.class);
                            break;
                        case "t_progress":
                            objL = dVar.l(fVar, ProgressLayout.class);
                            break;
                    }
                }
            }
            if (objL != null) {
                return objL;
            }
        }
        if (dVar != null) {
            return dVar.l(fVar, type);
        }
        throw new JsonParseException("context is null");
    }

    @Override // com.google.gson.j
    public final com.google.gson.f b(a0.d dVar, Object obj) {
        boolean z10;
        com.google.gson.f fVarP;
        Log.d("AAA-ComponentSerialAdapter", "serialize: " + obj.getClass() + " [" + obj + "]");
        h hVar = new h();
        Class<?> superclass = obj.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        while (true) {
            if (superclass == null || superclass == Object.class) {
                break;
            }
            for (Field field : superclass.getDeclaredFields()) {
                arrayList.add(field);
            }
            superclass = superclass.getSuperclass();
        }
        for (Field field2 : arrayList) {
            field2.setAccessible(true);
            Annotation[] annotations = field2.getAnnotations();
            int length = annotations.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    z10 = false;
                    break;
                }
                if (annotations[i9].annotationType().getName().equals("com.google.gson.annotations.Transient")) {
                    z10 = true;
                    break;
                }
                i9++;
            }
            if (!field2.getName().startsWith("$") && !field2.getType().isSynthetic() && !z10) {
                try {
                    Object obj2 = field2.get(obj);
                    if (obj2 != null) {
                        String strC = c(field2);
                        Class<?> type = field2.getType();
                        if (!(obj2 instanceof Res) && type.isInterface() && SerialWithType.class.isAssignableFrom(type)) {
                            h hVar2 = new h();
                            hVar2.h(obj2.getClass().getSimpleName(), dVar.p(obj2));
                            fVarP = hVar2;
                        } else {
                            fVarP = dVar.p(obj2);
                        }
                        hVar.h(strC, fVarP);
                    }
                } catch (IllegalAccessException unused) {
                }
            }
        }
        return hVar.f6959a.size() == 0 ? com.google.gson.g.f6958a : hVar;
    }
}
