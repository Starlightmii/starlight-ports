package defpackage;

import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class s3 implements kf {
    public final /* synthetic */ int a;

    public /* synthetic */ s3(int i) {
        this.a = i;
    }

    @Override // defpackage.kf
    public final jf a(bc bcVar, pf pfVar) {
        int i = 2;
        int i2 = 0;
        ae aeVar = null;
        switch (this.a) {
            case 0:
                Type type = pfVar.b;
                boolean z = type instanceof GenericArrayType;
                if (!z && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                Type genericComponentType = z ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
                jf jfVarE = bcVar.e(new pf(genericComponentType));
                Class clsY = g8.y(genericComponentType);
                t3 t3Var = new t3(i2);
                t3Var.b = new x9(bcVar, jfVarE, clsY);
                t3Var.c = clsY;
                VarHandle.storeStoreFence();
                return t3Var;
            case 1:
                if (pfVar.a == Date.class) {
                    aeVar = new ae(i);
                    ArrayList arrayList = new ArrayList();
                    aeVar.b = arrayList;
                    Locale locale = Locale.US;
                    arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
                    if (!Locale.getDefault().equals(locale)) {
                        arrayList.add(DateFormat.getDateTimeInstance(2, 2));
                    }
                    if (l8.a >= 9) {
                        arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
                    }
                    VarHandle.storeStoreFence();
                }
                return aeVar;
            case 2:
                if (pfVar.a != Object.class) {
                    return null;
                }
                kb kbVar = new kb();
                kbVar.a = bcVar;
                VarHandle.storeStoreFence();
                return kbVar;
            case 3:
                if (pfVar.a != java.sql.Date.class) {
                    return null;
                }
                ae aeVar2 = new ae(i2);
                aeVar2.b = new SimpleDateFormat("MMM d, yyyy");
                VarHandle.storeStoreFence();
                return aeVar2;
            case 4:
                if (pfVar.a != Time.class) {
                    return null;
                }
                ae aeVar3 = new ae(1);
                aeVar3.b = new SimpleDateFormat("hh:mm:ss a");
                VarHandle.storeStoreFence();
                return aeVar3;
            case 5:
                if (pfVar.a != Timestamp.class) {
                    return null;
                }
                jf jfVarE2 = bcVar.e(new pf(Date.class));
                be beVar = new be(i2);
                beVar.b = jfVarE2;
                VarHandle.storeStoreFence();
                return beVar;
            default:
                Class superclass = pfVar.a;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                x9 x9Var = new x9(i);
                HashMap map = new HashMap();
                x9Var.b = map;
                x9Var.c = new HashMap();
                x9Var.d = new HashMap();
                try {
                    nf nfVar = new nf();
                    nfVar.a = superclass;
                    VarHandle.storeStoreFence();
                    for (Field field : (Field[]) AccessController.doPrivileged(nfVar)) {
                        Enum r5 = (Enum) field.get(null);
                        String strName = r5.name();
                        String string = r5.toString();
                        rd rdVar = (rd) field.getAnnotation(rd.class);
                        if (rdVar != null) {
                            strName = rdVar.value();
                            for (String str : rdVar.alternate()) {
                                map.put(str, r5);
                            }
                        }
                        map.put(strName, r5);
                        ((HashMap) x9Var.c).put(string, r5);
                        ((HashMap) x9Var.d).put(r5, strName);
                    }
                    VarHandle.storeStoreFence();
                    return x9Var;
                } catch (IllegalAccessException e) {
                    throw new AssertionError(e);
                }
        }
    }
}
