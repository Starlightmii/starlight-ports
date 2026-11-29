package w1;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f9903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Enum[] f9904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Enum[] f9905c;
    public final long[] d;

    public h(Class cls) {
        t1.b bVar;
        this.f9903a = cls;
        this.f9905c = (Enum[]) cls.getEnumConstants();
        HashMap map = new HashMap();
        int i7 = 0;
        while (true) {
            Enum[] enumArr = this.f9905c;
            if (i7 >= enumArr.length) {
                break;
            }
            Enum r5 = enumArr[i7];
            String strName = r5.name();
            t1.b bVar2 = null;
            try {
                bVar = (t1.b) b2.q.y(cls.getField(strName));
                if (bVar != null) {
                    try {
                        String strName2 = bVar.name();
                        if (strName2 != null && strName2.length() > 0) {
                            strName = strName2;
                        }
                    } catch (Exception unused) {
                        bVar2 = bVar;
                        bVar = bVar2;
                    }
                }
            } catch (Exception unused2) {
            }
            int i10 = 0;
            long j = -3750763034362895579L;
            long j3 = -3750763034362895579L;
            while (i10 < strName.length()) {
                int iCharAt = strName.charAt(i10);
                int i11 = i7;
                long j4 = ((long) iCharAt) ^ j;
                if (iCharAt >= 65 && iCharAt <= 90) {
                    iCharAt += 32;
                }
                j3 = (((long) iCharAt) ^ j3) * 1099511628211L;
                i10++;
                j = j4 * 1099511628211L;
                i7 = i11;
            }
            int i12 = i7;
            map.put(Long.valueOf(j), r5);
            if (j != j3) {
                map.put(Long.valueOf(j3), r5);
            }
            if (bVar != null) {
                for (String str : bVar.alternateNames()) {
                    long jCharAt = -3750763034362895579L;
                    for (int i13 = 0; i13 < str.length(); i13++) {
                        jCharAt = (jCharAt ^ ((long) str.charAt(i13))) * 1099511628211L;
                    }
                    if (jCharAt != j && jCharAt != j3) {
                        map.put(Long.valueOf(jCharAt), r5);
                    }
                }
            }
            i7 = i12 + 1;
        }
        this.d = new long[map.size()];
        Iterator it = map.keySet().iterator();
        int i14 = 0;
        while (it.hasNext()) {
            this.d[i14] = ((Long) it.next()).longValue();
            i14++;
        }
        Arrays.sort(this.d);
        this.f9904b = new Enum[this.d.length];
        int i15 = 0;
        while (true) {
            long[] jArr = this.d;
            if (i15 >= jArr.length) {
                return;
            }
            this.f9904b[i15] = (Enum) map.get(Long.valueOf(jArr[i15]));
            i15++;
        }
    }

    public final Enum a(long j) {
        int iBinarySearch;
        Enum[] enumArr = this.f9904b;
        if (enumArr != null && (iBinarySearch = Arrays.binarySearch(this.d, j)) >= 0) {
            return enumArr[iBinarySearch];
        }
        return null;
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        try {
            v1.g gVar = bVar.f9718e;
            int i7 = gVar.f9751a;
            Class cls = this.f9903a;
            if (i7 == 2) {
                int iG = gVar.G();
                gVar.Q(16);
                if (iG >= 0) {
                    Enum[] enumArr = this.f9905c;
                    if (iG < enumArr.length) {
                        return enumArr[iG];
                    }
                }
                throw new s1.d("parse enum " + cls.getName() + " error, value : " + iG);
            }
            if (i7 != 4) {
                if (i7 == 8) {
                    gVar.Q(16);
                    return null;
                }
                throw new s1.d("parse enum " + cls.getName() + " error, value : " + bVar.I(null));
            }
            String strS0 = gVar.s0();
            gVar.Q(16);
            if (strS0.length() == 0) {
                return null;
            }
            long j = -3750763034362895579L;
            long j3 = -3750763034362895579L;
            for (int i10 = 0; i10 < strS0.length(); i10++) {
                int iCharAt = strS0.charAt(i10);
                long j4 = j ^ ((long) iCharAt);
                if (iCharAt >= 65 && iCharAt <= 90) {
                    iCharAt += 32;
                }
                j = j4 * 1099511628211L;
                j3 = (j3 ^ ((long) iCharAt)) * 1099511628211L;
            }
            Enum enumA = a(j);
            if (enumA == null && j3 != j) {
                enumA = a(j3);
            }
            if (enumA == null && gVar.J(v1.c.ErrorOnEnumNotMatch.f9748a)) {
                throw new s1.d("not match enum value, " + cls.getName() + " : " + strS0);
            }
            return enumA;
        } catch (s1.d e10) {
            throw e10;
        } catch (Exception e11) {
            throw new s1.d(e11.getMessage(), e11);
        }
    }

    @Override // w1.r
    public final int d() {
        return 2;
    }
}
