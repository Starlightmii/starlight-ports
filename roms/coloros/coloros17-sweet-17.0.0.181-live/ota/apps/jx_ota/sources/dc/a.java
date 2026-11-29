package dc;

import android.util.ArrayMap;
import android.util.Pair;
import com.oplus.drs.statistics.OplusTrack;
import g3.b;
import java.io.IOException;
import n8.l;
import okio.Path;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static int a(int i9, int i10, int i11) {
        return (Integer.hashCode(i9) + i10) * i11;
    }

    public static int b(int i9, int i10, String str) {
        return (str.hashCode() + i9) * i10;
    }

    public static int c(b bVar, int i9, int i10) {
        return (bVar.hashCode() + i9) * i10;
    }

    public static OplusTrack d(ArrayMap arrayMap, StringBuilder sb2, String str, String str2) {
        sb2.append(arrayMap.toString());
        l.c(str, sb2.toString());
        return OplusTrack.getInstance(str2);
    }

    public static String e(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String f(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String g(StringBuilder sb2, int i9, char c) {
        sb2.append(i9);
        sb2.append(c);
        return sb2.toString();
    }

    public static String h(StringBuilder sb2, int i9, String str) {
        sb2.append(i9);
        sb2.append(str);
        return sb2.toString();
    }

    public static String i(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    public static String j(Path path, String str) {
        return str + path;
    }

    public static StringBuilder k(String str, long j2, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j2);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder l(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static void m(int i9, String str, String str2) {
        l.c(str2, str + i9);
    }

    public static void n(IOException iOException, StringBuilder sb2, String str) {
        sb2.append(iOException.toString());
        l.c(str, sb2.toString());
    }

    public static void o(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.getMessage());
        l.d(str, sb2.toString());
    }

    public static void p(String str, String str2, String str3) {
        l.c(str3, str + str2);
    }

    public static void q(String str, String str2, boolean z10) {
        l.c(str2, str + z10);
    }

    public static void r(StringBuilder sb2, int i9, String str) {
        sb2.append(i9);
        l.c(str, sb2.toString());
    }

    public static void s(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    public static void t(JSONException jSONException, StringBuilder sb2, String str) {
        sb2.append(jSONException.getMessage());
        l.d(str, sb2.toString());
    }

    public static String u(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void v(int i9, String str, String str2) {
        l.g(str2, str + i9);
    }

    public static Pair w(String str) {
        String[] strArrSplit = str.split(":", 2);
        if (strArrSplit.length < 2) {
            return null;
        }
        return new Pair(strArrSplit[0].trim(), strArrSplit[1].trim());
    }
}
