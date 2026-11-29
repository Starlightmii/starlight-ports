package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l.l f1538b = new l.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f1539a;

    public j0(p0 p0Var) {
        this.f1539a = p0Var;
    }

    public static Class a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        l.l lVar = f1538b;
        l.l lVar2 = (l.l) lVar.getOrDefault(classLoader, null);
        if (lVar2 == null) {
            lVar2 = new l.l();
            lVar.put(classLoader, lVar2);
        }
        Class cls = (Class) lVar2.getOrDefault(str, null);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        lVar2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e10) {
            throw new a1.c(a0.c.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new a1.c(a0.c.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }
}
