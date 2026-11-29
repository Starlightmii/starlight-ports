package defpackage;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xf {
    public static final xf a;

    static {
        xf wfVar;
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(null);
                    Method method = cls.getMethod("allocateInstance", Class.class);
                    tf tfVar = new tf();
                    tfVar.b = method;
                    tfVar.c = obj;
                    VarHandle.storeStoreFence();
                    wfVar = tfVar;
                } catch (Exception unused) {
                    Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    vf vfVar = new vf();
                    vfVar.b = declaredMethod;
                    VarHandle.storeStoreFence();
                    wfVar = vfVar;
                }
            } catch (Exception unused2) {
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod2.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
                Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod3.setAccessible(true);
                uf ufVar = new uf();
                ufVar.b = declaredMethod3;
                ufVar.c = iIntValue;
                VarHandle.storeStoreFence();
                wfVar = ufVar;
            }
        } catch (Exception unused3) {
            wfVar = new wf();
        }
        a = wfVar;
    }

    public abstract Object a(Class cls);
}
