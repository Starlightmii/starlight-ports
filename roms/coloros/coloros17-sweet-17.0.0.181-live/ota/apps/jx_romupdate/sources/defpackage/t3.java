package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class t3 extends jf {
    public static final s3 d = new s3(0);
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ t3(int i) {
        this.a = i;
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) {
        Collection collection = null;
        switch (this.a) {
            case 0:
                Class cls = (Class) this.c;
                if (v8Var.S() == 9) {
                    v8Var.O();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                v8Var.x();
                while (v8Var.F()) {
                    arrayList.add(((jf) ((x9) this.b).c).b(v8Var));
                }
                v8Var.B();
                int size = arrayList.size();
                if (!cls.isPrimitive()) {
                    return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
                }
                Object objNewInstance = Array.newInstance((Class<?>) cls, size);
                for (int i = 0; i < size; i++) {
                    Array.set(objNewInstance, i, arrayList.get(i));
                }
                return objNewInstance;
            case 1:
                if (v8Var.S() == 9) {
                    v8Var.O();
                } else {
                    collection = (Collection) ((jb) this.c).d();
                    v8Var.x();
                    while (v8Var.F()) {
                        collection.add(((jf) ((x9) this.b).c).b(v8Var));
                    }
                    v8Var.B();
                }
                return collection;
            default:
                Class cls2 = (Class) this.c;
                Object objB = ((jf) ((lf) this.b).c).b(v8Var);
                if (objB == null || cls2.isInstance(objB)) {
                    return objB;
                }
                throw new q8("Expected a " + cls2.getName() + " but was " + objB.getClass().getName() + "; at path " + v8Var.E(true));
        }
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        switch (this.a) {
            case 0:
                if (obj == null) {
                    w8Var.F();
                } else {
                    w8Var.y();
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        ((x9) this.b).c(w8Var, Array.get(obj, i));
                    }
                    w8Var.B();
                }
                break;
            case 1:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    w8Var.F();
                } else {
                    w8Var.y();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ((x9) this.b).c(w8Var, it.next());
                    }
                    w8Var.B();
                }
                break;
            default:
                ((jf) ((lf) this.b).c).c(w8Var, obj);
                break;
        }
    }
}
