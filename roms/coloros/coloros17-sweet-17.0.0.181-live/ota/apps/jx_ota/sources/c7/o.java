package c7;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.w0;
import com.oplus.ota.shelf.s;
import j7.t1;
import j7.w1;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f2757a = Logger.getLogger(o.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f2758b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f2759e;

    static {
        new ConcurrentHashMap();
        f2759e = new ConcurrentHashMap();
    }

    public static synchronized void a(String str, Class cls, boolean z10) {
        ConcurrentHashMap concurrentHashMap = f2758b;
        if (concurrentHashMap.containsKey(str)) {
            n nVar = (n) concurrentHashMap.get(str);
            if (nVar.f2756a.getClass().equals(cls)) {
                if (z10 && !((Boolean) d.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
                return;
            }
            f2757a.warning("Attempted overwrite of a registered key manager for key type " + str);
            throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + nVar.f2756a.getClass().getName() + ", cannot be re-registered with " + cls.getName());
        }
    }

    public static synchronized n b(String str) {
        ConcurrentHashMap concurrentHashMap;
        concurrentHashMap = f2758b;
        if (!concurrentHashMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (n) concurrentHashMap.get(str);
    }

    public static Object c(String str, byte[] bArr) {
        return d(str, ByteString.copyFrom(bArr), a.class);
    }

    public static Object d(String str, ByteString byteString, Class cls) {
        n nVarB = b(str);
        boolean zContains = ((Map) nVarB.f2756a.c).keySet().contains(cls);
        h hVar = nVarB.f2756a;
        if (!zContains) {
            StringBuilder sb2 = new StringBuilder("Primitive type ");
            sb2.append(cls.getName());
            sb2.append(" not supported by key manager of type ");
            sb2.append(hVar.getClass());
            sb2.append(", supported primitives: ");
            Set<Class> setKeySet = ((Map) hVar.c).keySet();
            StringBuilder sb3 = new StringBuilder();
            boolean z10 = true;
            for (Class cls2 : setKeySet) {
                if (!z10) {
                    sb3.append(", ");
                }
                sb3.append(cls2.getCanonicalName());
                z10 = false;
            }
            sb2.append(sb3.toString());
            throw new GeneralSecurityException(sb2.toString());
        }
        try {
            if (!((Map) hVar.c).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + hVar.toString() + " does not support primitive class " + cls.getName());
            }
            try {
                w0 w0VarQ = hVar.q(byteString);
                if (Void.class.equals(cls)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                hVar.w(w0VarQ);
                return hVar.m(w0VarQ, cls);
            } catch (InvalidProtocolBufferException e3) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(((Class) hVar.f2750a).getName()), e3);
            }
        } catch (IllegalArgumentException e10) {
            throw new GeneralSecurityException("Primitive type not supported", e10);
        }
    }

    public static synchronized t1 e(w1 w1Var) {
        s sVar;
        h hVar = b(w1Var.r()).f2756a;
        sVar = new s(hVar, (Class) hVar.f2751b);
        if (!((Boolean) d.get(w1Var.r())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + w1Var.r());
        }
        return sVar.t(w1Var.s());
    }

    public static synchronized void f(h hVar, boolean z10) {
        try {
            String strL = hVar.l();
            a(strL, hVar.getClass(), z10);
            ConcurrentHashMap concurrentHashMap = f2758b;
            if (!concurrentHashMap.containsKey(strL)) {
                concurrentHashMap.put(strL, new n(hVar));
                c.put(strL, new te.a(3));
            }
            d.put(strL, Boolean.valueOf(z10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void g(m mVar) {
        try {
            Class clsC = mVar.c();
            ConcurrentHashMap concurrentHashMap = f2759e;
            if (concurrentHashMap.containsKey(clsC)) {
                m mVar2 = (m) concurrentHashMap.get(clsC);
                if (!mVar.getClass().equals(mVar2.getClass())) {
                    f2757a.warning("Attempted overwrite of a registered SetWrapper for type " + clsC);
                    throw new GeneralSecurityException("SetWrapper for primitive (" + clsC.getName() + ") is already registered to be " + mVar2.getClass().getName() + ", cannot be re-registered with " + mVar.getClass().getName());
                }
            }
            concurrentHashMap.put(clsC, mVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
