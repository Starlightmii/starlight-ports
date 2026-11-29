package com.oplus.systemui.plugins.seedling.data.config;

import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.utrace.lib.NodeIDKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {
    public n a;
    public HashSet b;
    public Map e;
    public volatile long f;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final InterfaceC0206ge g = kotlin.a.b(new com.oplus.systemui.livealert.classic.common.a(26));
    public final OCDHandler d = new OCDHandler("RusDataManager");

    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:75:0x015c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0172  */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r40v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r48v0, types: [com.oplus.systemui.plugins.seedling.data.config.f] */
    /* JADX WARN: Type inference failed for: r7v11, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.ArrayList] */
    public final void a(HashSet hashSet, f fVar) {
        List<String> groupValues;
        String str;
        List<String> groupValues2;
        String str2;
        List<String> groupValues3;
        String str3;
        List<String> groupValues4;
        String str4;
        int i;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        List<String> groupValues5;
        String str10;
        List<String> groupValues6;
        String str11;
        List<String> groupValues7;
        String str12;
        List<String> groupValues8;
        String str13;
        List<String> groupValues9;
        Collection collectionO0;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long j;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ?? arrayList;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        long j2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.b = hashSet;
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        copyOnWriteArrayList.clear();
        HashSet<String> hashSet2 = this.b;
        if (hashSet2 != null) {
            for (String str14 : hashSet2) {
                String str15 = "";
                Long longOrNull = null;
                numValueOf = null;
                numValueOf = null;
                Integer numValueOf = null;
                longOrNull = null;
                longOrNull = null;
                if (StringsKt.p(str14, "bubbleConfig")) {
                    Regex regex = new Regex("capsuleDuration=(\\d+)");
                    Regex regex2 = new Regex("hintDuration=(\\d+)");
                    Regex regex3 = new Regex("thermalRule=((\\d+:\\d+)(;(\\d+:\\d+))*)");
                    Regex regex4 = new Regex("modeRule=((\\d+:\\d+)(;(\\d+:\\d+))*)");
                    MatchResult matchResultFind$default = Regex.find$default(regex, str14, 0, 2, null);
                    MatchResult matchResultFind$default2 = Regex.find$default(regex2, str14, 0, 2, null);
                    MatchResult matchResultFind$default3 = Regex.find$default(regex3, str14, 0, 2, null);
                    MatchResult matchResultFind$default4 = Regex.find$default(regex4, str14, 0, 2, null);
                    Long longOrNull2 = (matchResultFind$default == null || (groupValues4 = matchResultFind$default.getGroupValues()) == null || (str4 = groupValues4.get(1)) == null) ? null : StringsKt.toLongOrNull(str4);
                    if (matchResultFind$default2 != null && (groupValues3 = matchResultFind$default2.getGroupValues()) != null && (str3 = groupValues3.get(1)) != null) {
                        longOrNull = StringsKt.toLongOrNull(str3);
                    }
                    linkedHashMap.put("bubbleConfig", new a(longOrNull2 != null ? longOrNull2.longValue() : 600000L, longOrNull != null ? longOrNull.longValue() : 180000L, (matchResultFind$default3 == null || (groupValues2 = matchResultFind$default3.getGroupValues()) == null || (str2 = groupValues2.get(1)) == null) ? "" : str2, (matchResultFind$default4 == null || (groupValues = matchResultFind$default4.getGroupValues()) == null || (str = groupValues.get(1)) == null) ? "" : str));
                } else if (StringsKt.p(str14, "liveAlertConfig")) {
                    Regex regex5 = new Regex("defaultStyle=(\\S+),");
                    Regex regex6 = new Regex("defaultScore=((\\d+:\\d+)(;(\\d+:\\d+))*)");
                    Regex regex7 = new Regex("defaultLevel=((\\d+:\\d+)(;(\\d+:\\d+))*)");
                    Regex regex8 = new Regex("disableSeedling=(\\S+)");
                    Regex regex9 = new Regex("ignorePromotedPermission=(\\S+),");
                    MatchResult matchResultFind$default5 = Regex.find$default(regex5, str14, 0, 2, null);
                    MatchResult matchResultFind$default6 = Regex.find$default(regex6, str14, 0, 2, null);
                    MatchResult matchResultFind$default7 = Regex.find$default(regex7, str14, 0, 2, null);
                    MatchResult matchResultFind$default8 = Regex.find$default(regex8, str14, 0, 2, null);
                    MatchResult matchResultFind$default9 = Regex.find$default(regex9, str14, 0, 2, null);
                    if (matchResultFind$default5 == null || (groupValues9 = matchResultFind$default5.getGroupValues()) == null) {
                        i = 1;
                    } else {
                        i = 1;
                        String str16 = groupValues9.get(1);
                        if (str16 != null) {
                            str5 = str16;
                        }
                        if (matchResultFind$default6 != null || (groupValues8 = matchResultFind$default6.getGroupValues()) == null || (str13 = groupValues8.get(i)) == null) {
                            str6 = "";
                        } else {
                            str6 = str13;
                        }
                        if (matchResultFind$default7 != null || (groupValues7 = matchResultFind$default7.getGroupValues()) == null || (str12 = groupValues7.get(i)) == null) {
                            str7 = "";
                        } else {
                            str7 = str12;
                        }
                        if (matchResultFind$default8 != null || (groupValues6 = matchResultFind$default8.getGroupValues()) == null || (str11 = groupValues6.get(i)) == null) {
                            str8 = "";
                        } else {
                            str8 = str11;
                        }
                        if (matchResultFind$default9 != null || (groupValues5 = matchResultFind$default9.getGroupValues()) == null || (str10 = groupValues5.get(i)) == null) {
                            str9 = "";
                        } else {
                            str9 = str10;
                        }
                        linkedHashMap.put("liveAlertConfig", new d(str5, str6, str7, str8, str9));
                    }
                    str5 = "";
                    if (matchResultFind$default6 != null) {
                        str6 = "";
                    } else {
                        str6 = "";
                    }
                    if (matchResultFind$default7 != null) {
                        str7 = "";
                    } else {
                        str7 = "";
                    }
                    if (matchResultFind$default8 != null) {
                        str8 = "";
                    } else {
                        str8 = "";
                    }
                    if (matchResultFind$default9 != null) {
                        str9 = "";
                    } else {
                        str9 = "";
                    }
                    linkedHashMap.put("liveAlertConfig", new d(str5, str6, str7, str8, str9));
                } else {
                    List<String> listSplit = new Regex(",").split(StringsKt.B(StringsKt.B(StringsKt.B(str14, "[", ""), "]", ""), " ", ""), 0);
                    if (listSplit.isEmpty()) {
                        collectionO0 = EmptyList.b;
                        break;
                    }
                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                collectionO0 = L6.o0(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        } else {
                            collectionO0 = EmptyList.b;
                            break;
                        }
                    }
                    String[] strArr = (String[]) collectionO0.toArray(new String[0]);
                    String str17 = (strArr.length <= 0 || Intrinsics.areEqual(strArr[0], "null")) ? NodeIDKt.DEFAULT_SPAN_NAME : strArr[0];
                    if (strArr.length <= 1 || Intrinsics.areEqual(strArr[1], "null")) {
                        i2 = 0;
                    } else {
                        try {
                            i33 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[1]).toString());
                        } catch (NumberFormatException unused) {
                            i33 = 0;
                        }
                        i2 = i33;
                    }
                    if (strArr.length <= 2 || Intrinsics.areEqual(strArr[2], "null")) {
                        i3 = 1;
                    } else {
                        try {
                            i32 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[2]).toString());
                        } catch (NumberFormatException unused2) {
                            i32 = 1;
                        }
                        i3 = i32;
                    }
                    if (strArr.length <= 3 || Intrinsics.areEqual(strArr[3], "null")) {
                        i4 = 0;
                    } else {
                        try {
                            i31 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[3]).toString());
                        } catch (NumberFormatException unused3) {
                            i31 = 0;
                        }
                        i4 = i31;
                    }
                    if (strArr.length > 4 && !Intrinsics.areEqual(strArr[4], "null")) {
                        str15 = strArr[4];
                    }
                    String str18 = str15;
                    int i34 = 5;
                    if (strArr.length <= 5 || Intrinsics.areEqual(strArr[5], "null")) {
                        i5 = -1;
                    } else {
                        try {
                            i30 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[5]).toString());
                        } catch (NumberFormatException unused4) {
                            i30 = -1;
                        }
                        i5 = i30;
                    }
                    if (strArr.length <= 6 || Intrinsics.areEqual(strArr[6], "null")) {
                        i6 = 0;
                    } else {
                        try {
                            i29 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[6]).toString());
                        } catch (NumberFormatException unused5) {
                            i29 = 0;
                        }
                        i6 = i29;
                    }
                    if (strArr.length > 7 && !Intrinsics.areEqual(strArr[7], "null")) {
                        try {
                            i34 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[7]).toString());
                        } catch (NumberFormatException unused6) {
                        }
                    }
                    int i35 = i34;
                    if (strArr.length <= 8 || Intrinsics.areEqual(strArr[8], "null")) {
                        i7 = 0;
                    } else {
                        try {
                            i28 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[8]).toString());
                        } catch (NumberFormatException unused7) {
                            i28 = 0;
                        }
                        i7 = i28;
                    }
                    if (strArr.length <= 9 || Intrinsics.areEqual(strArr[9], "null")) {
                        i8 = 0;
                    } else {
                        try {
                            i27 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[9]).toString());
                        } catch (NumberFormatException unused8) {
                            i27 = 0;
                        }
                        i8 = i27;
                    }
                    long j3 = -1;
                    if (strArr.length <= 10 || Intrinsics.areEqual(strArr[10], "null")) {
                        j = -1;
                    } else {
                        try {
                            j2 = Long.parseLong(StringsKt__StringsKt.trim((CharSequence) strArr[10]).toString());
                            if (j2 <= 0 || j2 > 600000) {
                                j2 = -1;
                            }
                        } catch (NumberFormatException unused9) {
                        }
                        j = j2;
                    }
                    if (strArr.length <= 11 || Intrinsics.areEqual(strArr[11], "null")) {
                        i9 = 0;
                    } else {
                        try {
                            i26 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[11]).toString());
                        } catch (NumberFormatException unused10) {
                            i26 = 0;
                        }
                        i9 = i26;
                    }
                    if (strArr.length <= 12 || Intrinsics.areEqual(strArr[12], "null")) {
                        i10 = 1;
                    } else {
                        try {
                            i25 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[12]).toString());
                        } catch (NumberFormatException unused11) {
                            i25 = 1;
                        }
                        i10 = i25;
                    }
                    String string = "NONE";
                    if (strArr.length > 13 && !Intrinsics.areEqual(strArr[13], "null")) {
                        try {
                            string = StringsKt__StringsKt.trim((CharSequence) strArr[13]).toString().toString();
                        } catch (NumberFormatException unused12) {
                        }
                    }
                    String str19 = string;
                    int i36 = 14;
                    if (strArr.length <= 14 || Intrinsics.areEqual(strArr[14], "null")) {
                        i11 = 0;
                    } else {
                        try {
                            i24 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[14]).toString());
                        } catch (NumberFormatException unused13) {
                            i24 = 0;
                        }
                        i11 = i24;
                    }
                    float f = -1.0f;
                    if (strArr.length > 15 && !Intrinsics.areEqual(strArr[15], "null")) {
                        try {
                            f = Float.parseFloat(StringsKt__StringsKt.trim((CharSequence) strArr[15]).toString());
                        } catch (NumberFormatException unused14) {
                        }
                    }
                    float f2 = f;
                    if (strArr.length <= 16 || Intrinsics.areEqual(strArr[16], "null")) {
                        i12 = -1;
                    } else {
                        try {
                            i23 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[16]).toString());
                        } catch (NumberFormatException unused15) {
                            i23 = -1;
                        }
                        i12 = i23;
                    }
                    if (strArr.length <= 17 || Intrinsics.areEqual(strArr[17], "null")) {
                        i13 = 0;
                    } else {
                        try {
                            i22 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[17]).toString());
                        } catch (NumberFormatException unused16) {
                            i22 = 0;
                        }
                        i13 = i22;
                    }
                    if (strArr.length <= 18 || Intrinsics.areEqual(strArr[18], "null")) {
                        i14 = 0;
                    } else {
                        try {
                            i21 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[18]).toString());
                        } catch (NumberFormatException unused17) {
                            i21 = 0;
                        }
                        i14 = i21;
                    }
                    if (strArr.length > 19 && !Intrinsics.areEqual(strArr[19], "null")) {
                        try {
                            Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[19]).toString());
                        } catch (NumberFormatException unused18) {
                        }
                    }
                    if (strArr.length <= 20 || Intrinsics.areEqual(strArr[20], "null")) {
                        i15 = i4;
                    } else {
                        try {
                            i20 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[20]).toString());
                        } catch (NumberFormatException unused19) {
                            i20 = i4;
                        }
                        i15 = i20;
                    }
                    if (strArr.length <= 21 || Intrinsics.areEqual(strArr[21], "null")) {
                        i16 = 0;
                    } else {
                        try {
                            i19 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[21]).toString());
                        } catch (NumberFormatException unused20) {
                            i19 = 0;
                        }
                        i16 = i19;
                    }
                    if (strArr.length <= 22 || Intrinsics.areEqual(strArr[22], "null")) {
                        i17 = 0;
                    } else {
                        try {
                            i18 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[22]).toString());
                        } catch (NumberFormatException unused21) {
                            i18 = 0;
                        }
                        i17 = i18;
                    }
                    if (strArr.length <= 23 || Intrinsics.areEqual(strArr[23], "null")) {
                        arrayList = EmptyList.b;
                    } else {
                        List<String> listSplit2 = new Regex(";").split(StringsKt__StringsKt.trim((CharSequence) strArr[23]).toString(), 0);
                        arrayList = new ArrayList();
                        for (Object obj : listSplit2) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    ?? r40 = arrayList;
                    if (strArr.length > 24 && !Intrinsics.areEqual(strArr[24], "null")) {
                        try {
                            i36 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[24]).toString());
                        } catch (NumberFormatException unused22) {
                        }
                    }
                    int i37 = i36;
                    if (strArr.length > 25 && !Intrinsics.areEqual(strArr[25], "null")) {
                        try {
                            numValueOf = Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strArr[25]).toString()));
                        } catch (NumberFormatException unused23) {
                        }
                    }
                    Integer num = numValueOf;
                    if (strArr.length > 26 && !Intrinsics.areEqual(strArr[26], "null")) {
                        try {
                            long j4 = Long.parseLong(StringsKt__StringsKt.trim((CharSequence) strArr[26]).toString());
                            if (j4 > 0 && j4 < j) {
                                j3 = j4;
                            }
                        } catch (NumberFormatException unused24) {
                        }
                    }
                    copyOnWriteArrayList.add(new e(str17, i2, i3, i4, str18, i5, i6, i35, i13, i7, i8, j, j3, i9, i10, str19, i11, f2, i12, i14, r40, i37, i15, i16, i17, num));
                }
            }
            if (linkedHashMap.isEmpty() || fVar == 0) {
                return;
            }
            fVar.invoke(linkedHashMap);
        }
    }

    public final void b(Map map) {
        this.e = map;
        o.d("EntryData", "RusDataManager", "update tagValueMap: " + map, null, 8);
    }

    public final boolean c(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        HashSet hashSetE = h.e(str, new f(this, 2));
        this.b = hashSetE;
        if (hashSetE == null) {
            return false;
        }
        a(hashSetE, null);
        o.d("EntryData", "RusDataManager", " callback by broadcast updateRusData", null, 8);
        return true;
    }
}
