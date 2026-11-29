package androidx.view;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.amapi.zzaqt;
import com.google.crypto.tink.shaded.protobuf.g1;
import com.google.crypto.tink.shaded.protobuf.t;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static void A(StringBuilder sb2, int i9, String str, int i10, String str2) {
        sb2.append(i9);
        sb2.append(str);
        sb2.append(i10);
        sb2.append(str2);
    }

    public static void B(StringBuilder sb2, String str, ArrayList arrayList) {
        sb2.append(str);
        arrayList.add(sb2.toString());
    }

    public static int C(int i9, int i10, int i11, int i12) {
        return t.u(i9) + i10 + i11 + i12;
    }

    public static String D(String str, String str2) {
        return str + str2;
    }

    public static float a(float f3, float f10, float f11, float f12) {
        return ((f3 - f10) * f11) + f12;
    }

    public static int b(int i9, int i10, float f3) {
        return (Float.hashCode(f3) + i9) * i10;
    }

    public static int c(int i9, int i10, int i11) {
        return zzaqt.zzy(i9) + i10 + i11;
    }

    public static int d(int i9, int i10, int i11, int i12) {
        return zzaqt.zzy(i9) + i10 + i11 + i12;
    }

    public static ClassCastException e(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String f(int i9, String str) {
        return str + i9;
    }

    public static String g(int i9, String str, int i10, String str2) {
        return str + i9 + str2 + i10;
    }

    public static String h(int i9, String str, String str2) {
        return str + i9 + str2;
    }

    public static String i(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.exceptionLabel());
        return sb2.toString();
    }

    public static String j(Class cls, StringBuilder sb2) {
        sb2.append(cls.getCanonicalName());
        return sb2.toString();
    }

    public static String k(String str, long j2) {
        return str + j2;
    }

    public static String l(String str, String str2) {
        return str + str2;
    }

    public static String m(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String n(StringBuilder sb2, long j2, String str) {
        sb2.append(j2);
        sb2.append(str);
        return sb2.toString();
    }

    public static String o(StringBuilder sb2, String str, char c) {
        sb2.append(str);
        sb2.append(c);
        return sb2.toString();
    }

    public static String p(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String q(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static StringBuilder r(int i9, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i9);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder s(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    public static StringBuilder t(String str, int i9, String str2, int i10, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i9);
        sb2.append(str2);
        sb2.append(i10);
        sb2.append(str3);
        return sb2;
    }

    public static StringBuilder u(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder v(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static URI w(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return URI.create(sb2.toString());
    }

    public static /* synthetic */ void x(g1 g1Var) {
        if (g1Var != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void y(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void z(StringBuilder sb2, float f3, String str, float f10, String str2) {
        sb2.append(f3);
        sb2.append(str);
        sb2.append(f10);
        sb2.append(str2);
    }
}
