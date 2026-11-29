package org.apache.commons.io;

import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.function.IntUnaryOperator;
import org.apache.commons.lang3.SystemProperties;

/* JADX INFO: loaded from: classes.dex */
public enum FileSystem {
    GENERIC(4096, false, false, Integer.MAX_VALUE, Integer.MAX_VALUE, new int[]{0}, new String[0], false, false, IOUtils.DIR_SEPARATOR_UNIX),
    LINUX(8192, true, true, 255, 4096, new int[]{0, 47}, new String[0], false, false, IOUtils.DIR_SEPARATOR_UNIX),
    MAC_OSX(4096, true, true, 255, 1024, new int[]{0, 47, 58}, new String[0], false, false, IOUtils.DIR_SEPARATOR_UNIX),
    WINDOWS(4096, false, true, 255, 32000, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 34, 42, 47, 58, 60, 62, 63, 92, 124}, new String[]{"AUX", "COM1", "COM2", "COM3", "COM4", "COM5", "COM6", "COM7", "COM8", "COM9", "CON", "CONIN$", "CONOUT$", "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6", "LPT7", "LPT8", "LPT9", "NUL", "PRN"}, true, true, IOUtils.DIR_SEPARATOR_WINDOWS);

    private final int blockSize;
    private final boolean casePreserving;
    private final boolean caseSensitive;
    private final int[] illegalFileNameChars;
    private final int maxFileNameLength;
    private final int maxPathLength;
    private final char nameSeparator;
    private final char nameSeparatorOther;
    private final String[] reservedFileNames;
    private final boolean reservedFileNamesExtensions;
    private final boolean supportsDriveLetter;
    private static final boolean IS_OS_LINUX = getOsMatchesName("Linux");
    private static final boolean IS_OS_MAC = getOsMatchesName("Mac");
    private static final String OS_NAME_WINDOWS_PREFIX = "Windows";
    private static final boolean IS_OS_WINDOWS = getOsMatchesName(OS_NAME_WINDOWS_PREFIX);
    private static final FileSystem CURRENT = current();

    FileSystem(int i7, boolean z10, boolean z11, int i10, int i11, int[] iArr, String[] strArr, boolean z12, boolean z13, char c5) {
        this.blockSize = i7;
        this.maxFileNameLength = i10;
        this.maxPathLength = i11;
        Objects.requireNonNull(iArr, "illegalFileNameChars");
        this.illegalFileNameChars = iArr;
        Objects.requireNonNull(strArr, "reservedFileNames");
        this.reservedFileNames = strArr;
        this.reservedFileNamesExtensions = z12;
        this.caseSensitive = z10;
        this.casePreserving = z11;
        this.supportsDriveLetter = z13;
        this.nameSeparator = c5;
        this.nameSeparatorOther = FilenameUtils.flipSeparator(c5);
    }

    private static FileSystem current() {
        if (IS_OS_LINUX) {
            return LINUX;
        }
        if (IS_OS_MAC) {
            return MAC_OSX;
        }
        return IS_OS_WINDOWS ? WINDOWS : GENERIC;
    }

    public static FileSystem getCurrent() {
        return CURRENT;
    }

    private static boolean getOsMatchesName(String str) {
        return isOsNameMatch(getSystemProperty(SystemProperties.OS_NAME), str);
    }

    private static String getSystemProperty(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            System.err.println("Caught a SecurityException reading the system property '" + str + "'; the SystemUtils property value will default to null.");
            return null;
        }
    }

    private static int indexOf(CharSequence charSequence, int i7, int i10) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(i7, i10);
        }
        int length = charSequence.length();
        if (i10 < 0) {
            i10 = 0;
        }
        if (i7 < 65536) {
            while (i10 < length) {
                if (charSequence.charAt(i10) == i7) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        if (i7 <= 1114111) {
            char[] chars = Character.toChars(i7);
            while (i10 < length - 1) {
                char cCharAt = charSequence.charAt(i10);
                int i11 = i10 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                if (cCharAt == chars[0] && cCharAt2 == chars[1]) {
                    return i10;
                }
                i10 = i11;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isIllegalFileNameChar(int i7) {
        return Arrays.binarySearch(this.illegalFileNameChars, i7) >= 0;
    }

    private static boolean isOsNameMatch(String str, String str2) {
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str.toUpperCase(locale).startsWith(str2.toUpperCase(locale));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$toLegalFileName$0(char c5, int i7) {
        return isIllegalFileNameChar(i7) ? c5 : i7;
    }

    private static String replace(String str, char c5, char c10) {
        if (str == null) {
            return null;
        }
        return str.replace(c5, c10);
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    public char[] getIllegalFileNameChars() {
        char[] cArr = new char[this.illegalFileNameChars.length];
        int i7 = 0;
        while (true) {
            int[] iArr = this.illegalFileNameChars;
            if (i7 >= iArr.length) {
                return cArr;
            }
            cArr[i7] = (char) iArr[i7];
            i7++;
        }
    }

    public int[] getIllegalFileNameCodePoints() {
        return (int[]) this.illegalFileNameChars.clone();
    }

    public int getMaxFileNameLength() {
        return this.maxFileNameLength;
    }

    public int getMaxPathLength() {
        return this.maxPathLength;
    }

    public char getNameSeparator() {
        return this.nameSeparator;
    }

    public String[] getReservedFileNames() {
        return (String[]) this.reservedFileNames.clone();
    }

    public boolean isCasePreserving() {
        return this.casePreserving;
    }

    public boolean isCaseSensitive() {
        return this.caseSensitive;
    }

    public boolean isLegalFileName(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() > this.maxFileNameLength || isReservedFileName(charSequence)) {
            return false;
        }
        return charSequence.chars().noneMatch(new b(0, this));
    }

    public boolean isReservedFileName(CharSequence charSequence) {
        if (this.reservedFileNamesExtensions) {
            charSequence = trimExtension(charSequence);
        }
        return Arrays.binarySearch(this.reservedFileNames, charSequence) >= 0;
    }

    public String normalizeSeparators(String str) {
        return replace(str, this.nameSeparatorOther, this.nameSeparator);
    }

    public boolean supportsDriveLetter() {
        return this.supportsDriveLetter;
    }

    public String toLegalFileName(String str, final char c5) {
        if (isIllegalFileNameChar(c5)) {
            throw new IllegalArgumentException(String.format("The replacement character '%s' cannot be one of the %s illegal characters: %s", c5 == 0 ? "\\0" : Character.valueOf(c5), name(), Arrays.toString(this.illegalFileNameChars)));
        }
        int length = str.length();
        int i7 = this.maxFileNameLength;
        if (length > i7) {
            str = str.substring(0, i7);
        }
        int[] array = str.chars().map(new IntUnaryOperator() { // from class: org.apache.commons.io.a
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i10) {
                return this.f7699a.lambda$toLegalFileName$0(c5, i10);
            }
        }).toArray();
        return new String(array, 0, array.length);
    }

    public CharSequence trimExtension(CharSequence charSequence) {
        int iIndexOf = indexOf(charSequence, 46, 0);
        return iIndexOf < 0 ? charSequence : charSequence.subSequence(0, iIndexOf);
    }
}
