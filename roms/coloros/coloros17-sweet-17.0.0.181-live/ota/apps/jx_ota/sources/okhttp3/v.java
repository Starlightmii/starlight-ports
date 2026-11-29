package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f12244a;

    public v(String[] strArr) {
        this.f12244a = strArr;
    }

    public final String a(String name) {
        kotlin.jvm.internal.j.g(name, "name");
        String[] strArr = this.f12244a;
        int length = strArr.length - 2;
        int iG = u4.d.G(length, 0, -2);
        if (iG <= length) {
            while (!name.equalsIgnoreCase(strArr[length])) {
                if (length != iG) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final String b(int i9) {
        return this.f12244a[i9 * 2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            if (Arrays.equals(this.f12244a, ((v) obj).f12244a)) {
                return true;
            }
        }
        return false;
    }

    public final Set h() {
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.j.f(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeSet treeSet = new TreeSet(CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            treeSet.add(b(i9));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        kotlin.jvm.internal.j.f(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f12244a);
    }

    public final sc.c i() {
        sc.c cVar = new sc.c();
        ArrayList arrayList = (ArrayList) cVar.f13066a;
        kotlin.jvm.internal.j.g(arrayList, "<this>");
        String[] elements = this.f12244a;
        kotlin.jvm.internal.j.g(elements, "elements");
        arrayList.addAll(kotlin.collections.k.I(elements));
        return cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i9 = 0; i9 < size; i9++) {
            pairArr[i9] = new Pair(b(i9), j(i9));
        }
        return kotlin.jvm.internal.j.k(pairArr);
    }

    public final String j(int i9) {
        return this.f12244a[(i9 * 2) + 1];
    }

    public final int size() {
        return this.f12244a.length / 2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            String strB = b(i9);
            String strJ = j(i9);
            sb2.append(strB);
            sb2.append(": ");
            if (cg.b.r(strB)) {
                strJ = "██";
            }
            sb2.append(strJ);
            sb2.append("\n");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
