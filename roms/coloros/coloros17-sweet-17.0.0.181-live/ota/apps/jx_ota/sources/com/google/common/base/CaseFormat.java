package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LOWER_UNDERSCORE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public abstract class CaseFormat {
    public static final CaseFormat LOWER_CAMEL;
    public static final CaseFormat LOWER_HYPHEN;
    public static final CaseFormat LOWER_UNDERSCORE;
    public static final CaseFormat UPPER_CAMEL;
    public static final CaseFormat UPPER_UNDERSCORE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CaseFormat[] f6000a;
    private final g wordBoundary;
    private final String wordSeparator;

    public static final class StringConverter extends l implements Serializable {
        private static final long serialVersionUID = 0;
        private final CaseFormat sourceFormat;
        private final CaseFormat targetFormat;

        public StringConverter(CaseFormat caseFormat, CaseFormat caseFormat2) {
            caseFormat.getClass();
            this.sourceFormat = caseFormat;
            caseFormat2.getClass();
            this.targetFormat = caseFormat2;
        }

        @Override // com.google.common.base.l, com.google.common.base.o
        public boolean equals(Object obj) {
            if (!(obj instanceof StringConverter)) {
                return false;
            }
            StringConverter stringConverter = (StringConverter) obj;
            return this.sourceFormat.equals(stringConverter.sourceFormat) && this.targetFormat.equals(stringConverter.targetFormat);
        }

        public int hashCode() {
            return this.targetFormat.hashCode() ^ this.sourceFormat.hashCode();
        }

        public String toString() {
            return this.sourceFormat + ".converterTo(" + this.targetFormat + ")";
        }

        @Override // com.google.common.base.l
        public String doBackward(String str) {
            return this.targetFormat.to(this.sourceFormat, str);
        }

        @Override // com.google.common.base.l
        public String doForward(String str) {
            return this.sourceFormat.to(this.targetFormat, str);
        }
    }

    static {
        CaseFormat caseFormat = new CaseFormat("LOWER_HYPHEN", 0, new d('-'), "-") { // from class: com.google.common.base.CaseFormat.1
            @Override // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat2, String str) {
                if (caseFormat2 == CaseFormat.LOWER_UNDERSCORE) {
                    return str.replace('-', '_');
                }
                return caseFormat2 == CaseFormat.UPPER_UNDERSCORE ? y.F(str.replace('-', '_')) : super.convert(caseFormat2, str);
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str) {
                return y.D(str);
            }
        };
        LOWER_HYPHEN = caseFormat;
        String str = "_";
        CaseFormat caseFormat2 = new CaseFormat("LOWER_UNDERSCORE", 1, new d('_'), str) { // from class: com.google.common.base.CaseFormat.2
            @Override // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat3, String str2) {
                if (caseFormat3 == CaseFormat.LOWER_HYPHEN) {
                    return str2.replace('_', '-');
                }
                return caseFormat3 == CaseFormat.UPPER_UNDERSCORE ? y.F(str2) : super.convert(caseFormat3, str2);
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str2) {
                return y.D(str2);
            }
        };
        LOWER_UNDERSCORE = caseFormat2;
        String str2 = "";
        CaseFormat caseFormat3 = new CaseFormat("LOWER_CAMEL", 2, new b() { // from class: com.google.common.base.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final char f6018a = 'A';

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final char f6019b = 'Z';

            @Override // com.google.common.base.g
            public final boolean d(char c) {
                return this.f6018a <= c && c <= this.f6019b;
            }

            public final String toString() {
                return "CharMatcher.inRange('" + g.a(this.f6018a) + "', '" + g.a(this.f6019b) + "')";
            }
        }, str2) { // from class: com.google.common.base.CaseFormat.3
            @Override // com.google.common.base.CaseFormat
            public String normalizeFirstWord(String str3) {
                return y.D(str3);
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str3) {
                return CaseFormat.access$100(str3);
            }
        };
        LOWER_CAMEL = caseFormat3;
        CaseFormat caseFormat4 = new CaseFormat("UPPER_CAMEL", 3, new b() { // from class: com.google.common.base.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final char f6018a = 'A';

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final char f6019b = 'Z';

            @Override // com.google.common.base.g
            public final boolean d(char c) {
                return this.f6018a <= c && c <= this.f6019b;
            }

            public final String toString() {
                return "CharMatcher.inRange('" + g.a(this.f6018a) + "', '" + g.a(this.f6019b) + "')";
            }
        }, str2) { // from class: com.google.common.base.CaseFormat.4
            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str3) {
                return CaseFormat.access$100(str3);
            }
        };
        UPPER_CAMEL = caseFormat4;
        CaseFormat caseFormat5 = new CaseFormat("UPPER_UNDERSCORE", 4, new d('_'), str) { // from class: com.google.common.base.CaseFormat.5
            @Override // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat6, String str3) {
                if (caseFormat6 == CaseFormat.LOWER_HYPHEN) {
                    return y.D(str3.replace('_', '-'));
                }
                return caseFormat6 == CaseFormat.LOWER_UNDERSCORE ? y.D(str3) : super.convert(caseFormat6, str3);
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str3) {
                return y.F(str3);
            }
        };
        UPPER_UNDERSCORE = caseFormat5;
        f6000a = new CaseFormat[]{caseFormat, caseFormat2, caseFormat3, caseFormat4, caseFormat5};
    }

    public CaseFormat(String str, int i9, g gVar, String str2, AnonymousClass1 anonymousClass1) {
        super(str, i9);
        this.wordBoundary = gVar;
        this.wordSeparator = str2;
    }

    public static String access$100(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt ^ ' ');
        }
        sb2.append(cCharAt);
        sb2.append(y.D(str.substring(1)));
        return sb2.toString();
    }

    public static CaseFormat valueOf(String str) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, str);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) f6000a.clone();
    }

    public String convert(CaseFormat caseFormat, String str) {
        StringBuilder sb2 = null;
        int length = 0;
        int iC = -1;
        while (true) {
            iC = this.wordBoundary.c(iC + 1, str);
            if (iC == -1) {
                break;
            }
            if (length == 0) {
                sb2 = new StringBuilder((caseFormat.wordSeparator.length() * 4) + str.length());
                sb2.append(caseFormat.normalizeFirstWord(str.substring(length, iC)));
            } else {
                Objects.requireNonNull(sb2);
                sb2.append(caseFormat.normalizeWord(str.substring(length, iC)));
            }
            sb2.append(caseFormat.wordSeparator);
            length = this.wordSeparator.length() + iC;
        }
        if (length == 0) {
            return caseFormat.normalizeFirstWord(str);
        }
        Objects.requireNonNull(sb2);
        sb2.append(caseFormat.normalizeWord(str.substring(length)));
        return sb2.toString();
    }

    public l converterTo(CaseFormat caseFormat) {
        return new StringConverter(this, caseFormat);
    }

    public String normalizeFirstWord(String str) {
        return normalizeWord(str);
    }

    public abstract String normalizeWord(String str);

    public final String to(CaseFormat caseFormat, String str) {
        caseFormat.getClass();
        str.getClass();
        return caseFormat == this ? str : convert(caseFormat, str);
    }
}
