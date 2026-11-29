package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends t {
    public static Object A0(List list) {
        kotlin.jvm.internal.j.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static final void B0(Iterable iterable, StringBuilder sb2, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, sf.b bVar) {
        kotlin.jvm.internal.j.g(iterable, "<this>");
        kotlin.jvm.internal.j.g(separator, "separator");
        kotlin.jvm.internal.j.g(prefix, "prefix");
        kotlin.jvm.internal.j.g(postfix, "postfix");
        kotlin.jvm.internal.j.g(truncated, "truncated");
        sb2.append(prefix);
        int i10 = 0;
        for (Object obj : iterable) {
            i10++;
            if (i10 > 1) {
                sb2.append(separator);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            } else {
                kotlin.reflect.w.b(sb2, obj, bVar);
            }
        }
        if (i9 >= 0 && i10 > i9) {
            sb2.append(truncated);
        }
        sb2.append(postfix);
    }

    public static String D0(Iterable iterable, String str, String str2, String str3, sf.b bVar, int i9) {
        if ((i9 & 1) != 0) {
            str = ", ";
        }
        String separator = str;
        String prefix = (i9 & 2) != 0 ? "" : str2;
        String postfix = (i9 & 4) != 0 ? "" : str3;
        if ((i9 & 32) != 0) {
            bVar = null;
        }
        kotlin.jvm.internal.j.g(iterable, "<this>");
        kotlin.jvm.internal.j.g(separator, "separator");
        kotlin.jvm.internal.j.g(prefix, "prefix");
        kotlin.jvm.internal.j.g(postfix, "postfix");
        StringBuilder sb2 = new StringBuilder();
        B0(iterable, sb2, separator, prefix, postfix, -1, "...", bVar);
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "toString(...)");
        return string;
    }

    public static Object E0(List list) {
        kotlin.jvm.internal.j.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(o.r0(list));
    }

    public static ArrayList F0(Collection collection, Iterable elements) {
        kotlin.jvm.internal.j.g(collection, "<this>");
        kotlin.jvm.internal.j.g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            t.w0(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList G0(Collection collection, Object obj) {
        kotlin.jvm.internal.j.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object H0(List list) {
        kotlin.jvm.internal.j.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static List I0(Iterable iterable, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException(androidx.view.e.h(i9, "Requested element count ", " is less than zero.").toString());
        }
        if (i9 == 0) {
            return EmptyList.INSTANCE;
        }
        if (iterable instanceof Collection) {
            if (i9 >= ((Collection) iterable).size()) {
                return K0(iterable);
            }
            if (i9 == 1) {
                return o9.e.E(z0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i9);
        Iterator it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i10++;
            if (i10 == i9) {
                break;
            }
        }
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? arrayList : o9.e.E(arrayList.get(0));
        }
        return EmptyList.INSTANCE;
    }

    public static final void J0(Iterable iterable, java.util.AbstractCollection abstractCollection) {
        kotlin.jvm.internal.j.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List K0(Iterable iterable) {
        ArrayList arrayListL0;
        kotlin.jvm.internal.j.g(iterable, "<this>");
        boolean z10 = iterable instanceof Collection;
        if (z10) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return EmptyList.INSTANCE;
            }
            if (size != 1) {
                return L0(collection);
            }
            return o9.e.E(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z10) {
            arrayListL0 = L0((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            J0(iterable, arrayList);
            arrayListL0 = arrayList;
        }
        int size2 = arrayListL0.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayListL0 : o9.e.E(arrayListL0.get(0));
        }
        return EmptyList.INSTANCE;
    }

    public static ArrayList L0(Collection collection) {
        kotlin.jvm.internal.j.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final Set M0(Iterable iterable) {
        kotlin.jvm.internal.j.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        J0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set N0(Iterable iterable) {
        kotlin.jvm.internal.j.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            J0(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size != 0) {
                return size != 1 ? linkedHashSet : s4.a.R(linkedHashSet.iterator().next());
            }
            return EmptySet.INSTANCE;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return EmptySet.INSTANCE;
        }
        if (size2 == 1) {
            return s4.a.R(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(x.o0(collection.size()));
        J0(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    public static boolean x0(String str, Collection collection) {
        int iIndexOf;
        kotlin.jvm.internal.j.g(collection, "<this>");
        if (collection instanceof Collection) {
            return collection.contains(str);
        }
        if (collection instanceof List) {
            iIndexOf = ((List) collection).indexOf(str);
        } else {
            int i9 = 0;
            for (Object obj : collection) {
                if (i9 < 0) {
                    o.t0();
                    throw null;
                }
                if (kotlin.jvm.internal.j.b(str, obj)) {
                    iIndexOf = i9;
                } else {
                    i9++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static List y0(Iterable iterable) {
        kotlin.jvm.internal.j.g(iterable, "<this>");
        return K0(M0(iterable));
    }

    public static Object z0(Iterable iterable) {
        kotlin.jvm.internal.j.g(iterable, "<this>");
        if (iterable instanceof List) {
            return A0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }
}
