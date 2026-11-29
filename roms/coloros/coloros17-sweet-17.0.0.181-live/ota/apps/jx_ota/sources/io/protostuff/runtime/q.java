package io.protostuff.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.constraintlayout.motion.widget.d f10167e = new androidx.constraintlayout.motion.widget.d(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f10169b;
    public final HashMap c;
    public final Object d;

    public q(ArrayList arrayList) {
        this.f10168a = 0;
        this.d = new HashMap();
        this.c = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            boolean zContainsKey = ((HashMap) this.d).containsKey(oVar.f10141b);
            String str = oVar.f10141b;
            if (zContainsKey) {
                throw new IllegalStateException(((o) ((HashMap) this.d).get(str)) + " and " + oVar + " cannot have the same name.");
            }
            HashMap map = this.c;
            int i9 = oVar.f10140a;
            if (map.containsKey(Integer.valueOf(i9))) {
                throw new IllegalStateException(((o) this.c.get(Integer.valueOf(i9))) + " and " + oVar + " cannot have the same number.");
            }
            this.c.put(Integer.valueOf(i9), oVar);
            ((HashMap) this.d).put(str, oVar);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, f10167e);
        this.f10169b = Collections.unmodifiableList(arrayList2);
    }

    @Override // io.protostuff.runtime.p
    public final List c() {
        switch (this.f10168a) {
            case 0:
                break;
        }
        return this.f10169b;
    }

    @Override // io.protostuff.runtime.p
    public final o e(int i9) {
        switch (this.f10168a) {
            case 0:
                return (o) this.c.get(Integer.valueOf(i9));
            default:
                o[] oVarArr = (o[]) this.d;
                if (i9 < oVarArr.length) {
                    return oVarArr[i9];
                }
                return null;
        }
    }

    @Override // io.protostuff.runtime.p
    public final int g() {
        switch (this.f10168a) {
            case 0:
                break;
        }
        return this.f10169b.size();
    }

    public q(ArrayList arrayList, int i9) {
        this.f10168a = 1;
        this.c = new HashMap();
        this.d = new o[i9 + 1];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            o oVar2 = (o) this.c.put(oVar.f10141b, oVar);
            if (oVar2 == null) {
                o[] oVarArr = (o[]) this.d;
                int i10 = oVar.f10140a;
                if (oVarArr[i10] == null) {
                    oVarArr[i10] = oVar;
                } else {
                    throw new IllegalStateException("Fields '" + ((o[]) this.d)[i10].f10141b + "' " + ((o[]) this.d)[i10] + " and '" + oVar.f10141b + "' " + oVar + " cannot have the same number: " + i10);
                }
            } else {
                throw new IllegalStateException(oVar2 + " and " + oVar + " cannot have the same name.");
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (o oVar3 : (o[]) this.d) {
            if (oVar3 != null) {
                arrayList2.add(oVar3);
            }
        }
        this.f10169b = Collections.unmodifiableList(arrayList2);
    }
}
