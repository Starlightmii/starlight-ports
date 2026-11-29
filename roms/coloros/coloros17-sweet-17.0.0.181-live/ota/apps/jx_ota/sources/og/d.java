package og;

import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.apache.commons.io.IOCase;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f12058a = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char f12059b;
    public static final char c;

    static {
        Character.toString('.');
        char c4 = File.separatorChar;
        f12059b = c4;
        char c6 = '\\';
        if (c4 != '/') {
            if (c4 != '\\') {
                throw new IllegalArgumentException(String.valueOf(c4));
            }
            c6 = '/';
        }
        c = c6;
        Pattern.compile("^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$");
        Pattern.compile("^[a-zA-Z0-9][a-zA-Z0-9-]*$");
    }

    public static String a(String str) {
        int i9;
        if (str == null) {
            return null;
        }
        char c4 = f12059b;
        if (c4 == '\\') {
            int iLastIndexOf = str.lastIndexOf(c4);
            int iLastIndexOf2 = str.lastIndexOf(c);
            if (iLastIndexOf == -1) {
                i9 = iLastIndexOf2 == -1 ? 0 : iLastIndexOf2 + 1;
            } else {
                if (iLastIndexOf2 != -1) {
                    iLastIndexOf = Math.max(iLastIndexOf, iLastIndexOf2);
                }
                i9 = iLastIndexOf + 1;
            }
            if (str.indexOf(58, i9) != -1) {
                throw new IllegalArgumentException("NTFS ADS separator (':') in file name is forbidden.");
            }
        }
        int iLastIndexOf3 = str.lastIndexOf(46);
        if (Math.max(str.lastIndexOf(47), str.lastIndexOf(92)) > iLastIndexOf3) {
            iLastIndexOf3 = -1;
        }
        return iLastIndexOf3 == -1 ? "" : str.substring(iLastIndexOf3 + 1);
    }

    public static boolean b(String str, String str2, IOCase iOCase) {
        String[] strArr;
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            IOCase iOCaseValue = IOCase.value(iOCase, IOCase.SENSITIVE);
            if (str2.indexOf(63) == -1 && str2.indexOf(42) == -1) {
                strArr = new String[]{str2};
            } else {
                char[] charArray = str2.toCharArray();
                ArrayList arrayList = new ArrayList();
                StringBuilder sb2 = new StringBuilder();
                int length = charArray.length;
                int i9 = 0;
                char c4 = 0;
                while (i9 < length) {
                    char c6 = charArray[i9];
                    if (c6 == '?' || c6 == '*') {
                        if (sb2.length() != 0) {
                            arrayList.add(sb2.toString());
                            sb2.setLength(0);
                        }
                        if (c6 == '?') {
                            arrayList.add("?");
                        } else if (c4 != '*') {
                            arrayList.add("*");
                        }
                    } else {
                        sb2.append(c6);
                    }
                    i9++;
                    c4 = c6;
                }
                if (sb2.length() != 0) {
                    arrayList.add(sb2.toString());
                }
                strArr = (String[]) arrayList.toArray(f12058a);
            }
            ArrayDeque arrayDeque = new ArrayDeque(strArr.length);
            boolean z10 = false;
            int length2 = 0;
            int i10 = 0;
            do {
                if (!arrayDeque.isEmpty()) {
                    int[] iArr = (int[]) arrayDeque.pop();
                    i10 = iArr[0];
                    length2 = iArr[1];
                    z10 = true;
                }
                while (true) {
                    if (i10 < strArr.length) {
                        if (strArr[i10].equals("?")) {
                            length2++;
                            if (length2 <= str.length()) {
                                z10 = false;
                            }
                        } else {
                            if (strArr[i10].equals("*")) {
                                if (i10 == strArr.length - 1) {
                                    length2 = str.length();
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                            } else if (z10) {
                                length2 = iOCaseValue.checkIndexOf(str, length2, strArr[i10]);
                                if (length2 == -1) {
                                    break;
                                }
                                int iCheckIndexOf = iOCaseValue.checkIndexOf(str, length2 + 1, strArr[i10]);
                                if (iCheckIndexOf >= 0) {
                                    arrayDeque.push(new int[]{i10, iCheckIndexOf});
                                }
                                length2 = strArr[i10].length() + length2;
                                z10 = false;
                            } else {
                                if (!iOCaseValue.checkRegionMatches(str, length2, strArr[i10])) {
                                    break;
                                }
                                length2 = strArr[i10].length() + length2;
                                z10 = false;
                            }
                            i10++;
                        }
                        i10++;
                    }
                    break;
                }
                if (i10 == strArr.length && length2 == str.length()) {
                    return true;
                }
            } while (!arrayDeque.isEmpty());
        }
        return false;
    }
}
