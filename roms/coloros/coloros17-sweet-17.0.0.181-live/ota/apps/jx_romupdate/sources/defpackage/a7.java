package defpackage;

import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class a7 {
    public static final char a;
    public static final char b;

    static {
        Character.toString('.');
        char c = File.separatorChar;
        a = c;
        char c2 = '\\';
        if (c != '/') {
            if (c != '\\') {
                k3.w(String.valueOf(c));
                return;
            }
            c2 = '/';
        }
        b = c2;
        Pattern.compile("^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$");
        Pattern.compile("^[a-zA-Z0-9][a-zA-Z0-9-]*$");
    }

    public static int a(String str) {
        int i;
        if (str == null) {
            return -1;
        }
        char c = a;
        if (c == '\\') {
            int iLastIndexOf = str.lastIndexOf(c);
            int iLastIndexOf2 = str.lastIndexOf(b);
            if (iLastIndexOf == -1) {
                i = iLastIndexOf2 == -1 ? 0 : iLastIndexOf2 + 1;
            } else {
                if (iLastIndexOf2 != -1) {
                    iLastIndexOf = Math.max(iLastIndexOf, iLastIndexOf2);
                }
                i = iLastIndexOf + 1;
            }
            if (str.indexOf(58, i) != -1) {
                k3.w("NTFS ADS separator (':') in file name is forbidden.");
                return 0;
            }
        }
        int iLastIndexOf3 = str.lastIndexOf(46);
        if (Math.max(str.lastIndexOf(47), str.lastIndexOf(92)) > iLastIndexOf3) {
            return -1;
        }
        return iLastIndexOf3;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        if (str.indexOf(0) < 0) {
            int iA = a(str);
            return iA == -1 ? str : str.substring(0, iA);
        }
        k3.w("Null character present in file/path name. There are no known legitimate use cases for such data, but several injection attacks may use it");
        return null;
    }
}
