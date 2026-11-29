package k9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import androidx.cardview.widget.CardView;
import androidx.customview.widget.c;
import androidx.emoji2.text.v;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.R$string;
import androidx.preference.o;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.dagger.internal.b;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.google.gson.internal.i;
import com.heytap.msp.okipc.client.Converter;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.base.util.ToLongFunction;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.core.ratelimit.QuotaType;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import i4.l;
import io.protostuff.k;
import io.protostuff.runtime.s0;
import java.io.EOFException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.Provider;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import javax.crypto.Mac;
import kotlin.jvm.internal.j;
import kotlin.reflect.w;
import l7.m;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okhttp3.x;
import okio.Buffer;
import r8.e;
import v8.d;
import w1.f;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c, o, i, ToLongFunction, s0, m, zb.a, Converter, b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f10749b;
    public static a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10750a;

    public /* synthetic */ a(int i9) {
        this.f10750a = i9;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    public static final String c(byte[] bArr, int i9, byte[][] bArr2) {
        int i10;
        boolean z10;
        int i11;
        int i12;
        int i13 = -1;
        byte[] bArr3 = PublicSuffixDatabase.f12186e;
        int length = bArr.length;
        int i14 = 0;
        while (i14 < length) {
            int i15 = (i14 + length) / 2;
            while (i15 > i13 && bArr[i15] != 10) {
                i15 += i13;
            }
            int i16 = i15 + 1;
            int i17 = 1;
            while (true) {
                i10 = i16 + i17;
                if (bArr[i10] == 10) {
                    break;
                }
                i17++;
            }
            int i18 = i10 - i16;
            int i19 = i9;
            boolean z11 = false;
            int i20 = 0;
            int i21 = 0;
            while (true) {
                if (z11) {
                    i11 = 46;
                    z10 = false;
                } else {
                    byte b4 = bArr2[i19][i20];
                    byte[] bArr4 = cg.b.f2947a;
                    int i22 = b4 & 255;
                    z10 = z11;
                    i11 = i22;
                }
                byte b6 = bArr[i16 + i21];
                byte[] bArr5 = cg.b.f2947a;
                i12 = i11 - (b6 & 255);
                if (i12 != 0) {
                    break;
                }
                i21++;
                i20++;
                if (i21 == i18) {
                    break;
                }
                if (bArr2[i19].length != i20) {
                    z11 = z10;
                } else {
                    if (i19 == bArr2.length - 1) {
                        break;
                    }
                    i19++;
                    z11 = true;
                    i20 = -1;
                }
            }
            if (i12 >= 0) {
                if (i12 <= 0) {
                    int i23 = i18 - i21;
                    int length2 = bArr2[i19].length - i20;
                    int length3 = bArr2.length;
                    for (int i24 = i19 + 1; i24 < length3; i24++) {
                        length2 += bArr2[i24].length;
                    }
                    if (length2 < i23) {
                        length = i15;
                    } else if (length2 <= i23) {
                        Charset UTF_8 = StandardCharsets.UTF_8;
                        j.f(UTF_8, "UTF_8");
                        return new String(bArr, i16, i18, UTF_8);
                    }
                }
                i14 = i10 + 1;
            } else {
                length = i15;
            }
            i13 = -1;
        }
        return null;
    }

    public static final okhttp3.i d(a aVar, String str) {
        okhttp3.i iVar = new okhttp3.i(str);
        okhttp3.i.d.put(str, iVar);
        return iVar;
    }

    public static final String f(String str) {
        if (str == null || str.length() == 0) {
            return "(empty)";
        }
        if (str.length() <= 8) {
            return str;
        }
        String strSubstring = str.substring(str.length() - 8);
        j.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        return "***".concat(strSubstring);
    }

    public static String g(String str, int i9, int i10, String str2, boolean z10, boolean z11, boolean z12, boolean z13, int i11) throws EOFException {
        int i12 = (i11 & 1) != 0 ? 0 : i9;
        int length = (i11 & 2) != 0 ? str.length() : i10;
        boolean z14 = (i11 & 8) != 0 ? false : z10;
        boolean z15 = (i11 & 16) != 0 ? false : z11;
        boolean z16 = (i11 & 32) != 0 ? false : z12;
        boolean z17 = (i11 & 64) == 0 ? z13 : false;
        j.g(str, "<this>");
        int iCharCount = i12;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i13 = 32;
            int i14 = 128;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z17) || kotlin.text.o.Z(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z14 || (z15 && !n(iCharCount, length, str)))) || (iCodePointAt == 43 && z16)))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i12, iCharCount);
                Buffer buffer2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z14 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z16) {
                            buffer.writeUtf8(z14 ? "+" : "%2B");
                        } else if (iCodePointAt2 < i13 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i14 && !z17) || kotlin.text.o.Z(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z14 || (z15 && !n(iCharCount, length, str)))))) {
                            if (buffer2 == null) {
                                buffer2 = new Buffer();
                            }
                            buffer2.writeUtf8CodePoint(iCodePointAt2);
                            while (!buffer2.exhausted()) {
                                byte b4 = buffer2.readByte();
                                buffer.writeByte(37);
                                char[] cArr = x.f12251k;
                                buffer.writeByte((int) cArr[((b4 & 255) >> 4) & 15]);
                                buffer.writeByte((int) cArr[b4 & 15]);
                            }
                        } else {
                            buffer.writeUtf8CodePoint(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i13 = 32;
                    i14 = 128;
                }
                return buffer.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i12, length);
        j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String h() {
        boolean zContainsKey;
        e.d();
        if (e.f12788l.size() > 10000) {
            return "queue_full";
        }
        ea.b bVar = x8.b.f13588h;
        if (bVar == null) {
            return null;
        }
        if (q8.a.c == ChannelMode.STANDALONE) {
            zContainsKey = false;
        } else {
            String strO = ea.b.o();
            if (!strO.equals(bVar.f8726g)) {
                bVar.l(strO);
            }
            zContainsKey = bVar.d.containsKey(ea.b.a(strO, "__GLOBAL__", QuotaType.INGEST));
        }
        if (zContainsKey) {
            return "quota_global_exceeded";
        }
        return null;
    }

    public static com.coui.animatekit.core.handler.c j(com.coui.animatekit.core.handler.a aVar) {
        if (Looper.myLooper() == null) {
            return (com.coui.animatekit.core.handler.c) com.coui.animatekit.core.handler.c.f3166g.getValue();
        }
        ThreadLocal threadLocal = com.coui.animatekit.core.handler.c.f3165f;
        com.coui.animatekit.core.handler.c cVar = (com.coui.animatekit.core.handler.c) threadLocal.get();
        if (cVar != null) {
            return cVar;
        }
        if (aVar == null) {
            aVar = new nd.b(3, false);
        }
        com.coui.animatekit.core.handler.c cVar2 = new com.coui.animatekit.core.handler.c(aVar);
        threadLocal.set(cVar2);
        return cVar2;
    }

    public static a k() {
        if (f10749b == null) {
            synchronized (a.class) {
                try {
                    if (f10749b == null) {
                        f10749b = new a(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10749b;
    }

    public static boolean m(f0.b bVar, Editable editable, int i9, int i10, boolean z10) {
        int iMin;
        if (editable == null || i9 < 0 || i10 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z10) {
            int iMax = Math.max(i9, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                loop0: while (true) {
                    boolean z11 = false;
                    while (true) {
                        if (iMax == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart < 0) {
                            if (!z11) {
                                selectionStart = 0;
                                break loop0;
                            }
                            break loop0;
                        }
                        char cCharAt = editable.charAt(selectionStart);
                        if (z11) {
                            if (Character.isHighSurrogate(cCharAt)) {
                                iMax--;
                            }
                        } else if (!Character.isSurrogate(cCharAt)) {
                            iMax--;
                        } else if (!Character.isHighSurrogate(cCharAt)) {
                            z11 = true;
                        }
                        selectionStart = -1;
                        break loop0;
                    }
                }
            }
            selectionStart = -1;
            break loop0;
            int iMax2 = Math.max(i10, 0);
            iMin = editable.length();
            if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                loop2: while (true) {
                    boolean z12 = false;
                    while (true) {
                        if (iMax2 != 0) {
                            if (selectionEnd >= iMin) {
                                if (!z12) {
                                    break loop2;
                                }
                                break loop2;
                            }
                            char cCharAt2 = editable.charAt(selectionEnd);
                            if (z12) {
                                if (Character.isLowSurrogate(cCharAt2)) {
                                    iMax2--;
                                    selectionEnd++;
                                }
                            } else if (!Character.isSurrogate(cCharAt2)) {
                                iMax2--;
                                selectionEnd++;
                            } else if (!Character.isLowSurrogate(cCharAt2)) {
                                selectionEnd++;
                                z12 = true;
                            }
                            iMin = -1;
                            break loop2;
                        }
                        iMin = selectionEnd;
                        break loop2;
                    }
                }
            }
            iMin = -1;
            break loop2;
            if (selectionStart == -1 || iMin == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i9, 0);
            iMin = Math.min(selectionEnd + i10, editable.length());
        }
        v[] vVarArr = (v[]) editable.getSpans(selectionStart, iMin, v.class);
        if (vVarArr == null || vVarArr.length <= 0) {
            return false;
        }
        for (v vVar : vVarArr) {
            int spanStart = editable.getSpanStart(vVar);
            int spanEnd = editable.getSpanEnd(vVar);
            selectionStart = Math.min(spanStart, selectionStart);
            iMin = Math.max(spanEnd, iMin);
        }
        int iMax3 = Math.max(selectionStart, 0);
        int iMin2 = Math.min(iMin, editable.length());
        bVar.beginBatchEdit();
        editable.delete(iMax3, iMin2);
        bVar.endBatchEdit();
        return true;
    }

    public static boolean n(int i9, int i10, String str) {
        int i11 = i9 + 2;
        return i11 < i10 && str.charAt(i9) == '%' && cg.b.s(str.charAt(i9 + 1)) != -1 && cg.b.s(str.charAt(i11)) != -1;
    }

    public static String o(String str, int i9, int i10, boolean z10, int i11) {
        int i12;
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        j.g(str, "<this>");
        int iCharCount = i9;
        while (iCharCount < i10) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i9, iCharCount);
                while (iCharCount < i10) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i12 = iCharCount + 2) < i10) {
                        int iS = cg.b.s(str.charAt(iCharCount + 1));
                        int iS2 = cg.b.s(str.charAt(i12));
                        if (iS == -1 || iS2 == -1) {
                            buffer.writeUtf8CodePoint(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            buffer.writeByte((iS << 4) + iS2);
                            iCharCount = Character.charCount(iCodePointAt) + i12;
                        }
                    } else if (iCodePointAt == 43 && z10) {
                        buffer.writeByte(32);
                        iCharCount++;
                    } else {
                        buffer.writeUtf8CodePoint(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return buffer.readUtf8();
            }
            iCharCount++;
        }
        String strSubstring = str.substring(i9, i10);
        j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static void p(List list, r9.a aVar) {
        TrackType trackType;
        if (list == null || list.isEmpty()) {
            d.e("DirectTrackProcessor", "processEvents: empty events");
            if (aVar != null) {
                aVar.a(null, null);
                return;
            }
            return;
        }
        d.e("DirectTrackProcessor", "processEvents: size=" + list.size());
        if (!list.isEmpty() && !t8.a.a()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OTrackEvent oTrackEvent = (OTrackEvent) it.next();
                if (oTrackEvent != null && (trackType = oTrackEvent.source_sdk) != null) {
                    if (trackType == TrackType.OBUS) {
                        t8.a.f(oTrackEvent.app_id);
                        break;
                    } else if (trackType == TrackType.DCS) {
                        t8.a.e(null, oTrackEvent.app_id);
                        if (t8.a.a()) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        aa.a.b(list, null, true, aVar);
    }

    public static ArrayList u(String str) {
        j.g(str, "<this>");
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        while (i9 <= str.length()) {
            int iE0 = kotlin.text.o.e0(str, '&', i9, false, 4);
            if (iE0 == -1) {
                iE0 = str.length();
            }
            int iE1 = kotlin.text.o.e0(str, '=', i9, false, 4);
            if (iE1 == -1 || iE1 > iE0) {
                String strSubstring = str.substring(i9, iE0);
                j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i9, iE1);
                j.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iE1 + 1, iE0);
                j.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(strSubstring3);
            }
            i9 = iE0 + 1;
        }
        return arrayList;
    }

    @Override // io.protostuff.runtime.s0
    public void a(Object obj, Object obj2) {
        if (k.class == obj2.getClass()) {
            ((k) obj2).f10001b = obj;
        } else {
            ((Collection) obj2).add(obj);
        }
    }

    @Override // com.oplus.drs.base.util.ToLongFunction
    public long applyAsLong(Object obj) {
        int iIntValue;
        ChannelMode channelMode = q8.a.c;
        b9.e eVar = x8.b.c;
        MinCommonConfig minCommonConfig = eVar != null ? eVar.f2627g : null;
        if (minCommonConfig == null || (channelMode != ChannelMode.DRS ? (iIntValue = minCommonConfig.getDefaultObusUploadPeriodMinutes().intValue()) <= 0 : (iIntValue = minCommonConfig.getDrsUploadPeriodMinutes().intValue()) <= 0)) {
            return channelMode == ChannelMode.DRS ? 7200000L : 900000L;
        }
        return ((long) iIntValue) * 60000;
    }

    @Override // l7.m
    public Object b(String str, Provider provider) {
        return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
    }

    @Override // com.heytap.msp.okipc.client.Converter
    public Object convert(Object obj) {
        switch (this.f10750a) {
            case 26:
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    return null;
                }
                return new String(bArr, StandardCharsets.UTF_8);
            default:
                byte[] bArr2 = (byte[]) obj;
                if (bArr2 == null) {
                    return null;
                }
                return new String(bArr2, StandardCharsets.UTF_8);
        }
    }

    @Override // androidx.preference.o
    public CharSequence e(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        if (!TextUtils.isEmpty(listPreference.H())) {
            return listPreference.H();
        }
        return listPreference.f1886a.getString(R$string.not_set);
    }

    @Override // zb.a
    public boolean filter(Thread t4, Throwable e3) {
        j.g(t4, "t");
        j.g(e3, "e");
        for (String ownPkg : kb.a.f10790a) {
            j.f(ownPkg, "ownPkg");
            if (kotlin.text.o.a0("", ownPkg)) {
                return true;
            }
        }
        return false;
    }

    @Override // lf.a
    public Object get() {
        f fVar = new f();
        HashMap map = new HashMap();
        Priority priority = Priority.DEFAULT;
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(priority, new u3.b(30000L, 86400000L, setEmptySet));
        Priority priority2 = Priority.HIGHEST;
        Set setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(priority2, new u3.b(1000L, 86400000L, setEmptySet2));
        Priority priority3 = Priority.VERY_LOW;
        if (Collections.emptySet() == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(SchedulerConfig$Flag.NETWORK_UNMETERED, SchedulerConfig$Flag.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(priority3, new u3.b(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < Priority.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new u3.a(fVar, map);
    }

    @Override // zb.a
    public String getModuleVersion() {
        String strW = hg.c.w(a8.e.s());
        j.f(strW, "getVersionName(cxt)");
        return strW;
    }

    public synchronized okhttp3.i i(String javaName) {
        okhttp3.i iVar;
        String strConcat;
        try {
            j.g(javaName, "javaName");
            LinkedHashMap linkedHashMap = okhttp3.i.d;
            iVar = (okhttp3.i) linkedHashMap.get(javaName);
            if (iVar == null) {
                if (kotlin.text.v.U(javaName, "TLS_", false)) {
                    String strSubstring = javaName.substring(4);
                    j.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                    strConcat = "SSL_".concat(strSubstring);
                } else if (kotlin.text.v.U(javaName, "SSL_", false)) {
                    String strSubstring2 = javaName.substring(4);
                    j.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    strConcat = "TLS_".concat(strSubstring2);
                } else {
                    strConcat = javaName;
                }
                iVar = (okhttp3.i) linkedHashMap.get(strConcat);
                if (iVar == null) {
                    iVar = new okhttp3.i(javaName);
                }
                linkedHashMap.put(javaName, iVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return iVar;
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        switch (this.f10750a) {
            case 6:
                return new TreeSet();
            case 7:
                return new ArrayList();
            default:
                return new TreeMap();
        }
    }

    public u4.a q(Context context, i6.e eVar) {
        int iR;
        u4.a aVar = new u4.a();
        eVar.getClass();
        int i9 = 0;
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder("com.google.android.gms.googlecertificates".length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.com.google.android.gms.googlecertificates.ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (l.g(declaredField.get(null), "com.google.android.gms.googlecertificates")) {
                i9 = declaredField2.getInt(null);
            } else {
                String strValueOf = String.valueOf(declaredField.get(null));
                StringBuilder sb3 = new StringBuilder(strValueOf.length() + 50 + "com.google.android.gms.googlecertificates".length() + 1);
                sb3.append("Module descriptor id '");
                sb3.append(strValueOf);
                sb3.append("' didn't match expected id 'com.google.android.gms.googlecertificates'");
                Log.e("DynamiteModule", sb3.toString());
            }
        } catch (ClassNotFoundException unused) {
            StringBuilder sb4 = new StringBuilder("com.google.android.gms.googlecertificates".length() + 45);
            sb4.append("Local module descriptor class for com.google.android.gms.googlecertificates not found.");
            Log.w("DynamiteModule", sb4.toString());
        } catch (Exception e3) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e3.getMessage())));
        }
        aVar.f13255a = i9;
        int i10 = 1;
        int i11 = 0;
        if (i9 != 0) {
            iR = eVar.r(context, false);
            aVar.f13256b = iR;
        } else {
            iR = eVar.r(context, true);
            aVar.f13256b = iR;
        }
        int i12 = aVar.f13255a;
        if (i12 == 0) {
            if (iR == 0) {
                i10 = 0;
            }
            aVar.c = i10;
            return aVar;
        }
        i11 = i12;
        if (i11 >= iR) {
            i10 = -1;
        }
        aVar.c = i10;
        return aVar;
    }

    public void r(a8.d dVar, float f3) {
        j.a aVar = (j.a) ((Drawable) dVar.f167b);
        CardView cardView = (CardView) dVar.c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f3 != aVar.f10251e || aVar.f10252f != useCompatPadding || aVar.f10253g != preventCornerOverlap) {
            aVar.f10251e = f3;
            aVar.f10252f = useCompatPadding;
            aVar.f10253g = preventCornerOverlap;
            aVar.b(null);
            aVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            dVar.B(0, 0, 0, 0);
            return;
        }
        j.a aVar2 = (j.a) ((Drawable) dVar.f167b);
        float f10 = aVar2.f10251e;
        float f11 = aVar2.f10249a;
        int iCeil = (int) Math.ceil(j.b.a(f10, f11, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(j.b.b(f10, f11, cardView.getPreventCornerOverlap()));
        dVar.B(iCeil, iCeil2, iCeil, iCeil2);
    }

    public void s(List list) {
        if (!u4.d.Q(q8.a.f12648b, "ff_core_rt_dual_worker", true)) {
            t(list);
            return;
        }
        if (list.isEmpty()) {
            t(list);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        com.oplus.drs.core.db.service.i iVarF = w.f(q8.a.f12648b);
        if (iVarF != null) {
            ArrayList arrayList3 = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (true) {
                int i9 = 0;
                if (!it.hasNext()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        OTrackEvent oTrackEvent = (OTrackEvent) it2.next();
                        if (oTrackEvent != null) {
                            if (i9 >= arrayList3.size() || !Boolean.TRUE.equals(arrayList3.get(i9))) {
                                arrayList2.add(oTrackEvent);
                            } else {
                                arrayList.add(oTrackEvent);
                            }
                        }
                        i9++;
                    }
                    break;
                }
                OTrackEvent oTrackEvent2 = (OTrackEvent) it.next();
                if (oTrackEvent2 != null) {
                    try {
                        h9.d dVarC = iVarF.c(oTrackEvent2.app_id, oTrackEvent2.event_group, oTrackEvent2.event_id);
                        if (dVarC != null) {
                            arrayList3.add(Boolean.valueOf(dVarC.f9602h == 2));
                        }
                    } catch (Throwable unused) {
                        d.k("MessageManager", "splitRtNrEvents: rule lookup failed, fallback whole batch");
                    }
                    arrayList2.addAll(list);
                    break;
                }
                arrayList3.add(Boolean.FALSE);
            }
        } else {
            arrayList2.addAll(list);
        }
        if (!arrayList.isEmpty()) {
            com.oplus.drs.core.rt.b bVar = com.oplus.drs.core.rt.b.c;
            if (bVar != null) {
                bVar.a(arrayList);
                d.j("MessageManager", "Direct mode: RT events dispatched=" + arrayList.size());
            } else {
                arrayList2.addAll(arrayList);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        t(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0164 A[PHI: r9
      0x0164: PHI (r9v5 java.util.ArrayList) = (r9v4 java.util.ArrayList), (r9v10 java.util.ArrayList), (r9v10 java.util.ArrayList) binds: [B:86:0x014e, B:89:0x0157, B:91:0x015d] A[DONT_GENERATE, DONT_INLINE]] */
    public void t(List list) {
        com.oplus.drs.core.db.service.i iVarF;
        ArrayList arrayList;
        boolean z10;
        ArrayList arrayList2;
        ArrayList<r9.b> arrayList3;
        a8.d dVar;
        OTrackEvent oTrackEvent;
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        OTrackEvent oTrackEvent2 = (OTrackEvent) list.get(0);
        String str = oTrackEvent2.app_id;
        String string = UUID.randomUUID().toString();
        a8.d dVar2 = new a8.d();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OTrackEvent oTrackEvent3 = (OTrackEvent) it.next();
            String str2 = oTrackEvent3.app_id;
            if (str2 == null) {
                str2 = str;
            }
            dVar2.b(str2, oTrackEvent3.event_time);
        }
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                OTrackEvent oTrackEvent4 = (OTrackEvent) it2.next();
                SimpleDateFormat simpleDateFormat = ka.k.c;
                ka.j.f10787a.h(oTrackEvent4, oTrackEvent4.pkgName);
            }
        } catch (Throwable th) {
            d.d(5, "MessageManager", "FirstEventTracker error in direct mode, continue processing", th);
        }
        ArrayList arrayList4 = new ArrayList(size);
        Iterator it3 = list.iterator();
        int i9 = 0;
        while (it3.hasNext()) {
            OTrackEvent oTrackEvent5 = (OTrackEvent) it3.next();
            if (oTrackEvent5 == null || TextUtils.isEmpty(oTrackEvent5.app_id) || TextUtils.isEmpty(oTrackEvent5.app_key) || TextUtils.isEmpty(oTrackEvent5.app_secret) || TextUtils.isEmpty(oTrackEvent5.event_group) || TextUtils.isEmpty(oTrackEvent5.event_id) || TextUtils.isEmpty(oTrackEvent5.pkgName)) {
                i9++;
            } else {
                arrayList4.add(new r9.b(oTrackEvent5));
            }
        }
        if (i9 > 0) {
            dVar2.e(i9, ValidationReason.MISSING_REQUIRED_FIELD.getCode(), oTrackEvent2.event_time, str);
        }
        if (arrayList4.isEmpty()) {
            dVar2.n();
            return;
        }
        try {
            OTrackEvent oTrackEvent6 = (OTrackEvent) list.get(0);
            try {
                Context context = q8.a.f12648b;
                iVarF = context == null ? null : w.f(context);
            } catch (Throwable unused) {
            }
            if (iVarF != null) {
                Iterator it4 = arrayList4.iterator();
                arrayList2 = null;
                arrayList = null;
                while (true) {
                    if (!it4.hasNext()) {
                        z10 = false;
                        break;
                    }
                    r9.b bVar = (r9.b) it4.next();
                    byte b4 = -1;
                    try {
                        String strA = bVar.a();
                        String strB = bVar.b();
                        OTrackEvent oTrackEvent7 = bVar.f12792a;
                        h9.d dVarC = iVarF.c(strA, strB, oTrackEvent7 != null ? oTrackEvent7.event_id : null);
                        if (dVarC != null) {
                            b4 = dVarC.f9602h == 2 ? (byte) 1 : (byte) 0;
                        }
                    } catch (Throwable unused2) {
                    }
                    if (b4 < 0) {
                        z10 = true;
                        break;
                    } else if (b4 > 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(bVar);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(bVar);
                    }
                }
            } else {
                z10 = false;
                arrayList2 = null;
            }
            if (z10) {
                arrayList = arrayList4;
                arrayList = arrayList4;
                arrayList2 = null;
            }
            arrayList = arrayList4;
            boolean z11 = true;
            if (u4.d.Q(q8.a.f12648b, "ff_core_rt_dual_worker", true)) {
                arrayList3 = arrayList2;
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    arrayList3 = arrayList2;
                } else {
                    arrayList.addAll(arrayList2);
                    arrayList3 = null;
                }
            }
            if (arrayList3 == null || arrayList3.isEmpty()) {
                z11 = false;
            }
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                com.oplus.drs.core.rt.b bVar2 = com.oplus.drs.core.rt.b.c;
                if (bVar2 != null) {
                    ArrayList arrayList5 = new ArrayList(arrayList3.size());
                    for (r9.b bVar3 : arrayList3) {
                        if (bVar3 != null && (oTrackEvent = bVar3.f12792a) != null) {
                            arrayList5.add(oTrackEvent);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        bVar2.a(arrayList5);
                        d.j("MessageManager", "RT events dispatched to RtIngestWorker, size=" + arrayList5.size());
                    }
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(arrayList3);
                    d.k("MessageManager", "RtIngestWorker not ready, fallback RT->NR path, size=" + arrayList3.size());
                }
            }
            ArrayList<r9.b> arrayList6 = arrayList;
            if (arrayList6 != null && !arrayList6.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(arrayList3 != null ? "-nr" : "");
                String string2 = sb2.toString();
                if (arrayList3 != null) {
                    a8.d dVar3 = new a8.d();
                    for (r9.b bVar4 : arrayList6) {
                        dVar3.b(bVar4.a() != null ? bVar4.a() : oTrackEvent6.app_id, bVar4.c());
                    }
                    dVar = dVar3;
                } else {
                    dVar = dVar2;
                }
                e.d().execute(new aa.f(this, oTrackEvent6, arrayList6, string2, dVar, 4));
            }
            if (z11) {
                dVar2.n();
            }
        } catch (Throwable th2) {
            d.d(5, "MessageManager", "submitToIngestWorker failed", th2);
            dVar2.e(arrayList4.size(), ValidationReason.OTHER.getCode(), oTrackEvent2.event_time, str);
            dVar2.n();
        }
    }
}
