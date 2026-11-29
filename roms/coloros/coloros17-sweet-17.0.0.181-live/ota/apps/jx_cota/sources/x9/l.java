package x9;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends r {
    public static final void B(Collection collection, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, ja.l lVar) {
        sb.append(charSequence2);
        int i7 = 0;
        for (Object obj : collection) {
            i7++;
            if (i7 > 1) {
                sb.append(charSequence);
            }
            com.bumptech.glide.d.c(sb, obj, lVar);
        }
        sb.append(charSequence3);
    }

    public static String D(Collection collection, String str, String str2, kotlinx.coroutines.sync.h hVar, int i7) {
        if ((i7 & 32) != 0) {
            hVar = null;
        }
        StringBuilder sb = new StringBuilder();
        B(collection, sb, ", ", str, str2, "...", hVar);
        String string = sb.toString();
        ka.i.d(string, "toString(...)");
        return string;
    }

    public static ArrayList E(Collection collection, Iterable iterable) {
        ka.i.e(collection, "<this>");
        ka.i.e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            r.A(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static final void F(Iterable iterable, AbstractCollection abstractCollection) {
        ka.i.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List G(Iterable iterable) {
        ArrayList arrayList;
        ka.i.e(iterable, "<this>");
        boolean z10 = iterable instanceof Collection;
        t tVar = t.f10713a;
        if (z10) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return tVar;
            }
            if (size != 1) {
                return new ArrayList(collection);
            }
            return t2.d.n(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z10) {
            arrayList = new ArrayList((Collection) iterable);
        } else {
            arrayList = new ArrayList();
            F(iterable, arrayList);
        }
        int size2 = arrayList.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayList : t2.d.n(arrayList.get(0));
        }
        return tVar;
    }
}
