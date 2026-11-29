package org.apache.commons.io;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.Arrays;
import java.util.Locale;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import okio.Segment;
import org.apache.commons.io.FileSystem;

/* JADX INFO: loaded from: classes2.dex */
public enum FileSystem {
    GENERIC(4096, false, false, CborTagType.MAX_VALUE, CborTagType.MAX_VALUE, new int[]{0}, new String[0], false, false, '/'),
    LINUX(Segment.SIZE, true, true, 255, 4096, new int[]{0, 47}, new String[0], false, false, '/'),
    MAC_OSX(4096, true, true, 255, Segment.SHARE_MINIMUM, new int[]{0, 47, 58}, new String[0], false, false, '/'),
    WINDOWS(4096, false, true, 255, 32000, new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 34, 42, 47, 58, 60, 62, 63, 92, 124}, new String[]{"AUX", "COM1", "COM2", "COM3", "COM4", "COM5", "COM6", "COM7", "COM8", "COM9", "COM²", "COM³", "COM¹", "CON", "CONIN$", "CONOUT$", "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6", "LPT7", "LPT8", "LPT9", "LPT²", "LPT³", "LPT¹", "NUL", "PRN"}, true, true, '\\');


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FileSystem f12319a;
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

    static {
        FileSystem fileSystem = GENERIC;
        FileSystem fileSystem2 = LINUX;
        FileSystem fileSystem3 = MAC_OSX;
        FileSystem fileSystem4 = WINDOWS;
        boolean zA = a("Linux");
        boolean zA2 = a("Mac");
        boolean zA3 = a("Windows");
        if (zA) {
            fileSystem = fileSystem2;
        } else if (zA2) {
            fileSystem = fileSystem3;
        } else if (zA3) {
            fileSystem = fileSystem4;
        }
        f12319a = fileSystem;
    }

    FileSystem(int i9, boolean z10, boolean z11, int i10, int i11, int[] iArr, String[] strArr, boolean z12, boolean z13, char c) {
        this.blockSize = i9;
        this.maxFileNameLength = i10;
        this.maxPathLength = i11;
        this.illegalFileNameChars = iArr;
        this.reservedFileNames = strArr;
        this.reservedFileNamesExtensions = z12;
        this.caseSensitive = z10;
        this.casePreserving = z11;
        this.supportsDriveLetter = z13;
        this.nameSeparator = c;
        char c4 = '\\';
        if (c != '/') {
            if (c != '\\') {
                throw new IllegalArgumentException(String.valueOf(c));
            }
            c4 = '/';
        }
        this.nameSeparatorOther = c4;
    }

    public static boolean a(String str) {
        String property;
        try {
            property = System.getProperty("os.name");
        } catch (SecurityException unused) {
            System.err.println("Caught a SecurityException reading the system property 'os.name'; the SystemUtils property value will default to null.");
            property = null;
        }
        if (property == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return property.toUpperCase(locale).startsWith(str.toUpperCase(locale));
    }

    public static FileSystem getCurrent() {
        return f12319a;
    }

    public final boolean b(int i9) {
        return Arrays.binarySearch(this.illegalFileNameChars, i9) >= 0;
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    public char[] getIllegalFileNameChars() {
        char[] cArr = new char[this.illegalFileNameChars.length];
        int i9 = 0;
        while (true) {
            int[] iArr = this.illegalFileNameChars;
            if (i9 >= iArr.length) {
                return cArr;
            }
            cArr[i9] = (char) iArr[i9];
            i9++;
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
        return charSequence.chars().noneMatch(new IntPredicate() { // from class: og.b
            @Override // java.util.function.IntPredicate
            public final boolean test(int i9) {
                FileSystem fileSystem = FileSystem.GENERIC;
                return this.f12056a.b(i9);
            }
        });
    }

    public boolean isReservedFileName(CharSequence charSequence) {
        if (this.reservedFileNamesExtensions) {
            charSequence = trimExtension(charSequence);
        }
        return Arrays.binarySearch(this.reservedFileNames, charSequence) >= 0;
    }

    public String normalizeSeparators(String str) {
        char c = this.nameSeparatorOther;
        char c4 = this.nameSeparator;
        if (str == null) {
            return null;
        }
        return str.replace(c, c4);
    }

    public boolean supportsDriveLetter() {
        return this.supportsDriveLetter;
    }

    public String toLegalFileName(String str, final char c) {
        if (b(c)) {
            throw new IllegalArgumentException(String.format("The replacement character '%s' cannot be one of the %s illegal characters: %s", c == 0 ? "\\0" : Character.valueOf(c), name(), Arrays.toString(this.illegalFileNameChars)));
        }
        int length = str.length();
        int i9 = this.maxFileNameLength;
        if (length > i9) {
            str = str.substring(0, i9);
        }
        int[] array = str.chars().map(new IntUnaryOperator() { // from class: og.a
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i10) {
                FileSystem fileSystem = FileSystem.GENERIC;
                return this.f12054a.b(i10) ? c : i10;
            }
        }).toArray();
        return new String(array, 0, array.length);
    }

    public CharSequence trimExtension(CharSequence charSequence) {
        int iIndexOf;
        if (charSequence instanceof String) {
            iIndexOf = ((String) charSequence).indexOf(46, 0);
        } else {
            int length = charSequence.length();
            for (int i9 = 0; i9 < length; i9++) {
                if (charSequence.charAt(i9) == '.') {
                    iIndexOf = i9;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf < 0 ? charSequence : charSequence.subSequence(0, iIndexOf);
    }
}
