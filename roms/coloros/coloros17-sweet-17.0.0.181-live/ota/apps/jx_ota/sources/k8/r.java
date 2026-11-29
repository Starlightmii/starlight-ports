package k8;

import com.oplus.anim.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.d f10738a = a8.d.v("k");

    public static ArrayList a(com.oplus.anim.parser.moshi.a aVar, com.oplus.anim.a aVar2, float f3, f0 f0Var, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (aVar.k() == JsonReader$Token.STRING) {
            aVar2.a("Effective doesn't support expressions.");
            return arrayList;
        }
        aVar.b();
        while (aVar.f()) {
            if (aVar.m(f10738a) != 0) {
                aVar.o();
            } else if (aVar.k() == JsonReader$Token.BEGIN_ARRAY) {
                aVar.a();
                if (aVar.k() == JsonReader$Token.NUMBER) {
                    arrayList.add(q.b(aVar, aVar2, f3, f0Var, false, z10));
                } else {
                    while (aVar.f()) {
                        arrayList.add(q.b(aVar, aVar2, f3, f0Var, true, z10));
                    }
                }
                aVar.c();
            } else {
                arrayList.add(q.b(aVar, aVar2, f3, f0Var, false, z10));
            }
        }
        aVar.d();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i9;
        Object obj;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            i9 = size - 1;
            if (i10 >= i9) {
                break;
            }
            m8.b bVar = (m8.b) arrayList.get(i10);
            i10++;
            m8.b bVar2 = (m8.b) arrayList.get(i10);
            bVar.f11549h = Float.valueOf(bVar2.f11548g);
            if (bVar.c == null && (obj = bVar2.f11545b) != null) {
                bVar.c = obj;
                if (bVar instanceof d8.l) {
                    ((d8.l) bVar).d();
                }
            }
        }
        m8.b bVar3 = (m8.b) arrayList.get(i9);
        if ((bVar3.f11545b == null || bVar3.c == null) && arrayList.size() > 1) {
            arrayList.remove(bVar3);
        }
    }
}
