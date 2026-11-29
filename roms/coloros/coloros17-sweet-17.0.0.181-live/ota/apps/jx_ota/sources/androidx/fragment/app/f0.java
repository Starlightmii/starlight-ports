package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k.j f1668b = new k.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f1669a;

    public f0(k0 k0Var) {
        this.f1669a = k0Var;
    }

    public static Class b(String str, ClassLoader classLoader) throws ClassNotFoundException {
        k.j jVar = f1668b;
        k.j jVar2 = (k.j) jVar.getOrDefault(classLoader, null);
        if (jVar2 == null) {
            jVar2 = new k.j();
            jVar.put(classLoader, jVar2);
        }
        Class cls = (Class) jVar2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        jVar2.put(str, cls2);
        return cls2;
    }

    public static Class c(String str, ClassLoader classLoader) {
        try {
            return b(str, classLoader);
        } catch (ClassCastException e3) {
            throw new Fragment$InstantiationException(dc.a.u("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e3);
        } catch (ClassNotFoundException e10) {
            throw new Fragment$InstantiationException(dc.a.u("Unable to instantiate fragment ", str, ": make sure class name exists"), e10);
        }
    }

    public final u a(String str) {
        return u.r(this.f1669a.f1694n.f1785j, str, null);
    }
}
