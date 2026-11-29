package kotlin.time;

import kotlin.jvm.internal.j;
import o9.e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f10979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f10980b;
    public static final /* synthetic */ int c = 0;

    static {
        int i9 = c.f10981a;
        f10979a = e.m(4611686018427387903L);
        f10980b = e.m(-4611686018427387903L);
    }

    public static final long a(long j2, long j3) {
        long j4 = 1000000;
        long j10 = j3 / j4;
        long j11 = j2 + j10;
        if (-4611686018426L > j11 || j11 >= 4611686018427L) {
            return e.m(hg.c.j(j11));
        }
        long j12 = ((j11 * j4) + (j3 - (j10 * j4))) << 1;
        int i9 = c.f10981a;
        return j12;
    }

    public static final void b(StringBuilder sb2, int i9, int i10, int i11, String str) {
        CharSequence charSequenceSubSequence;
        sb2.append(i9);
        if (i10 != 0) {
            sb2.append('.');
            String strValueOf = String.valueOf(i10);
            j.g(strValueOf, "<this>");
            if (i11 < 0) {
                throw new IllegalArgumentException(androidx.view.e.h(i11, "Desired length ", " is less than zero."));
            }
            if (i11 <= strValueOf.length()) {
                charSequenceSubSequence = strValueOf.subSequence(0, strValueOf.length());
            } else {
                StringBuilder sb3 = new StringBuilder(i11);
                int length = i11 - strValueOf.length();
                int i12 = 1;
                if (1 <= length) {
                    while (true) {
                        sb3.append('0');
                        if (i12 == length) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                sb3.append((CharSequence) strValueOf);
                charSequenceSubSequence = sb3;
            }
            String string = charSequenceSubSequence.toString();
            int i13 = -1;
            int length2 = string.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i14 = length2 - 1;
                    if (string.charAt(length2) != '0') {
                        i13 = length2;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length2 = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (i15 < 3) {
                sb2.append((CharSequence) string, 0, i15);
            } else {
                sb2.append((CharSequence) string, 0, ((i13 + 3) / 3) * 3);
            }
        }
        sb2.append(str);
    }

    public static final boolean c(long j2) {
        return j2 == f10979a || j2 == f10980b;
    }

    public static final long d(long j2, DurationUnit unit) {
        j.g(unit, "unit");
        if (j2 == f10979a) {
            return Long.MAX_VALUE;
        }
        if (j2 == f10980b) {
            return Long.MIN_VALUE;
        }
        long j3 = j2 >> 1;
        DurationUnit sourceUnit = (((int) j2) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
        j.g(sourceUnit, "sourceUnit");
        return unit.getTimeUnit().convert(j3, sourceUnit.getTimeUnit());
    }
}
