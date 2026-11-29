package r2;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.appcompat.widget.e0;
import androidx.cardview.widget.CardView;
import androidx.core.widget.k;
import androidx.emoji2.text.x;
import androidx.fragment.app.q0;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.R$string;
import androidx.preference.e;
import b2.q;
import com.bumptech.glide.manager.d;
import com.bumptech.glide.manager.i;
import d3.a0;
import d3.s;
import d3.t;
import d3.y;
import g3.c0;
import g3.d0;
import g3.n;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import k3.h;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;
import x2.g;
import x2.l;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e, b2.e, t3.a, d, i, t, n, d0, l, l9.c, k, g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f8500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b f8501c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8502a;

    public /* synthetic */ b(int i7) {
        this.f8502a = i7;
    }

    public static ArrayList j(ArrayList arrayList) {
        Object objInvoke;
        try {
            Class<?> cls = Class.forName("vendor.oplus.hardware.cryptoeng.V1_0.ICryptoeng");
            try {
                Class<?> cls2 = Class.forName("vendor.oplus.hardware.cryptoeng.V1_0.ICryptoeng");
                objInvoke = cls2.getMethod("getService", null).invoke(cls2, null);
            } catch (Exception e10) {
                t2.b.a("SystemChannel", "getCryptoEngService error. " + e10);
                objInvoke = null;
            }
            if (objInvoke != null) {
                return (ArrayList) cls.getMethod("cryptoeng_invoke_command", ArrayList.class).invoke(objInvoke, arrayList);
            }
        } catch (Exception e11) {
            t2.b.d("SystemChannel", "cryptoengInvokeCommand error. " + e11);
        }
        return null;
    }

    public static n1.a l(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new n1.a(httpURLConnection, 1);
    }

    public static Font o(FontFamily fontFamily, int i7) {
        FontStyle fontStyle = new FontStyle((i7 & 1) != 0 ? 700 : 400, (i7 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iP = p(fontStyle, font.getStyle());
        for (int i10 = 1; i10 < fontFamily.getSize(); i10++) {
            Font font2 = fontFamily.getFont(i10);
            int iP2 = p(fontStyle, font2.getStyle());
            if (iP2 < iP) {
                font = font2;
                iP = iP2;
            }
        }
        return font;
    }

    public static int p(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public static boolean r(s0.b bVar, Editable editable, int i7, int i10, boolean z10) {
        int iMin;
        if (editable != null && i7 >= 0 && i10 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z10) {
                    int iMax = Math.max(i7, 0);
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
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i7, 0);
                    iMin = Math.min(selectionEnd + i10, editable.length());
                }
                x[] xVarArr = (x[]) editable.getSpans(selectionStart, iMin, x.class);
                if (xVarArr != null && xVarArr.length > 0) {
                    for (x xVar : xVarArr) {
                        int spanStart = editable.getSpanStart(xVar);
                        int spanEnd = editable.getSpanEnd(xVar);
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
            }
        }
        return false;
    }

    public static boolean s(Context context, String str, ContentValues contentValues) {
        Uri uri = Uri.parse(str);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            return false;
        }
        ContentProviderClient contentProviderClient = null;
        try {
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.insert(uri, contentValues);
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return true;
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    return false;
                }
                return false;
            } catch (Exception e10) {
                Log.e("OplusTrack-ContentProviderRecorder", "insert exception:" + e10);
                if (0 != 0) {
                    contentProviderClient.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                contentProviderClient.close();
            }
            throw th;
        }
    }

    public static byte[] t(byte[] bArr) {
        ArrayList arrayListJ;
        int size;
        ArrayList arrayList = new ArrayList();
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        byte[] bArr2 = null;
        try {
            arrayListJ = j(arrayList);
        } catch (Exception e10) {
            t2.b.d("SystemChannel", "processCmdV2HIDL failed, try again. " + e10);
            try {
                arrayListJ = j(arrayList);
            } catch (Exception e11) {
                a0.c.x("processCmdV2HIDL failed again. ", e11, "SystemChannel");
                arrayListJ = null;
            }
        }
        if (arrayListJ != null && (size = arrayListJ.size()) > 0) {
            bArr2 = new byte[size];
            for (int i7 = 0; i7 < size; i7++) {
                bArr2[i7] = ((Byte) arrayListJ.get(i7)).byteValue();
            }
        }
        return bArr2;
    }

    @Override // x2.b
    public boolean a(Object obj, File file, x2.i iVar) throws Throwable {
        try {
            s3.b.d(((h) ((k3.c) ((z) obj).get()).f6498a.f6497b).f6515a.d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            return false;
        }
    }

    @Override // b2.e
    public Object apply(Object obj) {
        switch (this.f8502a) {
            case 5:
                if (obj == null) {
                    return null;
                }
                if (obj instanceof Date) {
                    return (Date) obj;
                }
                if (obj instanceof java.util.Date) {
                    return new Date(((java.util.Date) obj).getTime());
                }
                if (obj instanceof Calendar) {
                    return new Date(((Calendar) obj).getTimeInMillis());
                }
                long jA0 = obj instanceof BigDecimal ? q.a0((BigDecimal) obj) : obj instanceof Number ? ((Number) obj).longValue() : 0L;
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                        return null;
                    }
                    if (q.U(str)) {
                        jA0 = Long.parseLong(str);
                    } else {
                        v1.g gVar = new v1.g(str);
                        if (!gVar.B0(false)) {
                            throw new s1.d("can not cast to Timestamp, value : ".concat(str));
                        }
                        jA0 = gVar.j.getTime().getTime();
                    }
                }
                if (jA0 > 0) {
                    return new Date(jA0);
                }
                throw new s1.d(okio.a.g(obj, "can not cast to Date, value : "));
            case 6:
                if (obj == null) {
                    return null;
                }
                if (obj instanceof Calendar) {
                    return new Timestamp(((Calendar) obj).getTimeInMillis());
                }
                if (obj instanceof Timestamp) {
                    return (Timestamp) obj;
                }
                if (obj instanceof java.util.Date) {
                    return new Timestamp(((java.util.Date) obj).getTime());
                }
                long jA1 = obj instanceof BigDecimal ? q.a0((BigDecimal) obj) : obj instanceof Number ? ((Number) obj).longValue() : 0L;
                if (obj instanceof String) {
                    String strH = (String) obj;
                    if (strH.length() == 0 || "null".equals(strH) || "NULL".equals(strH)) {
                        return null;
                    }
                    if (strH.endsWith(".000000000")) {
                        strH = okio.a.h(strH, 10, 0);
                    } else if (strH.endsWith(".000000")) {
                        strH = okio.a.h(strH, 7, 0);
                    }
                    if (strH.length() == 29 && strH.charAt(4) == '-' && strH.charAt(7) == '-' && strH.charAt(10) == ' ' && strH.charAt(13) == ':' && strH.charAt(16) == ':' && strH.charAt(19) == '.') {
                        char cCharAt = strH.charAt(0);
                        char cCharAt2 = strH.charAt(1);
                        char cCharAt3 = strH.charAt(2);
                        char cCharAt4 = strH.charAt(3);
                        int iH = (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') ? -1 : (cCharAt4 - '0') + a0.c.h(cCharAt3, 48, 10, a0.c.h(cCharAt2, 48, 100, (cCharAt - '0') * TarArchiveEntry.MILLIS_PER_SECOND));
                        int iC0 = q.c0(strH.charAt(5), strH.charAt(6));
                        int iC1 = q.c0(strH.charAt(8), strH.charAt(9));
                        int iC2 = q.c0(strH.charAt(11), strH.charAt(12));
                        int iC3 = q.c0(strH.charAt(14), strH.charAt(15));
                        int iC4 = q.c0(strH.charAt(17), strH.charAt(18));
                        char cCharAt5 = strH.charAt(20);
                        char cCharAt6 = strH.charAt(21);
                        char cCharAt7 = strH.charAt(22);
                        char cCharAt8 = strH.charAt(23);
                        char cCharAt9 = strH.charAt(24);
                        char cCharAt10 = strH.charAt(25);
                        char cCharAt11 = strH.charAt(26);
                        char cCharAt12 = strH.charAt(27);
                        char cCharAt13 = strH.charAt(28);
                        return new Timestamp(iH - 1900, iC0 - 1, iC1, iC2, iC3, iC4, (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9' || cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9' || cCharAt11 < '0' || cCharAt11 > '9' || cCharAt12 < '0' || cCharAt12 > '9' || cCharAt13 < '0' || cCharAt13 > '9') ? -1 : (cCharAt13 - '0') + a0.c.h(cCharAt12, 48, 10, a0.c.h(cCharAt11, 48, 100, a0.c.h(cCharAt10, 48, TarArchiveEntry.MILLIS_PER_SECOND, a0.c.h(cCharAt9, 48, 10000, a0.c.h(cCharAt8, 48, BZip2Constants.BASEBLOCKSIZE, a0.c.h(cCharAt7, 48, 1000000, a0.c.h(cCharAt6, 48, 10000000, (cCharAt5 - '0') * 100000000))))))));
                    }
                    if (q.U(strH)) {
                        jA1 = Long.parseLong(strH);
                    } else {
                        v1.g gVar2 = new v1.g(strH);
                        if (!gVar2.B0(false)) {
                            throw new s1.d("can not cast to Timestamp, value : ".concat(strH));
                        }
                        jA1 = gVar2.j.getTime().getTime();
                    }
                }
                return new Timestamp(jA1);
            case 7:
                Map map = (Map) obj;
                Class[] clsArr = {Time.class, Date.class, Timestamp.class};
                for (int i7 = 0; i7 < 3; i7++) {
                    Class cls = clsArr[i7];
                    if (cls != null) {
                        map.put(cls.getName(), cls);
                    }
                }
                return null;
            default:
                Class cls2 = (Class) obj;
                return Boolean.valueOf(cls2 == Date.class || cls2 == Time.class || cls2 == Timestamp.class);
        }
    }

    @Override // g3.n
    public void b(a3.b bVar, Bitmap bitmap) {
    }

    @Override // com.bumptech.glide.manager.d
    public void c(com.bumptech.glide.manager.e eVar) {
        eVar.h();
    }

    @Override // com.bumptech.glide.manager.d
    public void d(com.bumptech.glide.manager.e eVar) {
    }

    @Override // x2.g
    public void e(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // l9.c
    public void f(Context context, e0 e0Var) {
        ContentValues contentValues = new ContentValues();
        for (Map.Entry entry : new ArrayMap((ArrayMap) e0Var.f715c).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                contentValues.put(str, (String) value);
            } else if (value instanceof Integer) {
                contentValues.put(str, (Integer) value);
            } else if (value instanceof Long) {
                contentValues.put(str, (Long) value);
            } else if (value instanceof Boolean) {
                contentValues.put(str, (Boolean) value);
            }
        }
        s(context, "content://com.oplus.statistics.provider/track_event", contentValues);
    }

    @Override // g3.n
    public void g() {
    }

    @Override // t3.a
    public Object h() {
        switch (this.f8502a) {
            case 8:
                try {
                    return new b3.h(MessageDigest.getInstance("SHA-256"));
                } catch (NoSuchAlgorithmException e10) {
                    throw new RuntimeException(e10);
                }
            default:
                return new ArrayList();
        }
    }

    @Override // x2.l
    public int i(x2.i iVar) {
        return 1;
    }

    @Override // androidx.preference.e
    public CharSequence k(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        listPreference.getClass();
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return listPreference.f1771a.getString(R$string.not_set);
    }

    @Override // g3.d0
    public void m(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        switch (this.f8502a) {
            case 16:
                mediaMetadataRetriever.setDataSource(new c0((ByteBuffer) obj));
                break;
            default:
                mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                break;
        }
    }

    @Override // d3.t
    public s n(y yVar) {
        return new a0(yVar.a(d3.i.class, InputStream.class), 1);
    }

    @Override // g3.d0
    public void q(MediaExtractor mediaExtractor, Object obj) throws IOException {
        switch (this.f8502a) {
            case 16:
                mediaExtractor.setDataSource(new c0((ByteBuffer) obj));
                break;
            default:
                mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                break;
        }
    }

    public void u(x1.i iVar, float f2) {
        k.a aVar = (k.a) ((Drawable) iVar.f10276b);
        CardView cardView = (CardView) iVar.f10277c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f2 != aVar.f6470e || aVar.f6471f != useCompatPadding || aVar.f6472g != preventCornerOverlap) {
            aVar.f6470e = f2;
            aVar.f6471f = useCompatPadding;
            aVar.f6472g = preventCornerOverlap;
            aVar.b(null);
            aVar.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            iVar.l(0, 0, 0, 0);
            return;
        }
        k.a aVar2 = (k.a) ((Drawable) iVar.f10276b);
        float f10 = aVar2.f6470e;
        float f11 = aVar2.f6467a;
        int iCeil = (int) Math.ceil(k.b.a(f10, f11, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(k.b.b(f10, f11, cardView.getPreventCornerOverlap()));
        iVar.l(iCeil, iCeil2, iCeil, iCeil2);
    }

    public b() {
        this.f8502a = 1;
        new ConcurrentHashMap();
    }

    public b(x1.i iVar, q0 q0Var) {
        this.f8502a = 12;
    }
}
