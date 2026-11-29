package org.apache.commons.lang3.text;

import java.text.Format;
import java.text.MessageFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.m;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class ExtendedMessageFormat extends MessageFormat {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long serialVersionUID = -2362048321261811743L;
    private final Map<String, Object> registry;
    private String toPattern;

    public ExtendedMessageFormat(String str) {
        this(str, Locale.getDefault());
    }

    public static void b(String str, ParsePosition parsePosition, StringBuilder sb2) {
        if (sb2 != null) {
            sb2.append('\'');
        }
        c(parsePosition);
        int index = parsePosition.getIndex();
        char[] charArray = str.toCharArray();
        for (int index2 = parsePosition.getIndex(); index2 < str.length(); index2++) {
            if (charArray[parsePosition.getIndex()] == '\'') {
                c(parsePosition);
                if (sb2 == null) {
                    return;
                }
                sb2.append(charArray, index, parsePosition.getIndex() - index);
                return;
            }
            c(parsePosition);
        }
        throw new IllegalArgumentException(androidx.view.e.f(index, "Unterminated quoted string at position "));
    }

    public static void c(ParsePosition parsePosition) {
        parsePosition.setIndex(parsePosition.getIndex() + 1);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[PHI: r2
      0x003d: PHI (r2v6 char) = (r2v5 char), (r2v10 char), (r2v10 char) binds: [B:7:0x002a, B:9:0x0037, B:10:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    public static int d(String str, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        e(str, parsePosition);
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        while (!z10 && parsePosition.getIndex() < str.length()) {
            char cCharAt = str.charAt(parsePosition.getIndex());
            if (Character.isWhitespace(cCharAt)) {
                e(str, parsePosition);
                cCharAt = str.charAt(parsePosition.getIndex());
                if (cCharAt == ',' || cCharAt == '}') {
                    if ((cCharAt != ',' || cCharAt == '}') && sb2.length() > 0) {
                    }
                    boolean z11 = !Character.isDigit(cCharAt);
                    sb2.append(cCharAt);
                    z10 = z11;
                } else {
                    z10 = true;
                }
            } else {
                return cCharAt != ',' ? Integer.parseInt(sb2.toString()) : Integer.parseInt(sb2.toString());
                boolean z12 = !Character.isDigit(cCharAt);
                sb2.append(cCharAt);
                z10 = z12;
            }
            c(parsePosition);
        }
        if (!z10) {
            throw new IllegalArgumentException(androidx.view.e.f(index, "Unterminated format element at position "));
        }
        StringBuilder sbR = androidx.view.e.r(index, "Invalid format argument index at position ", ": ");
        sbR.append(str.substring(index, parsePosition.getIndex()));
        throw new IllegalArgumentException(sbR.toString());
    }

    public static void e(String str, ParsePosition parsePosition) {
        char[] charArray = str.toCharArray();
        do {
            f fVar = h.c;
            int index = parsePosition.getIndex();
            fVar.getClass();
            int length = charArray.length;
            int iA = fVar.a(index, charArray);
            parsePosition.setIndex(parsePosition.getIndex() + iA);
            if (iA <= 0) {
                return;
            }
        } while (parsePosition.getIndex() < str.length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    @Override // java.text.MessageFormat
    public final void applyPattern(String str) {
        boolean z10;
        String strTrim;
        if (this.registry == null) {
            super.applyPattern(str);
            this.toPattern = super.toPattern();
            return;
        }
        ArrayList<Format> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb2 = new StringBuilder(str.length());
        ParsePosition parsePosition = new ParsePosition(0);
        char[] charArray = str.toCharArray();
        int i9 = 0;
        while (parsePosition.getIndex() < str.length()) {
            char c = charArray[parsePosition.getIndex()];
            if (c != '\'') {
                if (c == '{') {
                    i9++;
                    e(str, parsePosition);
                    int index = parsePosition.getIndex();
                    parsePosition.setIndex(parsePosition.getIndex() + 1);
                    int iD = d(str, parsePosition);
                    sb2.append('{');
                    sb2.append(iD);
                    e(str, parsePosition);
                    if (charArray[parsePosition.getIndex()] == ',') {
                        parsePosition.setIndex(parsePosition.getIndex() + 1);
                        int index2 = parsePosition.getIndex();
                        e(str, parsePosition);
                        int index3 = parsePosition.getIndex();
                        int i10 = 1;
                        while (true) {
                            if (parsePosition.getIndex() >= str.length()) {
                                throw new IllegalArgumentException(androidx.view.e.f(index2, "Unterminated format element at position "));
                            }
                            char cCharAt = str.charAt(parsePosition.getIndex());
                            if (cCharAt != '\'') {
                                if (cCharAt != '{') {
                                    if (cCharAt == '}' && (i10 = i10 - 1) == 0) {
                                        String strSubstring = str.substring(index3, parsePosition.getIndex());
                                        if (this.registry != null) {
                                            int iIndexOf = strSubstring.indexOf(44);
                                            if (iIndexOf > 0) {
                                                strTrim = strSubstring.substring(0, iIndexOf).trim();
                                                strSubstring.substring(iIndexOf + 1).getClass();
                                            } else {
                                                strTrim = strSubstring;
                                            }
                                            if (this.registry.get(strTrim) != null) {
                                                throw new ClassCastException();
                                            }
                                        }
                                        sb2.append(',');
                                        sb2.append(strSubstring);
                                        break;
                                    }
                                } else {
                                    i10++;
                                }
                            } else {
                                b(str, parsePosition, null);
                            }
                            c(parsePosition);
                        }
                    }
                    arrayList.add(null);
                    arrayList2.add(null);
                    if (arrayList.size() != i9) {
                        throw new IllegalArgumentException("The validated expression is false");
                    }
                    if (arrayList2.size() != i9) {
                        throw new IllegalArgumentException("The validated expression is false");
                    }
                    if (charArray[parsePosition.getIndex()] != '}') {
                        throw new IllegalArgumentException(androidx.view.e.f(index, "Unreadable format element at position "));
                    }
                }
                sb2.append(charArray[parsePosition.getIndex()]);
                c(parsePosition);
            } else {
                b(str, parsePosition, sb2);
            }
        }
        super.applyPattern(sb2.toString());
        String pattern = super.toPattern();
        if (arrayList2.isEmpty() ? false : arrayList2.stream().anyMatch(new com.oplus.account.netrequest.intercepter.g(9))) {
            StringBuilder sb3 = new StringBuilder(pattern.length() * 2);
            z10 = false;
            ParsePosition parsePosition2 = new ParsePosition(0);
            int i11 = -1;
            int i12 = 0;
            while (parsePosition2.getIndex() < pattern.length()) {
                char cCharAt2 = pattern.charAt(parsePosition2.getIndex());
                if (cCharAt2 == '\'') {
                    b(pattern, parsePosition2, sb3);
                } else if (cCharAt2 != '{') {
                    if (cCharAt2 == '}') {
                        i12--;
                    }
                    sb3.append(cCharAt2);
                    c(parsePosition2);
                } else {
                    i12++;
                    sb3.append('{');
                    parsePosition2.setIndex(parsePosition2.getIndex() + 1);
                    sb3.append(d(pattern, parsePosition2));
                    if (i12 == 1) {
                        i11++;
                        String str2 = (String) arrayList2.get(i11);
                        if (str2 != null) {
                            sb3.append(',');
                            sb3.append(str2);
                        }
                    }
                }
            }
            pattern = sb3.toString();
        } else {
            z10 = false;
        }
        this.toPattern = pattern;
        if (arrayList.isEmpty() ? z10 : arrayList.stream().anyMatch(new com.oplus.account.netrequest.intercepter.g(9))) {
            Format[] formats = getFormats();
            ?? r6 = z10;
            for (Format format : arrayList) {
                if (format != null) {
                    formats[r6] = format;
                }
                r6++;
            }
            super.setFormats(formats);
        }
    }

    @Override // java.text.MessageFormat
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || !(obj instanceof ExtendedMessageFormat)) {
            return false;
        }
        ExtendedMessageFormat extendedMessageFormat = (ExtendedMessageFormat) obj;
        return Objects.equals(this.registry, extendedMessageFormat.registry) && Objects.equals(this.toPattern, extendedMessageFormat.toPattern);
    }

    @Override // java.text.MessageFormat
    public int hashCode() {
        return Objects.hash(this.registry, this.toPattern) + (super.hashCode() * 31);
    }

    @Override // java.text.MessageFormat
    public void setFormat(int i9, Format format) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatByArgumentIndex(int i9, Format format) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormats(Format[] formatArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatsByArgumentIndex(Format[] formatArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public String toPattern() {
        return this.toPattern;
    }

    public ExtendedMessageFormat(String str, Locale locale) {
        this(str, locale, null);
    }

    public ExtendedMessageFormat(String str, Locale locale, Map<String, Object> map) {
        super("");
        setLocale(m.a(locale));
        this.registry = map;
        applyPattern(str);
    }

    public ExtendedMessageFormat(String str, Map<String, Object> map) {
        this(str, Locale.getDefault(), map);
    }
}
