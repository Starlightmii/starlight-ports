package org.apache.commons.io;

import java.util.Objects;
import java.util.stream.Stream;
import og.e;
import og.f;

/* JADX INFO: loaded from: classes2.dex */
public enum IOCase {
    SENSITIVE("Sensitive", true),
    INSENSITIVE("Insensitive", false),
    SYSTEM("System", FileSystem.getCurrent().isCaseSensitive());

    private static final long serialVersionUID = -6343169151696340687L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient boolean f12322a;
    private final String name;

    IOCase(String str, boolean z10) {
        this.name = str;
        this.f12322a = z10;
    }

    public static IOCase forName(String str) {
        return (IOCase) Stream.of((Object[]) values()).filter(new e(str, 0)).findFirst().orElseThrow(new f(str, 0));
    }

    public static boolean isCaseSensitive(IOCase iOCase) {
        return iOCase != null && iOCase.isCaseSensitive();
    }

    private Object readResolve() {
        return forName(this.name);
    }

    public static IOCase value(IOCase iOCase, IOCase iOCase2) {
        return iOCase != null ? iOCase : iOCase2;
    }

    public int checkCompareTo(String str, String str2) {
        Objects.requireNonNull(str, "str1");
        Objects.requireNonNull(str2, "str2");
        return this.f12322a ? str.compareTo(str2) : str.compareToIgnoreCase(str2);
    }

    public boolean checkEndsWith(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        int length = str2.length();
        return str.regionMatches(!this.f12322a, str.length() - length, str2, 0, length);
    }

    public boolean checkEquals(String str, String str2) {
        return str == str2 || (str != null && (!this.f12322a ? !str.equalsIgnoreCase(str2) : !str.equals(str2)));
    }

    public int checkIndexOf(String str, int i9, String str2) {
        int length;
        if (str == null || str2 == null || (length = str.length() - str2.length()) < i9) {
            return -1;
        }
        while (i9 <= length) {
            if (checkRegionMatches(str, i9, str2)) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    public boolean checkRegionMatches(String str, int i9, String str2) {
        return (str == null || str2 == null || !str.regionMatches(this.f12322a ^ true, i9, str2, 0, str2.length())) ? false : true;
    }

    public boolean checkStartsWith(String str, String str2) {
        return (str == null || str2 == null || !str.regionMatches(this.f12322a ^ true, 0, str2, 0, str2.length())) ? false : true;
    }

    public String getName() {
        return this.name;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }

    public boolean isCaseSensitive() {
        return this.f12322a;
    }
}
