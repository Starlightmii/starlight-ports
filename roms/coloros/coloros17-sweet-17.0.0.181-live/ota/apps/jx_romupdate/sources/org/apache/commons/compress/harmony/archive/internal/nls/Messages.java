package org.apache.commons.compress.harmony.archive.internal.nls;

import defpackage.r5;
import defpackage.sa;
import java.lang.invoke.VarHandle;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Messages {
    private static ResourceBundle bundle;

    static {
        try {
            bundle = setLocale(Locale.getDefault(), "org.apache.commons.compress.harmony.archive.internal.nls.messages");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    /* JADX WARN: Code duplicated, block: B:32:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0057 A[SYNTHETIC] */
    public static String format(String str, Object[] objArr) {
        byte bDigit;
        int i;
        StringBuilder sb = new StringBuilder((objArr.length * 20) + str.length());
        int length = objArr.length;
        String[] strArr = new String[length];
        r5 r5Var = new r5(1);
        r5Var.b = objArr;
        VarHandle.storeStoreFence();
        Arrays.setAll(strArr, r5Var);
        int length2 = 0;
        while (true) {
            int iIndexOf = str.indexOf(123, length2);
            if (iIndexOf < 0) {
                break;
            }
            if (iIndexOf != 0) {
                int i2 = iIndexOf - 1;
                if (str.charAt(i2) == '\\') {
                    if (iIndexOf != 1) {
                        sb.append(str.substring(length2, i2));
                    }
                    sb.append('{');
                    i = iIndexOf + 1;
                } else if (iIndexOf > str.length() - 3) {
                    sb.append(str.substring(length2));
                    length2 = str.length();
                } else {
                    int i3 = iIndexOf + 1;
                    bDigit = (byte) Character.digit(str.charAt(i3), 10);
                    if (bDigit >= 0 || str.charAt(iIndexOf + 2) != '}') {
                        sb.append(str.substring(length2, i3));
                        length2 = i3;
                    } else {
                        sb.append(str.substring(length2, iIndexOf));
                        if (bDigit >= length) {
                            sb.append("<missing argument>");
                        } else {
                            sb.append(strArr[bDigit]);
                        }
                        i = iIndexOf + 3;
                    }
                }
                length2 = i;
            } else if (iIndexOf > str.length() - 3) {
                sb.append(str.substring(length2));
                length2 = str.length();
            } else {
                int i4 = iIndexOf + 1;
                bDigit = (byte) Character.digit(str.charAt(i4), 10);
                if (bDigit >= 0) {
                }
                sb.append(str.substring(length2, i4));
                length2 = i4;
            }
        }
        if (length2 < str.length()) {
            sb.append(str.substring(length2));
        }
        return sb.toString();
    }

    public static String getString(String str) {
        ResourceBundle resourceBundle = bundle;
        if (resourceBundle == null) {
            return str;
        }
        try {
            return resourceBundle.getString(str);
        } catch (MissingResourceException unused) {
            return "Missing message: " + str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$format$0(Object[] objArr, int i) {
        return Objects.toString(objArr[i], "<null>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$setLocale$1(String str, Locale locale, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        return ResourceBundle.getBundle(str, locale, classLoader);
    }

    public static ResourceBundle setLocale(Locale locale, String str) {
        try {
            sa saVar = new sa(0);
            saVar.b = str;
            saVar.c = locale;
            VarHandle.storeStoreFence();
            return (ResourceBundle) AccessController.doPrivileged(saVar);
        } catch (MissingResourceException unused) {
            return null;
        }
    }

    public static String getString(String str, char c) {
        return getString(str, new Object[]{String.valueOf(c)});
    }

    public static String getString(String str, int i) {
        return getString(str, new Object[]{Integer.toString(i)});
    }

    public static String getString(String str, Object obj) {
        return getString(str, new Object[]{obj});
    }

    public static String getString(String str, Object obj, Object obj2) {
        return getString(str, new Object[]{obj, obj2});
    }

    public static String getString(String str, Object[] objArr) {
        ResourceBundle resourceBundle = bundle;
        if (resourceBundle != null) {
            try {
                str = resourceBundle.getString(str);
            } catch (MissingResourceException unused) {
            }
        }
        return format(str, objArr);
    }
}
