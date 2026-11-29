package org.apache.commons.lang3.time;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Objects;
import java.util.TimeZone;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes.dex */
public class DurationFormatUtils {
    static final String H = "H";
    public static final String ISO_EXTENDED_FORMAT_PATTERN = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'";
    static final String M = "M";
    static final String S = "S";
    static final String d = "d";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f7965m = "m";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f7966s = "s";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final String f7967y = "y";

    public static class Token {
        private static final Token[] EMPTY_ARRAY = new Token[0];
        private int count;
        private int optionalIndex;
        private final Object value;

        public Token(Object obj, boolean z10, int i7) {
            this.optionalIndex = -1;
            Objects.requireNonNull(obj, "value");
            this.value = obj;
            this.count = 1;
            if (z10) {
                this.optionalIndex = i7;
            }
        }

        public static boolean containsTokenWithValue(Token[] tokenArr, final Object obj) {
            return Stream.of((Object[]) tokenArr).anyMatch(new Predicate() { // from class: org.apache.commons.lang3.time.d
                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    return DurationFormatUtils.Token.lambda$containsTokenWithValue$0(obj, (DurationFormatUtils.Token) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$containsTokenWithValue$0(Object obj, Token token) {
            return token.getValue() == obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof Token) {
                Token token = (Token) obj;
                if (this.value.getClass() != token.value.getClass() || this.count != token.count) {
                    return false;
                }
                Object obj2 = this.value;
                if (obj2 instanceof StringBuilder) {
                    return obj2.toString().equals(token.value.toString());
                }
                if (obj2 instanceof Number) {
                    return obj2.equals(token.value);
                }
                if (obj2 == token.value) {
                    return true;
                }
            }
            return false;
        }

        public int getCount() {
            return this.count;
        }

        public Object getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public void increment() {
            this.count++;
        }

        public String toString() {
            return StringUtils.repeat(this.value.toString(), this.count);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x017c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0059  */
    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    /* JADX WARN: Code duplicated, block: B:19:0x006b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:72:0x0115  */
    /* JADX WARN: Code duplicated, block: B:75:0x011b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0130  */
    /* JADX WARN: Code duplicated, block: B:81:0x0138  */
    /* JADX WARN: Code duplicated, block: B:83:0x013c  */
    /* JADX WARN: Code duplicated, block: B:84:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x014b  */
    /* JADX WARN: Code duplicated, block: B:92:0x014e  */
    /* JADX WARN: Code duplicated, block: B:94:0x015d  */
    /* JADX WARN: Code duplicated, block: B:97:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x014b, please report this as an issue */
    public static String format(Token[] tokenArr, long j, long j3, long j4, long j6, long j7, long j10, long j11, boolean z10) {
        int length;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        StringBuilder sb = new StringBuilder();
        int length2 = tokenArr.length;
        int i7 = 0;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        int i10 = -1;
        int i11 = -1;
        while (i7 < length2) {
            Token token = tokenArr[i7];
            int i12 = i7;
            Object value = token.getValue();
            boolean z19 = z15;
            boolean z20 = value instanceof StringBuilder;
            int count = token.getCount();
            int i13 = length2;
            if (i10 != token.optionalIndex) {
                i10 = token.optionalIndex;
                if (i10 > -1) {
                    z16 = false;
                    z17 = false;
                    length = sb.length();
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (z20) {
                    if (value.equals(f7967y)) {
                        if (j == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z19 || !z14) {
                            sb.append(paddedValue(j, z10, count));
                        }
                    } else if (value.equals(M)) {
                        if (j3 == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z19 || !z14) {
                            sb.append(paddedValue(j3, z10, count));
                        }
                    } else if (value.equals(d)) {
                        if (j4 == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z19 || !z14) {
                            sb.append(paddedValue(j4, z10, count));
                        }
                    } else if (value.equals(H)) {
                        if (j6 == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z19 || !z14) {
                            sb.append(paddedValue(j6, z10, count));
                        }
                    } else {
                        if (value.equals(f7965m)) {
                            if (j7 == 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z19 || !z14) {
                                sb.append(paddedValue(j7, z10, count));
                            }
                            z16 = z14;
                            z18 = false;
                            z12 = true;
                        } else if (value.equals(f7966s)) {
                            if (j10 == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z19 || !z13) {
                                sb.append(paddedValue(j10, z10, count));
                            }
                            z16 = z13;
                            z12 = true;
                            z18 = true;
                        } else if (value.equals(S)) {
                            if (j11 == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z19 && z11) {
                                z12 = true;
                            } else if (z18) {
                                z12 = true;
                                sb.append(paddedValue(j11, true, z10 ? Math.max(3, count) : 3));
                            } else {
                                z12 = true;
                                sb.append(paddedValue(j11, z10, count));
                            }
                            z16 = z11;
                            z18 = false;
                        }
                        if (!z19 && !z20 && !z17) {
                            if (z16) {
                                sb.delete(length, sb.length());
                            }
                            z17 = z12;
                        }
                        i7 = i12 + 1;
                        i11 = length;
                        z15 = z19;
                        length2 = i13;
                    }
                    z16 = z14;
                    z18 = false;
                    z12 = true;
                    if (!z19) {
                    }
                    i7 = i12 + 1;
                    i11 = length;
                    z15 = z19;
                    length2 = i13;
                } else if (z19 || !z16) {
                    sb.append(value.toString());
                }
                z12 = true;
                if (!z19) {
                }
                i7 = i12 + 1;
                i11 = length;
                z15 = z19;
                length2 = i13;
            }
            length = i11;
            if (z20) {
                if (value.equals(f7967y)) {
                    if (j == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z19) {
                        sb.append(paddedValue(j, z10, count));
                    } else {
                        sb.append(paddedValue(j, z10, count));
                    }
                } else if (value.equals(M)) {
                    if (j3 == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z19) {
                        sb.append(paddedValue(j3, z10, count));
                    } else {
                        sb.append(paddedValue(j3, z10, count));
                    }
                } else if (value.equals(d)) {
                    if (j4 == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z19) {
                        sb.append(paddedValue(j4, z10, count));
                    } else {
                        sb.append(paddedValue(j4, z10, count));
                    }
                } else if (value.equals(H)) {
                    if (j6 == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z19) {
                        sb.append(paddedValue(j6, z10, count));
                    } else {
                        sb.append(paddedValue(j6, z10, count));
                    }
                } else {
                    if (value.equals(f7965m)) {
                        if (j7 == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z19) {
                        }
                        sb.append(paddedValue(j7, z10, count));
                        z16 = z14;
                        z18 = false;
                        z12 = true;
                    } else if (value.equals(f7966s)) {
                        if (j10 == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z19) {
                            sb.append(paddedValue(j10, z10, count));
                        } else {
                            sb.append(paddedValue(j10, z10, count));
                        }
                        z16 = z13;
                        z12 = true;
                        z18 = true;
                    } else if (value.equals(S)) {
                        if (j11 == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z19) {
                            if (z18) {
                                z12 = true;
                                sb.append(paddedValue(j11, true, z10 ? Math.max(3, count) : 3));
                            } else {
                                z12 = true;
                                sb.append(paddedValue(j11, z10, count));
                            }
                        } else if (z18) {
                            z12 = true;
                            sb.append(paddedValue(j11, true, z10 ? Math.max(3, count) : 3));
                        } else {
                            z12 = true;
                            sb.append(paddedValue(j11, z10, count));
                        }
                        z16 = z11;
                        z18 = false;
                    }
                    if (!z19) {
                    }
                    i7 = i12 + 1;
                    i11 = length;
                    z15 = z19;
                    length2 = i13;
                }
                z16 = z14;
                z18 = false;
                z12 = true;
                if (!z19) {
                }
                i7 = i12 + 1;
                i11 = length;
                z15 = z19;
                length2 = i13;
            } else if (z19) {
                sb.append(value.toString());
            } else {
                sb.append(value.toString());
            }
            z12 = true;
            if (!z19) {
            }
            i7 = i12 + 1;
            i11 = length;
            z15 = z19;
            length2 = i13;
        }
        return sb.toString();
    }

    public static String formatDuration(long j, String str) {
        return formatDuration(j, str, true);
    }

    public static String formatDurationHMS(long j) {
        return formatDuration(j, "HH:mm:ss.SSS");
    }

    public static String formatDurationISO(long j) {
        return formatDuration(j, ISO_EXTENDED_FORMAT_PATTERN, false);
    }

    public static String formatDurationWords(long j, boolean z10, boolean z11) {
        String duration = formatDuration(j, "d' days 'H' hours 'm' minutes 's' seconds'");
        if (z10) {
            duration = okio.a.k(StringUtils.SPACE, duration);
            String strReplaceOnce = StringUtils.replaceOnce(duration, " 0 days", "");
            if (strReplaceOnce.length() != duration.length()) {
                String strReplaceOnce2 = StringUtils.replaceOnce(strReplaceOnce, " 0 hours", "");
                duration = strReplaceOnce2.length() != strReplaceOnce.length() ? StringUtils.replaceOnce(strReplaceOnce2, " 0 minutes", "") : strReplaceOnce;
            }
            if (!duration.isEmpty()) {
                duration = duration.substring(1);
            }
        }
        if (z11) {
            String strReplaceOnce3 = StringUtils.replaceOnce(duration, " 0 seconds", "");
            if (strReplaceOnce3.length() != duration.length()) {
                duration = StringUtils.replaceOnce(strReplaceOnce3, " 0 minutes", "");
                if (duration.length() != strReplaceOnce3.length()) {
                    String strReplaceOnce4 = StringUtils.replaceOnce(duration, " 0 hours", "");
                    if (strReplaceOnce4.length() != duration.length()) {
                        duration = StringUtils.replaceOnce(strReplaceOnce4, " 0 days", "");
                    }
                } else {
                    duration = strReplaceOnce3;
                }
            }
        }
        return StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.replaceOnce(StringUtils.SPACE + duration, " 1 seconds", " 1 second"), " 1 minutes", " 1 minute"), " 1 hours", " 1 hour"), " 1 days", " 1 day").trim();
    }

    public static String formatPeriod(long j, long j3, String str) {
        return formatPeriod(j, j3, str, true, TimeZone.getDefault());
    }

    public static String formatPeriodISO(long j, long j3) {
        return formatPeriod(j, j3, ISO_EXTENDED_FORMAT_PATTERN, false, TimeZone.getDefault());
    }

    public static Token[] lexx(String str) {
        String str2;
        ArrayList arrayList = new ArrayList(str.length());
        int i7 = -1;
        boolean z10 = false;
        boolean z11 = false;
        StringBuilder sb = null;
        Token token = null;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (!z10 || cCharAt == '\'') {
                if (cCharAt != '\'') {
                    if (cCharAt == 'H') {
                        str2 = H;
                    } else if (cCharAt == 'M') {
                        str2 = M;
                    } else if (cCharAt == 'S') {
                        str2 = S;
                    } else if (cCharAt != '[') {
                        if (cCharAt == ']') {
                            if (!z11) {
                                throw new IllegalArgumentException(okio.a.f(i10, "Attempting to close unopened optional block at index: "));
                            }
                            z11 = false;
                        } else if (cCharAt == 'd') {
                            str2 = d;
                        } else if (cCharAt == 'm') {
                            str2 = f7965m;
                        } else if (cCharAt == 's') {
                            str2 = f7966s;
                        } else if (cCharAt != 'y') {
                            if (sb == null) {
                                sb = new StringBuilder();
                                arrayList.add(new Token(sb, z11, i7));
                            }
                            sb.append(cCharAt);
                        } else {
                            str2 = f7967y;
                        }
                        str2 = null;
                    } else {
                        if (z11) {
                            throw new IllegalArgumentException(okio.a.f(i10, "Nested optional block at index: "));
                        }
                        i7++;
                        str2 = null;
                        z11 = true;
                    }
                } else if (z10) {
                    z10 = false;
                    sb = null;
                    str2 = null;
                } else {
                    sb = new StringBuilder();
                    arrayList.add(new Token(sb, z11, i7));
                    str2 = null;
                    z10 = true;
                }
                if (str2 != null) {
                    if (token == null || !token.getValue().equals(str2)) {
                        token = new Token(str2, z11, i7);
                        arrayList.add(token);
                    } else {
                        token.increment();
                    }
                    sb = null;
                }
            } else {
                sb.append(cCharAt);
            }
        }
        if (z10) {
            throw new IllegalArgumentException("Unmatched quote in format: ".concat(str));
        }
        if (z11) {
            throw new IllegalArgumentException("Unmatched optional in format: ".concat(str));
        }
        return (Token[]) arrayList.toArray(Token.EMPTY_ARRAY);
    }

    private static String paddedValue(long j, boolean z10, int i7) {
        String string = Long.toString(j);
        return z10 ? StringUtils.leftPad(string, i7, '0') : string;
    }

    public static String formatDuration(long j, String str, boolean z10) {
        long j3;
        long j4;
        long j6;
        long j7;
        long j10;
        Validate.inclusiveBetween(0L, Long.MAX_VALUE, j, "durationMillis must not be negative");
        Token[] tokenArrLexx = lexx(str);
        if (Token.containsTokenWithValue(tokenArrLexx, d)) {
            j4 = j / 86400000;
            j3 = j - (86400000 * j4);
        } else {
            j3 = j;
            j4 = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, H)) {
            long j11 = j3 / 3600000;
            j3 -= 3600000 * j11;
            j6 = j11;
        } else {
            j6 = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, f7965m)) {
            long j12 = j3 / 60000;
            j3 -= 60000 * j12;
            j7 = j12;
        } else {
            j7 = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, f7966s)) {
            j10 = j3 / 1000;
            j3 -= 1000 * j10;
        } else {
            j10 = 0;
        }
        return format(tokenArrLexx, 0L, 0L, j4, j6, j7, j10, j3, z10);
    }

    public static String formatPeriod(long j, long j3, String str, boolean z10, TimeZone timeZone) {
        int i7 = 0;
        Validate.isTrue(j <= j3, "startMillis must not be greater than endMillis", new Object[0]);
        Token[] tokenArrLexx = lexx(str);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date(j));
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(new Date(j3));
        int i10 = calendar2.get(14) - calendar.get(14);
        int i11 = calendar2.get(13) - calendar.get(13);
        int i12 = calendar2.get(12) - calendar.get(12);
        int i13 = calendar2.get(11) - calendar.get(11);
        int actualMaximum = calendar2.get(5) - calendar.get(5);
        int i14 = calendar2.get(2) - calendar.get(2);
        int i15 = calendar2.get(1) - calendar.get(1);
        while (i10 < 0) {
            i10 += TarArchiveEntry.MILLIS_PER_SECOND;
            i11--;
        }
        while (i11 < 0) {
            i11 += 60;
            i12--;
        }
        while (i12 < 0) {
            i12 += 60;
            i13--;
        }
        while (i13 < 0) {
            i13 += 24;
            actualMaximum--;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, M)) {
            while (actualMaximum < 0) {
                actualMaximum += calendar.getActualMaximum(5);
                i14--;
                calendar.add(2, 1);
            }
            while (i14 < 0) {
                i14 += 12;
                i15--;
            }
            if (!Token.containsTokenWithValue(tokenArrLexx, f7967y) && i15 != 0) {
                while (i15 != 0) {
                    i14 += i15 * 12;
                    i15 = 0;
                }
            }
        } else {
            if (!Token.containsTokenWithValue(tokenArrLexx, f7967y)) {
                int i16 = calendar2.get(1);
                if (i14 < 0) {
                    i16--;
                }
                while (calendar.get(1) != i16) {
                    int actualMaximum2 = (calendar.getActualMaximum(6) - calendar.get(6)) + actualMaximum;
                    if ((calendar instanceof GregorianCalendar) && calendar.get(2) == 1 && calendar.get(5) == 29) {
                        actualMaximum2++;
                    }
                    calendar.add(1, 1);
                    actualMaximum = calendar.get(6) + actualMaximum2;
                }
                i15 = 0;
            }
            while (calendar.get(2) != calendar2.get(2)) {
                actualMaximum += calendar.getActualMaximum(5);
                calendar.add(2, 1);
            }
            i14 = 0;
            while (actualMaximum < 0) {
                actualMaximum += calendar.getActualMaximum(5);
                i14--;
                calendar.add(2, 1);
            }
        }
        if (!Token.containsTokenWithValue(tokenArrLexx, d)) {
            i13 += actualMaximum * 24;
            actualMaximum = 0;
        }
        if (!Token.containsTokenWithValue(tokenArrLexx, H)) {
            i12 += i13 * 60;
            i13 = 0;
        }
        if (!Token.containsTokenWithValue(tokenArrLexx, f7965m)) {
            i11 += i12 * 60;
            i12 = 0;
        }
        if (Token.containsTokenWithValue(tokenArrLexx, f7966s)) {
            i7 = i11;
        } else {
            i10 += i11 * TarArchiveEntry.MILLIS_PER_SECOND;
        }
        return format(tokenArrLexx, i15, i14, actualMaximum, i13, i12, i7, i10, z10);
    }
}
