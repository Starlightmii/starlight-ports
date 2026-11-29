package org.apache.commons.compress.harmony.archive.internal.nls;

import java.security.AccessController;
import java.util.Arrays;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.ResourceBundle;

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

    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0053 A[SYNTHETIC] */
    public static String format(String str, Object[] objArr) {
        byte bDigit;
        int i7;
        StringBuilder sb = new StringBuilder((objArr.length * 20) + str.length());
        int length = objArr.length;
        String[] strArr = new String[length];
        Arrays.setAll(strArr, new b(objArr, 0));
        int length2 = 0;
        while (true) {
            int iIndexOf = str.indexOf(123, length2);
            if (iIndexOf < 0) {
                break;
            }
            if (iIndexOf != 0) {
                int i10 = iIndexOf - 1;
                if (str.charAt(i10) == '\\') {
                    if (iIndexOf != 1) {
                        sb.append(str.substring(length2, i10));
                    }
                    sb.append('{');
                    i7 = iIndexOf + 1;
                } else if (iIndexOf > str.length() - 3) {
                    sb.append(str.substring(length2));
                    length2 = str.length();
                } else {
                    int i11 = iIndexOf + 1;
                    bDigit = (byte) Character.digit(str.charAt(i11), 10);
                    if (bDigit >= 0 || str.charAt(iIndexOf + 2) != '}') {
                        sb.append(str.substring(length2, i11));
                        length2 = i11;
                    } else {
                        sb.append(str.substring(length2, iIndexOf));
                        if (bDigit >= length) {
                            sb.append("<missing argument>");
                        } else {
                            sb.append(strArr[bDigit]);
                        }
                        i7 = iIndexOf + 3;
                    }
                }
                length2 = i7;
            } else if (iIndexOf > str.length() - 3) {
                sb.append(str.substring(length2));
                length2 = str.length();
            } else {
                int i12 = iIndexOf + 1;
                bDigit = (byte) Character.digit(str.charAt(i12), 10);
                if (bDigit >= 0) {
                }
                sb.append(str.substring(length2, i12));
                length2 = i12;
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
            return okio.a.k("Missing message: ", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$format$0(Object[] objArr, int i7) {
        return Objects.toString(objArr[i7], "<null>");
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
            return (ResourceBundle) AccessController.doPrivileged(new a(str, locale, 0));
        } catch (MissingResourceException unused) {
            return null;
        }
    }

    public static String getString(String str, char c5) {
        return getString(str, new Object[]{String.valueOf(c5)});
    }

    public static String getString(String str, int i7) {
        return getString(str, new Object[]{Integer.toString(i7)});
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
