package x1;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class y extends m0 implements f0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t[] f10381i;
    public final t[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f10382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile transient long[] f10383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile transient short[] f10384m;

    public y(j0 j0Var) {
        t[] tVarArr;
        this.f10382k = j0Var;
        b2.d[] dVarArr = (b2.d[]) j0Var.f10285f;
        this.j = new t[dVarArr.length];
        int i7 = 0;
        while (true) {
            tVarArr = this.j;
            if (i7 >= tVarArr.length) {
                break;
            }
            tVarArr[i7] = new t((Class) j0Var.f10282b, dVarArr[i7]);
            i7++;
        }
        b2.d[] dVarArr2 = (b2.d[]) j0Var.f10284e;
        if (dVarArr2 == dVarArr) {
            this.f10381i = tVarArr;
            return;
        }
        this.f10381i = new t[dVarArr2.length];
        for (int i10 = 0; i10 < this.f10381i.length; i10++) {
            t tVarH = h(dVarArr2[i10].f2441a);
            if (tVarH == null) {
                t[] tVarArr2 = this.j;
                System.arraycopy(tVarArr2, 0, this.f10381i, 0, tVarArr2.length);
                return;
            }
            this.f10381i[i10] = tVarH;
        }
    }

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        m(xVar, obj, obj2, type, i7, false);
    }

    public final void g(x xVar) {
        ArrayList arrayList = xVar.f10311g;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        ArrayList arrayList2 = this.f10311g;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public final t h(String str) {
        if (str == null) {
            return null;
        }
        t[] tVarArr = this.j;
        int length = tVarArr.length - 1;
        int i7 = 0;
        while (i7 <= length) {
            int i10 = (i7 + length) >>> 1;
            int iCompareTo = tVarArr[i10].f10358a.f2441a.compareTo(str);
            if (iCompareTo < 0) {
                i7 = i10 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return tVarArr[i10];
                }
                length = i10 - 1;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    public final Object i(Object obj, String str, long j) {
        s1.m0[] m0VarArrValues;
        t tVar;
        int iBinarySearch;
        if (this.f10383l == null) {
            m0VarArrValues = s1.m0.values();
            long[] jArr = new long[this.j.length * m0VarArrValues.length];
            int i7 = 0;
            int i10 = 0;
            while (true) {
                t[] tVarArr = this.j;
                if (i7 >= tVarArr.length) {
                    break;
                }
                String str2 = tVarArr[i7].f10358a.f2441a;
                jArr[i10] = b2.q.s(str2);
                i10++;
                for (s1.m0 m0Var : m0VarArrValues) {
                    String strA = m0Var.a(str2);
                    if (!str2.equals(strA)) {
                        jArr[i10] = b2.q.s(strA);
                        i10++;
                    }
                }
                i7++;
            }
            Arrays.sort(jArr, 0, i10);
            this.f10383l = new long[i10];
            System.arraycopy(jArr, 0, this.f10383l, 0, i10);
        } else {
            m0VarArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.f10383l, j);
        if (iBinarySearch2 >= 0) {
            if (this.f10384m == null) {
                if (m0VarArrValues == null) {
                    m0VarArrValues = s1.m0.values();
                }
                short[] sArr = new short[this.f10383l.length];
                Arrays.fill(sArr, (short) -1);
                int i11 = 0;
                while (true) {
                    t[] tVarArr2 = this.j;
                    if (i11 >= tVarArr2.length) {
                        break;
                    }
                    String str3 = tVarArr2[i11].f10358a.f2441a;
                    int iBinarySearch3 = Arrays.binarySearch(this.f10383l, b2.q.s(str3));
                    if (iBinarySearch3 >= 0) {
                        sArr[iBinarySearch3] = (short) i11;
                    }
                    for (s1.m0 m0Var2 : m0VarArrValues) {
                        String strA2 = m0Var2.a(str3);
                        if (!str3.equals(strA2) && (iBinarySearch = Arrays.binarySearch(this.f10383l, b2.q.s(strA2))) >= 0) {
                            sArr[iBinarySearch] = (short) i11;
                        }
                    }
                    i11++;
                }
                this.f10384m = sArr;
            }
            short s9 = this.f10384m[iBinarySearch2];
            if (s9 != -1) {
                tVar = this.j[s9];
            } else {
                tVar = null;
            }
        } else {
            tVar = null;
        }
        if (tVar == null) {
            return null;
        }
        try {
            return tVar.a(obj);
        } catch (IllegalAccessException e10) {
            throw new s1.d(okio.a.k("getFieldValue error.", str), e10);
        } catch (InvocationTargetException e11) {
            throw new s1.d(okio.a.k("getFieldValue error.", str), e11);
        }
    }

    public final ArrayList j(Object obj) {
        t[] tVarArr = this.j;
        ArrayList arrayList = new ArrayList(tVarArr.length);
        for (t tVar : tVarArr) {
            arrayList.add(tVar.a(obj));
        }
        return arrayList;
    }

    public final LinkedHashMap k(Object obj) {
        t[] tVarArr = this.j;
        LinkedHashMap linkedHashMap = new LinkedHashMap(tVarArr.length);
        for (t tVar : tVarArr) {
            boolean zB = o0.b(tVar.f10360c, o0.SkipTransientField);
            b2.d dVar = tVar.f10358a;
            if (!zB || dVar == null || !dVar.f2450l) {
                boolean z10 = dVar.f2454p;
                String str = dVar.f2441a;
                if (z10) {
                    Object objA = tVar.a(obj);
                    TimeZone timeZone = s1.a.f8768a;
                    Object objG = s1.a.g(objA, k0.f10289h);
                    if (objG instanceof Map) {
                        linkedHashMap.putAll((Map) objG);
                    } else {
                        linkedHashMap.put(str, tVar.a(obj));
                    }
                } else {
                    linkedHashMap.put(str, tVar.a(obj));
                }
            }
        }
        return linkedHashMap;
    }

    public final boolean l(x xVar, int i7) {
        int i10 = o0.BeanToArray.f10352a;
        return ((this.f10382k.f10281a & i10) == 0 && !xVar.j.f10322h && (i7 & i10) == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0187 A[Catch: all -> 0x011a, Exception -> 0x011f, TRY_ENTER, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a5 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c7 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01cb A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01d1 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01db A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:156:0x0200 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x020b A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0213 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x022f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0235 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x023b A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0241 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x024a A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0252 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x026e  */
    /* JADX WARN: Code duplicated, block: B:191:0x0274 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0277 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x027d A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x0284  */
    /* JADX WARN: Code duplicated, block: B:205:0x029c  */
    /* JADX WARN: Code duplicated, block: B:208:0x02a2 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x02a6 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x02ae A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x02b6 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x02ba A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x02c9 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0347  */
    /* JADX WARN: Code duplicated, block: B:265:0x034b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:266:0x034d  */
    /* JADX WARN: Code duplicated, block: B:269:0x0353 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x0361  */
    /* JADX WARN: Code duplicated, block: B:276:0x036f A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:277:0x0373  */
    /* JADX WARN: Code duplicated, block: B:279:0x0377 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:280:0x0379 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0383 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:283:0x0385 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0391 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x039f  */
    /* JADX WARN: Code duplicated, block: B:288:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:291:0x03a6 A[PHI: r28
      0x03a6: PHI (r28v4 boolean) = (r28v6 boolean), (r28v7 boolean) binds: [B:290:0x03a4, B:286:0x039d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:292:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:294:0x03ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:298:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:300:0x03b9 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x03c4 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x03cb A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x03d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:309:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:326:0x0412 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x0426 A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:334:0x042c A[Catch: all -> 0x011a, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:78:0x0102, B:84:0x0115, B:95:0x012b, B:97:0x0137, B:100:0x0141, B:107:0x0154, B:111:0x0161, B:114:0x016d, B:117:0x017a, B:120:0x0187, B:122:0x018d, B:124:0x0199, B:208:0x02a2, B:210:0x02a6, B:212:0x02ae, B:214:0x02b6, B:216:0x02ba, B:218:0x02be, B:221:0x02c9, B:223:0x02cd, B:225:0x02d1, B:228:0x02dc, B:230:0x02e0, B:232:0x02e4, B:235:0x02ef, B:237:0x02f3, B:239:0x02f7, B:242:0x0306, B:244:0x030a, B:246:0x030e, B:249:0x031d, B:251:0x0321, B:253:0x0325, B:256:0x0334, B:258:0x0338, B:260:0x033c, B:267:0x034f, B:269:0x0353, B:274:0x0364, B:276:0x036f, B:280:0x0379, B:281:0x037c, B:334:0x042c, B:336:0x0430, B:339:0x0439, B:341:0x0443, B:342:0x044b, B:344:0x0451, B:283:0x0385, B:285:0x0391, B:300:0x03b9, B:303:0x03cb, B:306:0x03d3, B:311:0x03e0, B:313:0x03eb, B:315:0x03f2, B:316:0x03f6, B:318:0x03f9, B:319:0x03fd, B:320:0x0401, B:322:0x0406, B:324:0x040b, B:326:0x0412, B:328:0x0416, B:331:0x0422, B:332:0x0426, B:301:0x03c4, B:128:0x01a5, B:130:0x01b3, B:132:0x01b7, B:136:0x01c3, B:138:0x01c7, B:139:0x01cb, B:141:0x01d1, B:143:0x01d5, B:145:0x01db, B:147:0x01e9, B:149:0x01ed, B:153:0x01f9, B:156:0x0200, B:158:0x0206, B:161:0x020b, B:163:0x0213, B:165:0x0221, B:167:0x0225, B:171:0x0231, B:173:0x0235, B:174:0x023b, B:176:0x0241, B:178:0x0245, B:179:0x024a, B:181:0x0252, B:183:0x0260, B:185:0x0264, B:189:0x0270, B:191:0x0274, B:192:0x0277, B:194:0x027d, B:196:0x0281, B:198:0x0286, B:200:0x028a, B:202:0x0294, B:361:0x048c, B:363:0x0494, B:365:0x049f), top: B:400:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x0457  */
    /* JADX WARN: Code duplicated, block: B:376:0x04d2 A[Catch: all -> 0x04e7, TRY_ENTER, TryCatch #6 {all -> 0x04e7, blocks: (B:373:0x04b0, B:376:0x04d2, B:386:0x0524, B:388:0x052a, B:389:0x0542, B:391:0x0546, B:396:0x0550, B:397:0x0555, B:380:0x04eb, B:382:0x04ef, B:384:0x04f3, B:385:0x050e), top: B:410:0x04b0 }] */
    /* JADX WARN: Code duplicated, block: B:379:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:380:0x04eb A[Catch: all -> 0x04e7, TryCatch #6 {all -> 0x04e7, blocks: (B:373:0x04b0, B:376:0x04d2, B:386:0x0524, B:388:0x052a, B:389:0x0542, B:391:0x0546, B:396:0x0550, B:397:0x0555, B:380:0x04eb, B:382:0x04ef, B:384:0x04f3, B:385:0x050e), top: B:410:0x04b0 }] */
    /* JADX WARN: Code duplicated, block: B:384:0x04f3 A[Catch: all -> 0x04e7, TryCatch #6 {all -> 0x04e7, blocks: (B:373:0x04b0, B:376:0x04d2, B:386:0x0524, B:388:0x052a, B:389:0x0542, B:391:0x0546, B:396:0x0550, B:397:0x0555, B:380:0x04eb, B:382:0x04ef, B:384:0x04f3, B:385:0x050e), top: B:410:0x04b0 }] */
    /* JADX WARN: Code duplicated, block: B:385:0x050e A[Catch: all -> 0x04e7, TryCatch #6 {all -> 0x04e7, blocks: (B:373:0x04b0, B:376:0x04d2, B:386:0x0524, B:388:0x052a, B:389:0x0542, B:391:0x0546, B:396:0x0550, B:397:0x0555, B:380:0x04eb, B:382:0x04ef, B:384:0x04f3, B:385:0x050e), top: B:410:0x04b0 }] */
    /* JADX WARN: Code duplicated, block: B:388:0x052a A[Catch: all -> 0x04e7, TryCatch #6 {all -> 0x04e7, blocks: (B:373:0x04b0, B:376:0x04d2, B:386:0x0524, B:388:0x052a, B:389:0x0542, B:391:0x0546, B:396:0x0550, B:397:0x0555, B:380:0x04eb, B:382:0x04ef, B:384:0x04f3, B:385:0x050e), top: B:410:0x04b0 }] */
    /* JADX WARN: Code duplicated, block: B:391:0x0546 A[Catch: all -> 0x04e7, TryCatch #6 {all -> 0x04e7, blocks: (B:373:0x04b0, B:376:0x04d2, B:386:0x0524, B:388:0x052a, B:389:0x0542, B:391:0x0546, B:396:0x0550, B:397:0x0555, B:380:0x04eb, B:382:0x04ef, B:384:0x04f3, B:385:0x050e), top: B:410:0x04b0 }] */
    /* JADX WARN: Code duplicated, block: B:392:0x054b  */
    /* JADX WARN: Code duplicated, block: B:394:0x054e  */
    /* JADX WARN: Code duplicated, block: B:395:0x054f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3  */
    /* JADX WARN: Instruction removed from duplicated block: B:376:0x04d2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:384:0x04f3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:385:0x050e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:388:0x052a, please report this as an issue */
    public final void m(x xVar, Object obj, Object obj2, Type type, int i7, boolean z10) {
        boolean z11;
        i0 i0Var;
        t tVar;
        String str;
        b2.d dVar;
        Throwable cause;
        char c5;
        i0 i0Var2;
        Object objB;
        int i10;
        Object objTrim;
        Object objF;
        Object objValueOf;
        boolean z12;
        boolean z13;
        char c10;
        boolean zIsAssignableFrom;
        boolean z14;
        char c11;
        int i11;
        t1.b bVarC;
        o0 o0Var;
        int i12;
        int i13;
        int i14;
        int i15;
        IdentityHashMap identityHashMap;
        Object obj3 = obj;
        Type type2 = type;
        int i16 = i7;
        n0 n0Var = xVar.j;
        if (obj3 == null) {
            n0Var.N();
            return;
        }
        i0 i0Var3 = xVar.f10378n;
        int i17 = o0.DisableCircularReferenceDetect.f10352a;
        if (i0Var3 != null && (i0Var3.d & i17) == 0 && (i16 & i17) == 0 && (identityHashMap = xVar.f10377m) != null && identityHashMap.containsKey(obj3)) {
            xVar.p(obj);
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return;
        }
        t[] tVarArr = n0Var.f10320f ? this.j : this.f10381i;
        i0 i0Var4 = xVar.f10378n;
        j0 j0Var = this.f10382k;
        if (!((Class) j0Var.f10282b).isEnum()) {
            xVar.l(i0Var4, obj3, obj2, j0Var.f10281a);
        }
        boolean zL = l(xVar, i16);
        int i18 = zL ? 91 : 123;
        int i19 = zL ? 93 : 125;
        if (!z10) {
            try {
                try {
                    n0Var.write(i18);
                } catch (Exception e10) {
                    e = e10;
                    i0Var = i0Var4;
                    tVar = null;
                    try {
                        str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                        if (obj2 != null) {
                            str = str + ", fieldName : " + obj2;
                        } else if (tVar != null) {
                            if (dVar.f2442b != null) {
                                str = str + ", method : " + dVar.f2442b.getName();
                            } else {
                                str = str + ", fieldName : " + tVar.f10358a.f2441a;
                            }
                        }
                        if (e.getMessage() != null) {
                            str = str + ", " + e.getMessage();
                        }
                        if (e instanceof InvocationTargetException) {
                            cause = e.getCause();
                        } else {
                            cause = null;
                        }
                        if (cause != null) {
                            e = cause;
                        }
                        throw new s1.d(str, e);
                    } catch (Throwable th) {
                        th = th;
                        xVar.f10378n = i0Var;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                i0Var = i0Var4;
                xVar.f10378n = i0Var;
                throw th;
            }
        }
        if (tVarArr.length > 0 && n0Var.o(o0.PrettyFormat)) {
            xVar.f10375k++;
            xVar.k();
        }
        int i20 = j0Var.f10281a;
        o0 o0Var2 = o0.WriteClassName;
        int i21 = o0Var2.f10352a;
        int i22 = i20 & i21;
        String str2 = (String) j0Var.d;
        if (i22 == 0 && (i16 & i21) == 0 && !xVar.j(type2)) {
            c5 = 0;
        } else {
            Class<?> cls = obj3.getClass();
            if (cls != ((cls == type2 || !(type2 instanceof WildcardType)) ? type2 : b2.q.z(type2))) {
                p(xVar, str2, obj3);
                c5 = ',';
            } else {
                c5 = 0;
            }
        }
        boolean zO = n0Var.o(o0Var2);
        o(xVar, c5);
        boolean z15 = c5 == ',';
        boolean zO2 = n0Var.o(o0.SkipTransientField);
        char c12 = 0;
        boolean zO3 = n0Var.o(o0.IgnoreNonFieldGetter);
        boolean z16 = z15;
        int i23 = 0;
        t tVar2 = null;
        while (i23 < tVarArr.length) {
            try {
                int i24 = i23;
                try {
                    t tVar3 = tVarArr[i24];
                    boolean z17 = zO;
                    b2.d dVar2 = tVar3.f10358a;
                    Field field = dVar2.f2443c;
                    boolean z18 = zO2;
                    String str3 = dVar2.f2441a;
                    int i25 = dVar2.f2448i;
                    i0Var2 = i0Var4;
                    try {
                        try {
                            boolean zA = o0.a(n0Var.f10318c, i25, o0.UseSingleQuotes);
                            char c13 = (!n0Var.f10319e || zA) ? c12 : (char) 1;
                            if ((!z18 || !dVar2.f2450l) && (!zO3 || field != null)) {
                                d(xVar);
                                g(xVar);
                                if (!str3.equals(str2) || !xVar.j(type2)) {
                                    try {
                                        objB = tVar3.b(obj3);
                                    } catch (InvocationTargetException e11) {
                                        try {
                                            if (!n0Var.o(o0.IgnoreErrorGetter)) {
                                                throw e11;
                                            }
                                            tVar2 = tVar3;
                                            objB = null;
                                        } catch (Exception e12) {
                                            e = e12;
                                            tVar = tVar3;
                                            i0Var = i0Var2;
                                            str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                            if (obj2 != null) {
                                                str = str + ", fieldName : " + obj2;
                                            } else if (tVar != null) {
                                                if (dVar.f2442b != null) {
                                                    str = str + ", method : " + dVar.f2442b.getName();
                                                } else {
                                                    str = str + ", fieldName : " + tVar.f10358a.f2441a;
                                                }
                                            }
                                            if (e.getMessage() != null) {
                                                str = str + ", " + e.getMessage();
                                            }
                                            if (e instanceof InvocationTargetException) {
                                                cause = e.getCause();
                                            } else {
                                                cause = null;
                                            }
                                            if (cause != null) {
                                                e = cause;
                                            }
                                            throw new s1.d(str, e);
                                        }
                                    }
                                    b(xVar);
                                    Object obj4 = objB;
                                    Class cls2 = dVar2.f2444e;
                                    if (cls2 == String.class) {
                                        i10 = i25;
                                        if ("trim".equals(dVar2.f2455q) && obj4 != null) {
                                            objTrim = ((String) obj4).trim();
                                        }
                                        e(xVar, str3);
                                        objF = f(xVar, tVar3.f10363g, objTrim, i16);
                                        if (objF == null) {
                                            bVarC = dVar2.c();
                                            if (bVarC == null && !"".equals(bVarC.defaultValue())) {
                                                objValueOf = bVarC.defaultValue();
                                            } else if (cls2 == Boolean.class) {
                                                i15 = o0.WriteNullBooleanAsFalse.f10352a;
                                                int i26 = o0.WriteMapNullValue.f10352a;
                                                int i27 = i15 | i26;
                                                if (!zL && (i10 & i27) == 0) {
                                                    if ((n0Var.f10318c & i27) == 0) {
                                                    }
                                                }
                                                if ((i10 & i15) != 0) {
                                                    objValueOf = Boolean.FALSE;
                                                } else if ((n0Var.f10318c & i15) == 0 && (i10 & i26) == 0) {
                                                    objValueOf = Boolean.FALSE;
                                                }
                                            } else if (cls2 == String.class) {
                                                i14 = o0.WriteNullStringAsEmpty.f10352a;
                                                int i28 = o0.WriteMapNullValue.f10352a;
                                                int i29 = i14 | i28;
                                                if (!zL && (i10 & i29) == 0) {
                                                    if ((n0Var.f10318c & i29) == 0) {
                                                    }
                                                }
                                                if ((i10 & i14) != 0 || ((n0Var.f10318c & i14) != 0 && (i10 & i28) == 0)) {
                                                    objValueOf = "";
                                                }
                                            } else if (Number.class.isAssignableFrom(cls2)) {
                                                i13 = o0.WriteNullNumberAsZero.f10352a;
                                                int i30 = o0.WriteMapNullValue.f10352a;
                                                int i31 = i13 | i30;
                                                if (!zL && (i10 & i31) == 0) {
                                                    if ((n0Var.f10318c & i31) == 0) {
                                                    }
                                                }
                                                if ((i10 & i13) != 0) {
                                                    objValueOf = Integer.valueOf(c12);
                                                } else if ((n0Var.f10318c & i13) == 0 && (i10 & i30) == 0) {
                                                    objValueOf = Integer.valueOf(c12);
                                                }
                                            } else if (Collection.class.isAssignableFrom(cls2)) {
                                                i12 = o0.WriteNullListAsEmpty.f10352a;
                                                int i32 = o0.WriteMapNullValue.f10352a;
                                                int i33 = i12 | i32;
                                                if (!zL && (i10 & i33) == 0) {
                                                    if ((n0Var.f10318c & i33) == 0) {
                                                    }
                                                }
                                                if ((i10 & i12) != 0) {
                                                    objValueOf = Collections.EMPTY_LIST;
                                                } else if ((n0Var.f10318c & i12) == 0 && (i10 & i32) == 0) {
                                                    objValueOf = Collections.EMPTY_LIST;
                                                }
                                            } else if (!zL && !tVar3.f10359b) {
                                                o0Var = o0.WriteMapNullValue;
                                                if (!n0Var.n(o0Var.f10352a) || (i10 & o0Var.f10352a) != 0) {
                                                }
                                            }
                                            if (objValueOf != null) {
                                                if (!n0Var.f10323i) {
                                                    i11 = o0.NotWriteDefaultValue.f10352a;
                                                    if ((i10 & i11) != 0 && (j0Var.f10281a & i11) == 0) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr = dVar2.f2451m;
                                                                        n0Var.write(cArr, c12, cArr.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr2 = dVar2.f2451m;
                                                                    n0Var.write(cArr2, c12, cArr2.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                t1.b bVarC2 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if ((cls2 != Byte.TYPE || !(objValueOf instanceof Byte) || ((Byte) objValueOf).byteValue() != 0) && ((cls2 != Short.TYPE || !(objValueOf instanceof Short) || ((Short) objValueOf).shortValue() != 0) && ((cls2 != Integer.TYPE || !(objValueOf instanceof Integer) || ((Integer) objValueOf).intValue() != 0) && ((cls2 != Long.TYPE || !(objValueOf instanceof Long) || ((Long) objValueOf).longValue() != 0) && ((cls2 != Float.TYPE || !(objValueOf instanceof Float) || ((Float) objValueOf).floatValue() != 0.0f) && ((cls2 != Double.TYPE || !(objValueOf instanceof Double) || ((Double) objValueOf).doubleValue() != 0.0d) && (cls2 != Boolean.TYPE || !(objValueOf instanceof Boolean) || ((Boolean) objValueOf).booleanValue()))))))) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr3 = dVar2.f2451m;
                                                                        n0Var.write(cArr3, c12, cArr3.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr4 = dVar2.f2451m;
                                                                    n0Var.write(cArr4, c12, cArr4.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC3 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr5 = dVar2.f2451m;
                                                                        n0Var.write(cArr5, c12, cArr5.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr6 = dVar2.f2451m;
                                                                    n0Var.write(cArr6, c12, cArr6.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC4 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr7 = dVar2.f2451m;
                                                                    n0Var.write(cArr7, c12, cArr7.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr8 = dVar2.f2451m;
                                                                n0Var.write(cArr8, c12, cArr8.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC5 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if ((objValueOf instanceof Map) && ((Map) objValueOf).size() == 0) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17 || !z13 || (!z14 && c11 == 0)) {
                                                                if (c13 != 0) {
                                                                    char[] cArr9 = dVar2.f2451m;
                                                                    n0Var.write(cArr9, c12, cArr9.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr10 = dVar2.f2451m;
                                                            n0Var.write(cArr10, c12, cArr10.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC6 = dVar2.c();
                                                        if (cls2 == String.class || !(bVarC6 == null || bVarC6.serializeUsing() == Void.class)) {
                                                            c10 = 0;
                                                            if (!z13 && (objValueOf instanceof Map) && ((Map) objValueOf).size() == 0) {
                                                                z16 = false;
                                                            } else {
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            if (objValueOf == null) {
                                                                int i34 = tVar3.f10360c;
                                                                int i35 = n0Var.f10318c;
                                                                int i36 = o0.WriteNullStringAsEmpty.f10352a;
                                                                if (((i35 & i36) == 0 || (o0.WriteMapNullValue.f10352a & i34) != 0) && (i34 & i36) == 0) {
                                                                    n0Var.N();
                                                                } else {
                                                                    n0Var.Q("");
                                                                }
                                                            } else {
                                                                String str4 = (String) objValueOf;
                                                                if (zA) {
                                                                    n0Var.S(str4);
                                                                } else {
                                                                    c10 = 0;
                                                                    n0Var.R(str4, (char) 0);
                                                                }
                                                            }
                                                            c10 = 0;
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13 && (objValueOf instanceof Map)) {
                                                    Map map = (Map) objValueOf;
                                                    if (map.size() != 0) {
                                                        if (xVar.j.o(o0.WriteMapNullValue)) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                        Iterator it = map.values().iterator();
                                                        while (it.hasNext()) {
                                                            if (it.next() != null) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    z16 = true;
                                                    break;
                                                }
                                            }
                                        } else {
                                            objF = objF;
                                        }
                                        objValueOf = objF;
                                        if (objValueOf != null) {
                                            if (!n0Var.f10323i) {
                                                if (cls2 != Byte.TYPE) {
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11 = dVar2.f2451m;
                                                                    n0Var.write(cArr11, c12, cArr11.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr12 = dVar2.f2451m;
                                                                n0Var.write(cArr12, c12, cArr12.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC7 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr13 = dVar2.f2451m;
                                                                n0Var.write(cArr13, c12, cArr13.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr14 = dVar2.f2451m;
                                                            n0Var.write(cArr14, c12, cArr14.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC8 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            i11 = o0.NotWriteDefaultValue.f10352a;
                                            if ((i10 & i11) != 0) {
                                                if (cls2 != Byte.TYPE) {
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr15 = dVar2.f2451m;
                                                                    n0Var.write(cArr15, c12, cArr15.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr16 = dVar2.f2451m;
                                                                n0Var.write(cArr16, c12, cArr16.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC9 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr17 = dVar2.f2451m;
                                                                n0Var.write(cArr17, c12, cArr17.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr18 = dVar2.f2451m;
                                                            n0Var.write(cArr18, c12, cArr18.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC10 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if (cls2 != Byte.TYPE) {
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr19 = dVar2.f2451m;
                                                                n0Var.write(cArr19, c12, cArr19.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr110 = dVar2.f2451m;
                                                            n0Var.write(cArr110, c12, cArr110.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC11 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr111 = dVar2.f2451m;
                                                            n0Var.write(cArr111, c12, cArr111.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr112 = dVar2.f2451m;
                                                        n0Var.write(cArr112, c12, cArr112.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC12 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        z12 = dVar2.f2454p;
                                        if (z16) {
                                            if (z12) {
                                                z13 = z12;
                                                if (objValueOf instanceof Map) {
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            n0Var.write(44);
                                            if (n0Var.o(o0.PrettyFormat)) {
                                                xVar.k();
                                            }
                                        } else {
                                            z13 = z12;
                                        }
                                        if (objTrim != objValueOf) {
                                            if (!zL) {
                                                tVar3.c(xVar);
                                            }
                                            xVar.m(objValueOf);
                                            c10 = c12;
                                        } else {
                                            if (!zL) {
                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                if (cls2.isPrimitive()) {
                                                    z14 = zIsAssignableFrom;
                                                    if (!cls2.getName().startsWith("java.")) {
                                                        c11 = 1;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr113 = dVar2.f2451m;
                                                        n0Var.write(cArr113, c12, cArr113.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                } else {
                                                    z14 = zIsAssignableFrom;
                                                }
                                                if (cls2 == Object.class) {
                                                    c11 = 1;
                                                } else {
                                                    c11 = c12;
                                                }
                                                if (!z17) {
                                                }
                                                if (c13 != 0) {
                                                    char[] cArr114 = dVar2.f2451m;
                                                    n0Var.write(cArr114, c12, cArr114.length);
                                                } else {
                                                    tVar3.c(xVar);
                                                }
                                            }
                                            if (zL) {
                                                t1.b bVarC13 = dVar2.c();
                                                if (cls2 == String.class) {
                                                    c10 = 0;
                                                    if (!z13) {
                                                    }
                                                    tVar3.d(xVar, objValueOf);
                                                } else {
                                                    c10 = 0;
                                                    if (!z13) {
                                                    }
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            } else {
                                                c10 = 0;
                                                tVar3.d(xVar, objValueOf);
                                            }
                                        }
                                        if (!z13) {
                                            z16 = true;
                                            break;
                                            break;
                                        } else {
                                            z16 = true;
                                            break;
                                            break;
                                        }
                                    }
                                    i10 = i25;
                                    objTrim = obj4;
                                    e(xVar, str3);
                                    objF = f(xVar, tVar3.f10363g, objTrim, i16);
                                    if (objF == null) {
                                        bVarC = dVar2.c();
                                        if (bVarC == null) {
                                        }
                                        if (cls2 == Boolean.class) {
                                            i15 = o0.WriteNullBooleanAsFalse.f10352a;
                                            int i210 = o0.WriteMapNullValue.f10352a;
                                            int i211 = i15 | i210;
                                            if (!zL) {
                                                if ((i10 & i15) != 0) {
                                                    objValueOf = Boolean.FALSE;
                                                } else if ((n0Var.f10318c & i15) == 0) {
                                                }
                                                if (objValueOf != null) {
                                                    if (!n0Var.f10323i) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr115 = dVar2.f2451m;
                                                                            n0Var.write(cArr115, c12, cArr115.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr116 = dVar2.f2451m;
                                                                        n0Var.write(cArr116, c12, cArr116.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC14 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr117 = dVar2.f2451m;
                                                                        n0Var.write(cArr117, c12, cArr117.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr118 = dVar2.f2451m;
                                                                    n0Var.write(cArr118, c12, cArr118.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC15 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    i11 = o0.NotWriteDefaultValue.f10352a;
                                                    if ((i10 & i11) != 0) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr119 = dVar2.f2451m;
                                                                            n0Var.write(cArr119, c12, cArr119.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1110 = dVar2.f2451m;
                                                                        n0Var.write(cArr1110, c12, cArr1110.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC16 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1111 = dVar2.f2451m;
                                                                        n0Var.write(cArr1111, c12, cArr1111.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1112 = dVar2.f2451m;
                                                                    n0Var.write(cArr1112, c12, cArr1112.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC17 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1113 = dVar2.f2451m;
                                                                        n0Var.write(cArr1113, c12, cArr1113.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1114 = dVar2.f2451m;
                                                                    n0Var.write(cArr1114, c12, cArr1114.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC18 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1115 = dVar2.f2451m;
                                                                    n0Var.write(cArr1115, c12, cArr1115.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1116 = dVar2.f2451m;
                                                                n0Var.write(cArr1116, c12, cArr1116.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC19 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1117 = dVar2.f2451m;
                                                                n0Var.write(cArr1117, c12, cArr1117.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr1118 = dVar2.f2451m;
                                                            n0Var.write(cArr1118, c12, cArr1118.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC110 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if ((i10 & i15) != 0) {
                                                objValueOf = Boolean.FALSE;
                                            } else if ((n0Var.f10318c & i15) == 0) {
                                            }
                                            if (objValueOf != null) {
                                                if (!n0Var.f10323i) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1119 = dVar2.f2451m;
                                                                        n0Var.write(cArr1119, c12, cArr1119.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11110 = dVar2.f2451m;
                                                                    n0Var.write(cArr11110, c12, cArr11110.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC111 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111, c12, cArr11111.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11112 = dVar2.f2451m;
                                                                n0Var.write(cArr11112, c12, cArr11112.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC112 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                i11 = o0.NotWriteDefaultValue.f10352a;
                                                if ((i10 & i11) != 0) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr11113 = dVar2.f2451m;
                                                                        n0Var.write(cArr11113, c12, cArr11113.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11114 = dVar2.f2451m;
                                                                    n0Var.write(cArr11114, c12, cArr11114.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC113 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11115 = dVar2.f2451m;
                                                                    n0Var.write(cArr11115, c12, cArr11115.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11116 = dVar2.f2451m;
                                                                n0Var.write(cArr11116, c12, cArr11116.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC114 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (cls2 != Byte.TYPE) {
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11117 = dVar2.f2451m;
                                                                    n0Var.write(cArr11117, c12, cArr11117.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11118 = dVar2.f2451m;
                                                                n0Var.write(cArr11118, c12, cArr11118.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC115 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11119 = dVar2.f2451m;
                                                                n0Var.write(cArr11119, c12, cArr11119.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr111110 = dVar2.f2451m;
                                                            n0Var.write(cArr111110, c12, cArr111110.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC116 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr111111 = dVar2.f2451m;
                                                            n0Var.write(cArr111111, c12, cArr111111.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr111112 = dVar2.f2451m;
                                                        n0Var.write(cArr111112, c12, cArr111112.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC117 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        if (cls2 == String.class) {
                                            i14 = o0.WriteNullStringAsEmpty.f10352a;
                                            int i212 = o0.WriteMapNullValue.f10352a;
                                            int i213 = i14 | i212;
                                            if (!zL) {
                                                if ((i10 & i14) != 0) {
                                                }
                                                objValueOf = "";
                                                if (objValueOf != null) {
                                                    if (!n0Var.f10323i) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr111113 = dVar2.f2451m;
                                                                            n0Var.write(cArr111113, c12, cArr111113.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111114 = dVar2.f2451m;
                                                                        n0Var.write(cArr111114, c12, cArr111114.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC118 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111115 = dVar2.f2451m;
                                                                        n0Var.write(cArr111115, c12, cArr111115.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr111116 = dVar2.f2451m;
                                                                    n0Var.write(cArr111116, c12, cArr111116.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC119 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    i11 = o0.NotWriteDefaultValue.f10352a;
                                                    if ((i10 & i11) != 0) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr111117 = dVar2.f2451m;
                                                                            n0Var.write(cArr111117, c12, cArr111117.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111118 = dVar2.f2451m;
                                                                        n0Var.write(cArr111118, c12, cArr111118.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC1110 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111119 = dVar2.f2451m;
                                                                        n0Var.write(cArr111119, c12, cArr111119.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111110 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111110, c12, cArr1111110.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC1111 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1111111 = dVar2.f2451m;
                                                                        n0Var.write(cArr1111111, c12, cArr1111111.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111112 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111112, c12, cArr1111112.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC1112 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111113 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111113, c12, cArr1111113.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111114 = dVar2.f2451m;
                                                                n0Var.write(cArr1111114, c12, cArr1111114.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1113 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111115 = dVar2.f2451m;
                                                                n0Var.write(cArr1111115, c12, cArr1111115.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr1111116 = dVar2.f2451m;
                                                            n0Var.write(cArr1111116, c12, cArr1111116.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC1114 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if ((i10 & i14) != 0) {
                                            }
                                            objValueOf = "";
                                            if (objValueOf != null) {
                                                if (!n0Var.f10323i) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1111117 = dVar2.f2451m;
                                                                        n0Var.write(cArr1111117, c12, cArr1111117.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111118 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111118, c12, cArr1111118.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC1115 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111119 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111119, c12, cArr1111119.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111110 = dVar2.f2451m;
                                                                n0Var.write(cArr11111110, c12, cArr11111110.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1116 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                i11 = o0.NotWriteDefaultValue.f10352a;
                                                if ((i10 & i11) != 0) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr11111111 = dVar2.f2451m;
                                                                        n0Var.write(cArr11111111, c12, cArr11111111.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111112 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111112, c12, cArr11111112.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC1117 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111113 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111113, c12, cArr11111113.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111114 = dVar2.f2451m;
                                                                n0Var.write(cArr11111114, c12, cArr11111114.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1118 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (cls2 != Byte.TYPE) {
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111115 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111115, c12, cArr11111115.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111116 = dVar2.f2451m;
                                                                n0Var.write(cArr11111116, c12, cArr11111116.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1119 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111117 = dVar2.f2451m;
                                                                n0Var.write(cArr11111117, c12, cArr11111117.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111118 = dVar2.f2451m;
                                                            n0Var.write(cArr11111118, c12, cArr11111118.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC11110 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111119 = dVar2.f2451m;
                                                            n0Var.write(cArr11111119, c12, cArr11111119.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr111111110 = dVar2.f2451m;
                                                        n0Var.write(cArr111111110, c12, cArr111111110.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC11111 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        if (Number.class.isAssignableFrom(cls2)) {
                                            i13 = o0.WriteNullNumberAsZero.f10352a;
                                            int i37 = o0.WriteMapNullValue.f10352a;
                                            int i38 = i13 | i37;
                                            if (!zL) {
                                                if ((i10 & i13) != 0) {
                                                    objValueOf = Integer.valueOf(c12);
                                                } else if ((n0Var.f10318c & i13) == 0) {
                                                }
                                                if (objValueOf != null) {
                                                    if (!n0Var.f10323i) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr111111111 = dVar2.f2451m;
                                                                            n0Var.write(cArr111111111, c12, cArr111111111.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111112 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111112, c12, cArr111111112.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC11112 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111113 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111113, c12, cArr111111113.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr111111114 = dVar2.f2451m;
                                                                    n0Var.write(cArr111111114, c12, cArr111111114.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC11113 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    i11 = o0.NotWriteDefaultValue.f10352a;
                                                    if ((i10 & i11) != 0) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr111111115 = dVar2.f2451m;
                                                                            n0Var.write(cArr111111115, c12, cArr111111115.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111116 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111116, c12, cArr111111116.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC11114 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111117 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111117, c12, cArr111111117.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr111111118 = dVar2.f2451m;
                                                                    n0Var.write(cArr111111118, c12, cArr111111118.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC11115 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111119 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111119, c12, cArr111111119.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111110 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111110, c12, cArr1111111110.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC11116 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111111 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111111, c12, cArr1111111111.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111111112 = dVar2.f2451m;
                                                                n0Var.write(cArr1111111112, c12, cArr1111111112.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC11117 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111111113 = dVar2.f2451m;
                                                                n0Var.write(cArr1111111113, c12, cArr1111111113.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr1111111114 = dVar2.f2451m;
                                                            n0Var.write(cArr1111111114, c12, cArr1111111114.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC11118 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if ((i10 & i13) != 0) {
                                                objValueOf = Integer.valueOf(c12);
                                            } else if ((n0Var.f10318c & i13) == 0) {
                                            }
                                            if (objValueOf != null) {
                                                if (!n0Var.f10323i) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1111111115 = dVar2.f2451m;
                                                                        n0Var.write(cArr1111111115, c12, cArr1111111115.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111116 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111116, c12, cArr1111111116.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC11119 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111117 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111117, c12, cArr1111111117.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111111118 = dVar2.f2451m;
                                                                n0Var.write(cArr1111111118, c12, cArr1111111118.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC111110 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                i11 = o0.NotWriteDefaultValue.f10352a;
                                                if ((i10 & i11) != 0) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1111111119 = dVar2.f2451m;
                                                                        n0Var.write(cArr1111111119, c12, cArr1111111119.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111111110 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111111110, c12, cArr11111111110.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC111111 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111111111 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111111111, c12, cArr11111111111.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111111112 = dVar2.f2451m;
                                                                n0Var.write(cArr11111111112, c12, cArr11111111112.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC111112 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (cls2 != Byte.TYPE) {
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111111113 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111111113, c12, cArr11111111113.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111111114 = dVar2.f2451m;
                                                                n0Var.write(cArr11111111114, c12, cArr11111111114.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC111113 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111111115 = dVar2.f2451m;
                                                                n0Var.write(cArr11111111115, c12, cArr11111111115.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111111116 = dVar2.f2451m;
                                                            n0Var.write(cArr11111111116, c12, cArr11111111116.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC111114 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111111117 = dVar2.f2451m;
                                                            n0Var.write(cArr11111111117, c12, cArr11111111117.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr11111111118 = dVar2.f2451m;
                                                        n0Var.write(cArr11111111118, c12, cArr11111111118.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC111115 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        if (Collection.class.isAssignableFrom(cls2)) {
                                            i12 = o0.WriteNullListAsEmpty.f10352a;
                                            int i39 = o0.WriteMapNullValue.f10352a;
                                            int i310 = i12 | i39;
                                            if (!zL) {
                                                if ((i10 & i12) != 0) {
                                                    objValueOf = Collections.EMPTY_LIST;
                                                } else if ((n0Var.f10318c & i12) == 0) {
                                                }
                                                if (objValueOf != null) {
                                                    if (!n0Var.f10323i) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr11111111119 = dVar2.f2451m;
                                                                            n0Var.write(cArr11111111119, c12, cArr11111111119.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111111110 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111111110, c12, cArr111111111110.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC111116 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111111111 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111111111, c12, cArr111111111111.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr111111111112 = dVar2.f2451m;
                                                                    n0Var.write(cArr111111111112, c12, cArr111111111112.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC111117 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    i11 = o0.NotWriteDefaultValue.f10352a;
                                                    if ((i10 & i11) != 0) {
                                                        if (cls2 != Byte.TYPE) {
                                                            z12 = dVar2.f2454p;
                                                            if (z16) {
                                                                if (z12) {
                                                                    z13 = z12;
                                                                    if (objValueOf instanceof Map) {
                                                                    }
                                                                } else {
                                                                    z13 = z12;
                                                                }
                                                                n0Var.write(44);
                                                                if (n0Var.o(o0.PrettyFormat)) {
                                                                    xVar.k();
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            if (objTrim != objValueOf) {
                                                                if (!zL) {
                                                                    tVar3.c(xVar);
                                                                }
                                                                xVar.m(objValueOf);
                                                                c10 = c12;
                                                            } else {
                                                                if (!zL) {
                                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                    if (cls2.isPrimitive()) {
                                                                        z14 = zIsAssignableFrom;
                                                                        if (!cls2.getName().startsWith("java.")) {
                                                                            c11 = 1;
                                                                        }
                                                                        if (!z17) {
                                                                        }
                                                                        if (c13 != 0) {
                                                                            char[] cArr111111111113 = dVar2.f2451m;
                                                                            n0Var.write(cArr111111111113, c12, cArr111111111113.length);
                                                                        } else {
                                                                            tVar3.c(xVar);
                                                                        }
                                                                    } else {
                                                                        z14 = zIsAssignableFrom;
                                                                    }
                                                                    if (cls2 == Object.class) {
                                                                        c11 = 1;
                                                                    } else {
                                                                        c11 = c12;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111111114 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111111114, c12, cArr111111111114.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                }
                                                                if (zL) {
                                                                    t1.b bVarC111118 = dVar2.c();
                                                                    if (cls2 == String.class) {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    } else {
                                                                        c10 = 0;
                                                                        if (!z13) {
                                                                        }
                                                                        tVar3.d(xVar, objValueOf);
                                                                    }
                                                                } else {
                                                                    c10 = 0;
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            }
                                                            if (!z13) {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            } else {
                                                                z16 = true;
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111111115 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111111115, c12, cArr111111111115.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr111111111116 = dVar2.f2451m;
                                                                    n0Var.write(cArr111111111116, c12, cArr111111111116.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC111119 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr111111111117 = dVar2.f2451m;
                                                                        n0Var.write(cArr111111111117, c12, cArr111111111117.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr111111111118 = dVar2.f2451m;
                                                                    n0Var.write(cArr111111111118, c12, cArr111111111118.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC1111110 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr111111111119 = dVar2.f2451m;
                                                                    n0Var.write(cArr111111111119, c12, cArr111111111119.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111111111110 = dVar2.f2451m;
                                                                n0Var.write(cArr1111111111110, c12, cArr1111111111110.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1111111 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111111111111 = dVar2.f2451m;
                                                                n0Var.write(cArr1111111111111, c12, cArr1111111111111.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr1111111111112 = dVar2.f2451m;
                                                            n0Var.write(cArr1111111111112, c12, cArr1111111111112.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC1111112 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            if ((i10 & i12) != 0) {
                                                objValueOf = Collections.EMPTY_LIST;
                                            } else if ((n0Var.f10318c & i12) == 0) {
                                            }
                                            if (objValueOf != null) {
                                                if (!n0Var.f10323i) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1111111111113 = dVar2.f2451m;
                                                                        n0Var.write(cArr1111111111113, c12, cArr1111111111113.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111111114 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111111114, c12, cArr1111111111114.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC1111113 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111111115 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111111115, c12, cArr1111111111115.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr1111111111116 = dVar2.f2451m;
                                                                n0Var.write(cArr1111111111116, c12, cArr1111111111116.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1111114 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                i11 = o0.NotWriteDefaultValue.f10352a;
                                                if ((i10 & i11) != 0) {
                                                    if (cls2 != Byte.TYPE) {
                                                        z12 = dVar2.f2454p;
                                                        if (z16) {
                                                            if (z12) {
                                                                z13 = z12;
                                                                if (objValueOf instanceof Map) {
                                                                }
                                                            } else {
                                                                z13 = z12;
                                                            }
                                                            n0Var.write(44);
                                                            if (n0Var.o(o0.PrettyFormat)) {
                                                                xVar.k();
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        if (objTrim != objValueOf) {
                                                            if (!zL) {
                                                                tVar3.c(xVar);
                                                            }
                                                            xVar.m(objValueOf);
                                                            c10 = c12;
                                                        } else {
                                                            if (!zL) {
                                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                if (cls2.isPrimitive()) {
                                                                    z14 = zIsAssignableFrom;
                                                                    if (!cls2.getName().startsWith("java.")) {
                                                                        c11 = 1;
                                                                    }
                                                                    if (!z17) {
                                                                    }
                                                                    if (c13 != 0) {
                                                                        char[] cArr1111111111117 = dVar2.f2451m;
                                                                        n0Var.write(cArr1111111111117, c12, cArr1111111111117.length);
                                                                    } else {
                                                                        tVar3.c(xVar);
                                                                    }
                                                                } else {
                                                                    z14 = zIsAssignableFrom;
                                                                }
                                                                if (cls2 == Object.class) {
                                                                    c11 = 1;
                                                                } else {
                                                                    c11 = c12;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111111118 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111111118, c12, cArr1111111111118.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            }
                                                            if (zL) {
                                                                t1.b bVarC1111115 = dVar2.c();
                                                                if (cls2 == String.class) {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                } else {
                                                                    c10 = 0;
                                                                    if (!z13) {
                                                                    }
                                                                    tVar3.d(xVar, objValueOf);
                                                                }
                                                            } else {
                                                                c10 = 0;
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        }
                                                        if (!z13) {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        } else {
                                                            z16 = true;
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr1111111111119 = dVar2.f2451m;
                                                                    n0Var.write(cArr1111111111119, c12, cArr1111111111119.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111111111110 = dVar2.f2451m;
                                                                n0Var.write(cArr11111111111110, c12, cArr11111111111110.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1111116 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                if (cls2 != Byte.TYPE) {
                                                    z12 = dVar2.f2454p;
                                                    if (z16) {
                                                        if (z12) {
                                                            z13 = z12;
                                                            if (objValueOf instanceof Map) {
                                                            }
                                                        } else {
                                                            z13 = z12;
                                                        }
                                                        n0Var.write(44);
                                                        if (n0Var.o(o0.PrettyFormat)) {
                                                            xVar.k();
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    if (objTrim != objValueOf) {
                                                        if (!zL) {
                                                            tVar3.c(xVar);
                                                        }
                                                        xVar.m(objValueOf);
                                                        c10 = c12;
                                                    } else {
                                                        if (!zL) {
                                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                            if (cls2.isPrimitive()) {
                                                                z14 = zIsAssignableFrom;
                                                                if (!cls2.getName().startsWith("java.")) {
                                                                    c11 = 1;
                                                                }
                                                                if (!z17) {
                                                                }
                                                                if (c13 != 0) {
                                                                    char[] cArr11111111111111 = dVar2.f2451m;
                                                                    n0Var.write(cArr11111111111111, c12, cArr11111111111111.length);
                                                                } else {
                                                                    tVar3.c(xVar);
                                                                }
                                                            } else {
                                                                z14 = zIsAssignableFrom;
                                                            }
                                                            if (cls2 == Object.class) {
                                                                c11 = 1;
                                                            } else {
                                                                c11 = c12;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111111111112 = dVar2.f2451m;
                                                                n0Var.write(cArr11111111111112, c12, cArr11111111111112.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        }
                                                        if (zL) {
                                                            t1.b bVarC1111117 = dVar2.c();
                                                            if (cls2 == String.class) {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            } else {
                                                                c10 = 0;
                                                                if (!z13) {
                                                                }
                                                                tVar3.d(xVar, objValueOf);
                                                            }
                                                        } else {
                                                            c10 = 0;
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    }
                                                    if (!z13) {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    } else {
                                                        z16 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111111111113 = dVar2.f2451m;
                                                                n0Var.write(cArr11111111111113, c12, cArr11111111111113.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111111111114 = dVar2.f2451m;
                                                            n0Var.write(cArr11111111111114, c12, cArr11111111111114.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC1111118 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111111111115 = dVar2.f2451m;
                                                            n0Var.write(cArr11111111111115, c12, cArr11111111111115.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr11111111111116 = dVar2.f2451m;
                                                        n0Var.write(cArr11111111111116, c12, cArr11111111111116.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC1111119 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        if (!zL) {
                                            o0Var = o0.WriteMapNullValue;
                                            if (!n0Var.n(o0Var.f10352a)) {
                                            }
                                        }
                                    } else {
                                        objF = objF;
                                    }
                                    objValueOf = objF;
                                    if (objValueOf != null) {
                                        if (!n0Var.f10323i) {
                                            if (cls2 != Byte.TYPE) {
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr11111111111117 = dVar2.f2451m;
                                                                n0Var.write(cArr11111111111117, c12, cArr11111111111117.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111111111118 = dVar2.f2451m;
                                                            n0Var.write(cArr11111111111118, c12, cArr11111111111118.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC11111110 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr11111111111119 = dVar2.f2451m;
                                                            n0Var.write(cArr11111111111119, c12, cArr11111111111119.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr111111111111110 = dVar2.f2451m;
                                                        n0Var.write(cArr111111111111110, c12, cArr111111111111110.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC11111111 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        i11 = o0.NotWriteDefaultValue.f10352a;
                                        if ((i10 & i11) != 0) {
                                            if (cls2 != Byte.TYPE) {
                                                z12 = dVar2.f2454p;
                                                if (z16) {
                                                    if (z12) {
                                                        z13 = z12;
                                                        if (objValueOf instanceof Map) {
                                                        }
                                                    } else {
                                                        z13 = z12;
                                                    }
                                                    n0Var.write(44);
                                                    if (n0Var.o(o0.PrettyFormat)) {
                                                        xVar.k();
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                if (objTrim != objValueOf) {
                                                    if (!zL) {
                                                        tVar3.c(xVar);
                                                    }
                                                    xVar.m(objValueOf);
                                                    c10 = c12;
                                                } else {
                                                    if (!zL) {
                                                        zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                        if (cls2.isPrimitive()) {
                                                            z14 = zIsAssignableFrom;
                                                            if (!cls2.getName().startsWith("java.")) {
                                                                c11 = 1;
                                                            }
                                                            if (!z17) {
                                                            }
                                                            if (c13 != 0) {
                                                                char[] cArr111111111111111 = dVar2.f2451m;
                                                                n0Var.write(cArr111111111111111, c12, cArr111111111111111.length);
                                                            } else {
                                                                tVar3.c(xVar);
                                                            }
                                                        } else {
                                                            z14 = zIsAssignableFrom;
                                                        }
                                                        if (cls2 == Object.class) {
                                                            c11 = 1;
                                                        } else {
                                                            c11 = c12;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr111111111111112 = dVar2.f2451m;
                                                            n0Var.write(cArr111111111111112, c12, cArr111111111111112.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    }
                                                    if (zL) {
                                                        t1.b bVarC11111112 = dVar2.c();
                                                        if (cls2 == String.class) {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        } else {
                                                            c10 = 0;
                                                            if (!z13) {
                                                            }
                                                            tVar3.d(xVar, objValueOf);
                                                        }
                                                    } else {
                                                        c10 = 0;
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                }
                                                if (!z13) {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                } else {
                                                    z16 = true;
                                                    break;
                                                    break;
                                                }
                                            }
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr111111111111113 = dVar2.f2451m;
                                                            n0Var.write(cArr111111111111113, c12, cArr111111111111113.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr111111111111114 = dVar2.f2451m;
                                                        n0Var.write(cArr111111111111114, c12, cArr111111111111114.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC11111113 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        if (cls2 != Byte.TYPE) {
                                            z12 = dVar2.f2454p;
                                            if (z16) {
                                                if (z12) {
                                                    z13 = z12;
                                                    if (objValueOf instanceof Map) {
                                                    }
                                                } else {
                                                    z13 = z12;
                                                }
                                                n0Var.write(44);
                                                if (n0Var.o(o0.PrettyFormat)) {
                                                    xVar.k();
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            if (objTrim != objValueOf) {
                                                if (!zL) {
                                                    tVar3.c(xVar);
                                                }
                                                xVar.m(objValueOf);
                                                c10 = c12;
                                            } else {
                                                if (!zL) {
                                                    zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                    if (cls2.isPrimitive()) {
                                                        z14 = zIsAssignableFrom;
                                                        if (!cls2.getName().startsWith("java.")) {
                                                            c11 = 1;
                                                        }
                                                        if (!z17) {
                                                        }
                                                        if (c13 != 0) {
                                                            char[] cArr111111111111115 = dVar2.f2451m;
                                                            n0Var.write(cArr111111111111115, c12, cArr111111111111115.length);
                                                        } else {
                                                            tVar3.c(xVar);
                                                        }
                                                    } else {
                                                        z14 = zIsAssignableFrom;
                                                    }
                                                    if (cls2 == Object.class) {
                                                        c11 = 1;
                                                    } else {
                                                        c11 = c12;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr111111111111116 = dVar2.f2451m;
                                                        n0Var.write(cArr111111111111116, c12, cArr111111111111116.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                }
                                                if (zL) {
                                                    t1.b bVarC11111114 = dVar2.c();
                                                    if (cls2 == String.class) {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    } else {
                                                        c10 = 0;
                                                        if (!z13) {
                                                        }
                                                        tVar3.d(xVar, objValueOf);
                                                    }
                                                } else {
                                                    c10 = 0;
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            }
                                            if (!z13) {
                                                z16 = true;
                                                break;
                                                break;
                                            } else {
                                                z16 = true;
                                                break;
                                                break;
                                            }
                                        }
                                        z12 = dVar2.f2454p;
                                        if (z16) {
                                            if (z12) {
                                                z13 = z12;
                                                if (objValueOf instanceof Map) {
                                                }
                                            } else {
                                                z13 = z12;
                                            }
                                            n0Var.write(44);
                                            if (n0Var.o(o0.PrettyFormat)) {
                                                xVar.k();
                                            }
                                        } else {
                                            z13 = z12;
                                        }
                                        if (objTrim != objValueOf) {
                                            if (!zL) {
                                                tVar3.c(xVar);
                                            }
                                            xVar.m(objValueOf);
                                            c10 = c12;
                                        } else {
                                            if (!zL) {
                                                zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                if (cls2.isPrimitive()) {
                                                    z14 = zIsAssignableFrom;
                                                    if (!cls2.getName().startsWith("java.")) {
                                                        c11 = 1;
                                                    }
                                                    if (!z17) {
                                                    }
                                                    if (c13 != 0) {
                                                        char[] cArr111111111111117 = dVar2.f2451m;
                                                        n0Var.write(cArr111111111111117, c12, cArr111111111111117.length);
                                                    } else {
                                                        tVar3.c(xVar);
                                                    }
                                                } else {
                                                    z14 = zIsAssignableFrom;
                                                }
                                                if (cls2 == Object.class) {
                                                    c11 = 1;
                                                } else {
                                                    c11 = c12;
                                                }
                                                if (!z17) {
                                                }
                                                if (c13 != 0) {
                                                    char[] cArr111111111111118 = dVar2.f2451m;
                                                    n0Var.write(cArr111111111111118, c12, cArr111111111111118.length);
                                                } else {
                                                    tVar3.c(xVar);
                                                }
                                            }
                                            if (zL) {
                                                t1.b bVarC11111115 = dVar2.c();
                                                if (cls2 == String.class) {
                                                    c10 = 0;
                                                    if (!z13) {
                                                    }
                                                    tVar3.d(xVar, objValueOf);
                                                } else {
                                                    c10 = 0;
                                                    if (!z13) {
                                                    }
                                                    tVar3.d(xVar, objValueOf);
                                                }
                                            } else {
                                                c10 = 0;
                                                tVar3.d(xVar, objValueOf);
                                            }
                                        }
                                        if (!z13) {
                                            z16 = true;
                                            break;
                                            break;
                                        } else {
                                            z16 = true;
                                            break;
                                            break;
                                        }
                                    }
                                    z12 = dVar2.f2454p;
                                    if (z16) {
                                        if (z12) {
                                            z13 = z12;
                                            if (objValueOf instanceof Map) {
                                            }
                                        } else {
                                            z13 = z12;
                                        }
                                        n0Var.write(44);
                                        if (n0Var.o(o0.PrettyFormat)) {
                                            xVar.k();
                                        }
                                    } else {
                                        z13 = z12;
                                    }
                                    if (objTrim != objValueOf) {
                                        if (!zL) {
                                            tVar3.c(xVar);
                                        }
                                        xVar.m(objValueOf);
                                        c10 = c12;
                                    } else {
                                        if (!zL) {
                                            zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                            if (cls2.isPrimitive()) {
                                                z14 = zIsAssignableFrom;
                                                if (!cls2.getName().startsWith("java.")) {
                                                    c11 = 1;
                                                }
                                                if (!z17) {
                                                }
                                                if (c13 != 0) {
                                                    char[] cArr111111111111119 = dVar2.f2451m;
                                                    n0Var.write(cArr111111111111119, c12, cArr111111111111119.length);
                                                } else {
                                                    tVar3.c(xVar);
                                                }
                                            } else {
                                                z14 = zIsAssignableFrom;
                                            }
                                            if (cls2 == Object.class) {
                                                c11 = 1;
                                            } else {
                                                c11 = c12;
                                            }
                                            if (!z17) {
                                            }
                                            if (c13 != 0) {
                                                char[] cArr1111111111111110 = dVar2.f2451m;
                                                n0Var.write(cArr1111111111111110, c12, cArr1111111111111110.length);
                                            } else {
                                                tVar3.c(xVar);
                                            }
                                        }
                                        if (zL) {
                                            t1.b bVarC11111116 = dVar2.c();
                                            if (cls2 == String.class) {
                                                c10 = 0;
                                                if (!z13) {
                                                }
                                                tVar3.d(xVar, objValueOf);
                                            } else {
                                                c10 = 0;
                                                if (!z13) {
                                                }
                                                tVar3.d(xVar, objValueOf);
                                            }
                                        } else {
                                            c10 = 0;
                                            tVar3.d(xVar, objValueOf);
                                        }
                                    }
                                    if (!z13) {
                                        z16 = true;
                                        break;
                                        break;
                                    } else {
                                        z16 = true;
                                        break;
                                        break;
                                    }
                                }
                                i23 = i24 + 1;
                                obj3 = obj;
                                type2 = type;
                                i16 = i7;
                                c12 = c10;
                                zO = z17;
                                zO2 = z18;
                                i0Var4 = i0Var2;
                            }
                            c10 = c12;
                            i23 = i24 + 1;
                            obj3 = obj;
                            type2 = type;
                            i16 = i7;
                            c12 = c10;
                            zO = z17;
                            zO2 = z18;
                            i0Var4 = i0Var2;
                        } catch (Exception e13) {
                            e = e13;
                            tVar = tVar2;
                            i0Var = i0Var2;
                            str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                            if (obj2 != null) {
                                str = str + ", fieldName : " + obj2;
                            } else if (tVar != null && (dVar = tVar.f10358a) != null) {
                                if (dVar.f2442b != null) {
                                    str = str + ", method : " + dVar.f2442b.getName();
                                } else {
                                    str = str + ", fieldName : " + tVar.f10358a.f2441a;
                                }
                            }
                            if (e.getMessage() != null) {
                                str = str + ", " + e.getMessage();
                            }
                            if (e instanceof InvocationTargetException) {
                                cause = e.getCause();
                            } else {
                                cause = null;
                            }
                            if (cause != null) {
                                e = cause;
                            }
                            throw new s1.d(str, e);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i0Var = i0Var2;
                        xVar.f10378n = i0Var;
                        throw th;
                    }
                } catch (Exception e14) {
                    e = e14;
                    i0Var2 = i0Var4;
                    tVar = tVar2;
                    i0Var = i0Var2;
                    str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                    if (obj2 != null) {
                        str = str + ", fieldName : " + obj2;
                    } else if (tVar != null) {
                        if (dVar.f2442b != null) {
                            str = str + ", method : " + dVar.f2442b.getName();
                        } else {
                            str = str + ", fieldName : " + tVar.f10358a.f2441a;
                        }
                    }
                    if (e.getMessage() != null) {
                        str = str + ", " + e.getMessage();
                    }
                    if (e instanceof InvocationTargetException) {
                        cause = e.getCause();
                    } else {
                        cause = null;
                    }
                    if (cause != null) {
                        e = cause;
                    }
                    throw new s1.d(str, e);
                } catch (Throwable th4) {
                    th = th4;
                    i0Var2 = i0Var4;
                }
            } catch (Exception e15) {
                e = e15;
                i0Var = i0Var4;
            }
        }
        i0Var2 = i0Var4;
        try {
            n(xVar, z16 ? ',' : c12);
            if (tVarArr.length > 0 && n0Var.o(o0.PrettyFormat)) {
                xVar.f10375k--;
                xVar.k();
            }
            if (!z10) {
                n0Var.write(i19);
            }
            xVar.f10378n = i0Var2;
        } catch (Exception e16) {
            e = e16;
            i0Var = i0Var2;
            tVar = tVar2;
            str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
            if (obj2 != null) {
                str = str + ", fieldName : " + obj2;
            } else if (tVar != null) {
                if (dVar.f2442b != null) {
                    str = str + ", method : " + dVar.f2442b.getName();
                } else {
                    str = str + ", fieldName : " + tVar.f10358a.f2441a;
                }
            }
            if (e.getMessage() != null) {
                str = str + ", " + e.getMessage();
            }
            if (e instanceof InvocationTargetException) {
                cause = e.getCause();
            } else {
                cause = null;
            }
            if (cause != null) {
                e = cause;
            }
            throw new s1.d(str, e);
        }
    }

    public final void n(x xVar, char c5) {
        ArrayList arrayList = xVar.f10307b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        ArrayList arrayList2 = this.f10307b;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public final void o(x xVar, char c5) {
        ArrayList arrayList = xVar.f10306a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        ArrayList arrayList2 = this.f10306a;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public final void p(x xVar, String str, Object obj) {
        if (str == null) {
            str = xVar.f10374i.f10297c;
        }
        xVar.j.F(str);
        String name = (String) this.f10382k.f10283c;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (b2.q.V(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        xVar.n(name);
    }
}
