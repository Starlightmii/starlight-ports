package z2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import r8.m0;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t8.a f11035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f11036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11037c;

    public x(Class cls, Class cls2, Class cls3, List list, t8.a aVar) {
        this.f11035a = aVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f11036b = list;
        this.f11037c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final z a(int i7, int i10, com.bumptech.glide.load.data.g gVar, m0 m0Var, x2.i iVar) {
        t8.a aVar = this.f11035a;
        List list = (List) aVar.c();
        try {
            List list2 = this.f11036b;
            int size = list2.size();
            z zVarA = null;
            for (int i11 = 0; i11 < size; i11++) {
                try {
                    zVarA = ((k) list2.get(i11)).a(i7, i10, gVar, m0Var, iVar);
                } catch (v e10) {
                    list.add(e10);
                }
                if (zVarA != null) {
                    break;
                }
            }
            if (zVarA != null) {
                aVar.E(list);
                return zVarA;
            }
            throw new v(this.f11037c, new ArrayList(list));
        } catch (Throwable th) {
            aVar.E(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f11036b.toArray()) + '}';
    }
}
