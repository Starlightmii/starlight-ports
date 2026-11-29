package defpackage;

import java.io.OutputStream;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.PackingUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a9 {
    public static String a(int i, String str) {
        return str + i;
    }

    public static String b(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String c(String str, long j) {
        return str + j;
    }

    public static String d(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String e(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String f(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder g(OutputStream outputStream, byte[] bArr, String str) {
        outputStream.write(bArr);
        return new StringBuilder(str);
    }

    public static StringBuilder h(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static void i(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        PackingUtils.log(sb.toString());
    }

    public static void j(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
        PackingUtils.log(sb.toString());
    }

    public static void k(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void l(List list, StringBuilder sb, String str) {
        sb.append(list.size());
        sb.append(str);
        PackingUtils.log(sb.toString());
    }

    public static /* synthetic */ int m(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
