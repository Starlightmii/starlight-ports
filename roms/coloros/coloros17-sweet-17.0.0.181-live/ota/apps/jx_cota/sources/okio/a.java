package okio;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.PackingUtils;
import pa.d;
import v1.g;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ int a(int i7) {
        switch (i7) {
            case 1:
                return 10000;
            case 2:
                return 10001;
            case 3:
                return 10002;
            case 4:
                return 10003;
            case 5:
                return 10004;
            case 6:
                return 10005;
            case 7:
                return 10006;
            case 8:
                return 10007;
            case 9:
                return 10008;
            case 10:
                return 10009;
            case 11:
                return 10010;
            case 12:
                return 10020;
            case 13:
                return 10021;
            default:
                throw null;
        }
    }

    public static char b(int i7, int i10, int i11, g gVar) {
        return gVar.j(i7 + i10 + i11);
    }

    public static float c(float f2, float f10, float f11, float f12) {
        return ((f2 - f10) * f11) + f12;
    }

    public static int d(int i7, int i10, float f2) {
        return (Float.hashCode(f2) + i7) * i10;
    }

    public static ClassCastException e(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String f(int i7, String str) {
        return str + i7;
    }

    public static String g(Object obj, String str) {
        return str + obj;
    }

    public static String h(String str, int i7, int i10) {
        return str.substring(i10, str.length() - i7);
    }

    public static String i(String str, int i7, int i10, String str2) {
        return str + i7 + str2 + i10;
    }

    public static String j(String str, long j) {
        return str + j;
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(StringBuilder sb, int i7, String str) {
        sb.append(i7);
        sb.append(str);
        return sb.toString();
    }

    public static String m(Path path, String str) {
        return str + path;
    }

    public static StringBuilder n(OutputStream outputStream, byte[] bArr, String str) {
        outputStream.write(bArr);
        return new StringBuilder(str);
    }

    public static StringBuilder o(StringBuilder sb, String str, String str2, StringBuilder sb2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb2.append(sb.toString());
        return new StringBuilder(str3);
    }

    public static void p(String str, String str2, String str3) {
        d.d(str3, str + str2);
    }

    public static void q(StringBuilder sb, int i7, String str) {
        sb.append(i7);
        sb.append(str);
        PackingUtils.log(sb.toString());
    }

    public static void r(StringBuilder sb, int i7, String str, int i10, String str2) {
        sb.append(i7);
        sb.append(str);
        sb.append(i10);
        sb.append(str2);
        PackingUtils.log(sb.toString());
    }

    public static void s(List list, StringBuilder sb, String str) {
        sb.append(list.size());
        sb.append(str);
        PackingUtils.log(sb.toString());
    }

    public static void t(StringBuilder sb, int i7, String str, int i10, String str2) {
        sb.append(i7);
        sb.append(str);
        sb.append(i10);
        sb.append(str2);
    }

    public static /* synthetic */ String u(int i7) {
        switch (i7) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String v(int i7) {
        switch (i7) {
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

    public static /* synthetic */ String w(int i7) {
        switch (i7) {
            case 1:
                return "CE_CMD_RUN_PKI_FIRST_CMD";
            case 2:
                return "CE_CMD_RUN_PKI_HASH";
            case 3:
                return "CE_CMD_RUN_PKI_HMAC";
            case 4:
                return "CE_CMD_RUN_PKI_HKDF";
            case 5:
                return "CE_CMD_RUN_PKI_AES";
            case 6:
                return "CE_CMD_RUN_PKI_RSA";
            case 7:
                return "CE_CMD_RUN_PKI_ECDH";
            case 8:
                return "CE_CMD_RUN_PKI_ECIES";
            case 9:
                return "CE_CMD_RUN_PKI_ECDSA";
            case 10:
                return "CE_CMD_RUN_PKI_CERT_VERIFY";
            case 11:
                return "CE_CMD_RUN_PKI_SIGN";
            case 12:
                return "CE_CMD_RUN_PKI_EXPORT_CERT";
            case 13:
                return "CE_CMD_RUN_PKI_MAX";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String x(int i7) {
        switch (i7) {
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

    public static /* synthetic */ String y(int i7) {
        if (i7 == 1) {
            return "LOCAL";
        }
        if (i7 == 2) {
            return "REMOTE";
        }
        if (i7 == 3) {
            return "DATA_DISK_CACHE";
        }
        if (i7 != 4) {
            return i7 != 5 ? "null" : "MEMORY_CACHE";
        }
        return "RESOURCE_DISK_CACHE";
    }
}
