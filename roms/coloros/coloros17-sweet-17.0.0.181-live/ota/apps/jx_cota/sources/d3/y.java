package d3;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0 f5411e = new b0(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0 f5412f = new c0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f5414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f5415c;
    public final t8.a d;

    public y(t8.a aVar) {
        b0 b0Var = f5411e;
        this.f5413a = new ArrayList();
        this.f5415c = new HashSet();
        this.d = aVar;
        this.f5414b = b0Var;
    }

    public final synchronized s a(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.f5413a;
            int size = arrayList2.size();
            boolean z10 = false;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                x xVar = (x) obj;
                if (this.f5415c.contains(xVar)) {
                    z10 = true;
                } else if (xVar.f5408a.isAssignableFrom(cls) && xVar.f5409b.isAssignableFrom(cls2)) {
                    this.f5415c.add(xVar);
                    arrayList.add(xVar.f5410c.n(this));
                    this.f5415c.remove(xVar);
                }
            }
            if (arrayList.size() > 1) {
                b0 b0Var = this.f5414b;
                t8.a aVar = this.d;
                b0Var.getClass();
                return new b(2, arrayList, aVar);
            }
            if (arrayList.size() == 1) {
                return (s) arrayList.get(0);
            }
            if (z10) {
                return f5412f;
            }
            throw new com.bumptech.glide.g("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            this.f5415c.clear();
            throw th;
        }
    }

    public final synchronized ArrayList b(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = this.f5413a;
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                x xVar = (x) obj;
                if (!this.f5415c.contains(xVar) && xVar.f5408a.isAssignableFrom(cls)) {
                    this.f5415c.add(xVar);
                    arrayList.add(xVar.f5410c.n(this));
                    this.f5415c.remove(xVar);
                }
            }
        } catch (Throwable th) {
            this.f5415c.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList c(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.f5413a;
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            x xVar = (x) obj;
            if (!arrayList.contains(xVar.f5409b) && xVar.f5408a.isAssignableFrom(cls)) {
                arrayList.add(xVar.f5409b);
            }
        }
        return arrayList;
    }
}
