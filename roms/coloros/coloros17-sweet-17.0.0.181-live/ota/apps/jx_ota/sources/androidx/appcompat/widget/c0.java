package androidx.appcompat.widget;

import android.R;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$drawable;
import com.google.android.managementapi.device.model.DeviceSettings$EncryptionStatus;
import com.google.android.managementapi.device.model.DeviceSettings$GooglePlayProtectVerifyAppsState;
import com.google.android.managementapi.device.model.DeviceSettings$ScreenLockComplexity;
import com.google.android.managementapi.device.model.NetworkInfo$NetworkParams$PrivateDnsState;
import com.google.android.managementapi.device.model.NetworkInfo$NetworkParams$WifiSecurityLevel;
import com.google.common.collect.ImmutableList;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$MethodToInvoke;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.oplus.drs.core.ratelimit.QuotaType;
import com.oplus.drs.core.upload.AppServerDirectiveStore$DirectiveType;
import com.oplus.drs.core.upload.UploadBatchAssembler$ProtocolType;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements com.google.android.datatransport.runtime.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f717b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f719f;

    public c0(Set set, String str, String str2) {
        y4.a aVar = y4.a.f13653a;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f716a = setEmptySet;
        Map mapEmptyMap = Collections.emptyMap();
        this.c = str;
        this.d = str2;
        this.f718e = aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = mapEmptyMap.values().iterator();
        if (it.hasNext()) {
            throw androidx.view.e.e(it);
        }
        this.f717b = Collections.unmodifiableSet(hashSet);
    }

    public static ArrayList D(int i9, int i10, String str, List list, boolean z10) {
        if (list.isEmpty()) {
            return null;
        }
        if (z10) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new com.oplus.drs.core.upload.d(str, i9, list, true, i10, UploadBatchAssembler$ProtocolType.TRACK));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            if (com.oplus.drs.core.upload.g.f(cVar)) {
                arrayList3.add(cVar);
            } else if (cVar.f9595v == 5) {
                arrayList4.add(cVar);
            } else {
                arrayList2.add(cVar);
            }
        }
        ArrayList arrayList5 = new ArrayList(3);
        if (!arrayList2.isEmpty()) {
            arrayList5.add(new com.oplus.drs.core.upload.d(str, i9, arrayList2, false, 0, UploadBatchAssembler$ProtocolType.TRACK));
        }
        if (!arrayList4.isEmpty()) {
            arrayList5.add(new com.oplus.drs.core.upload.d(str, i9, arrayList4, false, 0, UploadBatchAssembler$ProtocolType.TRACK));
        }
        if (arrayList3.isEmpty()) {
            return arrayList5;
        }
        arrayList5.add(new com.oplus.drs.core.upload.d(str, i9, arrayList3, false, 0, UploadBatchAssembler$ProtocolType.LEGACY_TRIPLET));
        return arrayList5;
    }

    public static void E(long[] jArr, long j2, long j3) {
        if (jArr.length > 1) {
            jArr[0] = j2;
            jArr[1] = j3;
        }
    }

    public static boolean b(int[] iArr, int i9) {
        for (int i10 : iArr) {
            if (i10 == i9) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList h(int i9, Context context) {
        int iC = j3.c(R$attr.colorControlHighlight, context);
        int iB = j3.b(R$attr.colorButtonNormal, context);
        int[] iArr = j3.f792b;
        int[] iArr2 = j3.d;
        int iC2 = u.a.c(iC, i9);
        return new ColorStateList(new int[][]{iArr, iArr2, j3.c, j3.f794f}, new int[]{iB, iC2, u.a.c(iC, i9), i9});
    }

    public static LayerDrawable l(k2 k2Var, Context context, int i9) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i9);
        Drawable drawableC = k2Var.c(context, R$drawable.abc_star_black_48dp);
        Drawable drawableC2 = k2Var.c(context, R$drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static long[] n(List list, long j2, long j3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h9.c cVar = (h9.c) it.next();
            cVar.f9592s = false;
            cVar.f9593t = false;
            long j4 = cVar.f9590q;
            if (j4 > j2) {
                j3 = cVar.f9576a;
                j2 = j4;
            } else if (j4 == j2) {
                long j10 = cVar.f9576a;
                if (j10 > j3) {
                    j3 = j10;
                }
            }
        }
        return new long[]{j2, j3};
    }

    public static void z(Drawable drawable, int i9, PorterDuff.Mode mode) {
        Rect rect = l1.f806a;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = d0.f725b;
        }
        drawableMutate.setColorFilter(d0.c(i9, mode));
    }

    public void A(h5.b bVar) {
        this.f719f = bVar;
    }

    public void B(h5.b bVar) {
        this.f717b = bVar;
    }

    public void C(h5.b bVar) {
        this.d = bVar;
    }

    public void F(Context context, String str, String str2) {
        if (context == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        this.f716a = new a8.d(context, str, str2);
        this.f717b = new aa.g(context, str, str2);
    }

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.f719f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    public synchronized com.oplus.ota.shelf.s c() {
        com.oplus.ota.shelf.s sVar;
        try {
            if (((String) this.c) != null) {
                this.d = t();
            }
            this.f719f = s();
            sVar = new com.oplus.ota.shelf.s();
            sVar.f8189a = (j8.b) this.f719f;
        } catch (Throwable th) {
            throw th;
        }
        return sVar;
    }

    public h5.i d() {
        NetworkInfo$NetworkParams$WifiSecurityLevel networkInfo$NetworkParams$WifiSecurityLevel;
        NetworkInfo$NetworkParams$PrivateDnsState networkInfo$NetworkParams$PrivateDnsState;
        ImmutableList immutableList = (ImmutableList) this.f716a;
        if (immutableList != null && (networkInfo$NetworkParams$WifiSecurityLevel = (NetworkInfo$NetworkParams$WifiSecurityLevel) this.c) != null && (networkInfo$NetworkParams$PrivateDnsState = (NetworkInfo$NetworkParams$PrivateDnsState) this.f718e) != null) {
            return new h5.i(immutableList, (h5.b) this.f717b, networkInfo$NetworkParams$WifiSecurityLevel, (h5.b) this.d, networkInfo$NetworkParams$PrivateDnsState, (h5.b) this.f719f);
        }
        StringBuilder sb2 = new StringBuilder();
        if (((ImmutableList) this.f716a) == null) {
            sb2.append(" networkTransport");
        }
        if (((NetworkInfo$NetworkParams$WifiSecurityLevel) this.c) == null) {
            sb2.append(" wifiSecurityLevel");
        }
        if (((NetworkInfo$NetworkParams$PrivateDnsState) this.f718e) == null) {
            sb2.append(" privateDnsState");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public h5.x e() {
        DeviceSettings$EncryptionStatus deviceSettings$EncryptionStatus;
        DeviceSettings$GooglePlayProtectVerifyAppsState deviceSettings$GooglePlayProtectVerifyAppsState;
        DeviceSettings$ScreenLockComplexity deviceSettings$ScreenLockComplexity = (DeviceSettings$ScreenLockComplexity) this.f716a;
        if (deviceSettings$ScreenLockComplexity != null && (deviceSettings$EncryptionStatus = (DeviceSettings$EncryptionStatus) this.c) != null && (deviceSettings$GooglePlayProtectVerifyAppsState = (DeviceSettings$GooglePlayProtectVerifyAppsState) this.f718e) != null) {
            return new h5.x(deviceSettings$ScreenLockComplexity, (h5.b) this.f717b, deviceSettings$EncryptionStatus, (h5.b) this.d, deviceSettings$GooglePlayProtectVerifyAppsState, (h5.b) this.f719f);
        }
        StringBuilder sb2 = new StringBuilder();
        if (((DeviceSettings$ScreenLockComplexity) this.f716a) == null) {
            sb2.append(" screenLockComplexity");
        }
        if (((DeviceSettings$EncryptionStatus) this.c) == null) {
            sb2.append(" encryptionStatus");
        }
        if (((DeviceSettings$GooglePlayProtectVerifyAppsState) this.f718e) == null) {
            sb2.append(" googlePlayProtectVerifyAppsState");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public q3.a f() {
        String strL = ((String) this.f716a) == null ? " transportName" : "";
        if (((q3.d) this.c) == null) {
            strL = strL.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            strL = androidx.view.e.l(strL, " eventMillis");
        }
        if (((Long) this.f718e) == null) {
            strL = androidx.view.e.l(strL, " uptimeMillis");
        }
        if (((HashMap) this.f719f) == null) {
            strL = androidx.view.e.l(strL, " autoMetadata");
        }
        if (strL.isEmpty()) {
            return new q3.a((String) this.f716a, (Integer) this.f717b, (q3.d) this.c, ((Long) this.d).longValue(), ((Long) this.f718e).longValue(), (HashMap) this.f719f);
        }
        throw new IllegalStateException("Missing required properties:".concat(strL));
    }

    public List g(List list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        String string = UUID.randomUUID().toString();
        com.oplus.drs.core.db.service.t tVar = (com.oplus.drs.core.db.service.t) this.f716a;
        tVar.getClass();
        if (list.isEmpty() || string == null || string.isEmpty()) {
            return list;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        tVar.i(jCurrentTimeMillis);
        HashMap mapD = com.oplus.drs.core.db.service.t.d(list);
        HashSet hashSet = new HashSet();
        com.oplus.drs.core.db.service.t.b((List) mapD.get("rt"), tVar.f7472a, "rt", string, jCurrentTimeMillis, hashSet);
        com.oplus.drs.core.db.service.t.b((List) mapD.get("legacy_rt"), tVar.f7473b, "legacy_rt", string, jCurrentTimeMillis, hashSet);
        List list2 = (List) mapD.get("nr");
        ra.a aVar = tVar.c;
        if (aVar != null && list2 != null && !list2.isEmpty()) {
            ArrayList<Long> arrayListE = com.oplus.drs.core.db.service.t.e(list2);
            ArrayList arrayList = new ArrayList();
            if (!arrayListE.isEmpty() && !string.isEmpty()) {
                SQLiteDatabase writableDatabase = ((com.oplus.nearx.track.internal.db.c) aVar.f12797a).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    for (Long l4 : arrayListE) {
                        if (l4 != null) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("cache_flag", (Integer) 2);
                            contentValues.put("upload_claim_id", string);
                            contentValues.put("upload_claim_time", Long.valueOf(jCurrentTimeMillis));
                            if (writableDatabase.update("common_info_nr", contentValues, "_id=? AND cache_flag=?", new String[]{String.valueOf(l4), String.valueOf(0)}) == 1) {
                                arrayList.add(l4);
                            }
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hashSet.add("nr:" + ((Long) it.next()));
            }
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            h9.c cVar = (h9.c) it2.next();
            if (cVar != null) {
                if (hashSet.contains(com.oplus.drs.core.db.service.t.n(cVar) + ":" + cVar.f9576a)) {
                    cVar.f9594u = string;
                    arrayList2.add(cVar);
                }
            }
        }
        return arrayList2;
    }

    @Override // lf.a
    public Object get() {
        return new u3.g((Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.f716a).f4939a, (r3.e) ((lf.a) this.f717b).get(), (v3.c) ((lf.a) this.c).get(), (u3.c) ((sd.a) this.d).get(), (Executor) ((lf.a) this.f718e).get(), (w3.b) ((lf.a) this.f719f).get(), new w1.f());
    }

    public com.oplus.drs.core.upload.d i(com.oplus.drs.core.upload.d dVar) {
        String str;
        List<h9.c> list;
        if (dVar == null) {
            return null;
        }
        ea.b bVar = (ea.b) this.d;
        if (bVar == null || (str = dVar.f7551a) == null || (list = dVar.c) == null || list.isEmpty()) {
            return dVar;
        }
        long j2 = 0;
        for (h9.c cVar : list) {
            if (cVar != null) {
                j2 += (long) cVar.x;
            }
        }
        ea.a aVarE = bVar.e(str, j2);
        if (aVarE.c()) {
            return dVar;
        }
        v8.d.e("UploadBatchAssembler", "filterByUploadQuota skip appId=" + str + ", rawBytes=" + j2 + ", res=" + aVarE);
        ((com.oplus.drs.core.db.service.t) this.f716a).l(list);
        return null;
    }

    public List j(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.oplus.drs.core.upload.d dVarI = i((com.oplus.drs.core.upload.d) it.next());
            if (dVarI != null) {
                arrayList2.add(dVarI);
            }
        }
        return arrayList2;
    }

    public HashSet k() {
        ea.b bVar = (ea.b) this.d;
        if (bVar == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        String strO = ea.b.o();
        Iterator it = bVar.d.keySet().iterator();
        while (it.hasNext()) {
            String[] strArrSplit = ((String) it.next()).split(":");
            if (strArrSplit.length == 3) {
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                String str3 = strArrSplit[2];
                if (str.equals(strO) && QuotaType.UPLOAD.name().equals(str3) && !"__GLOBAL__".equals(str2)) {
                    hashSet.add(str2);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            v8.d.e("UploadBatchAssembler", "getExcludedAppIds: " + hashSet.size() + " appIds excluded");
        }
        return hashSet;
    }

    public ColorStateList m(int i9, Context context) {
        if (i9 == R$drawable.abc_edit_text_material) {
            return r.g.c(R$color.abc_tint_edittext, context);
        }
        if (i9 == R$drawable.abc_switch_track_mtrl_alpha) {
            return r.g.c(R$color.abc_tint_switch_track, context);
        }
        if (i9 != R$drawable.abc_switch_thumb_material) {
            if (i9 == R$drawable.abc_btn_default_mtrl_shape) {
                return h(j3.c(R$attr.colorButtonNormal, context), context);
            }
            if (i9 == R$drawable.abc_btn_borderless_material) {
                return h(0, context);
            }
            if (i9 == R$drawable.abc_btn_colored_material) {
                return h(j3.c(R$attr.colorAccent, context), context);
            }
            if (i9 == R$drawable.abc_spinner_mtrl_am_alpha || i9 == R$drawable.abc_spinner_textfield_background_material) {
                return r.g.c(R$color.abc_tint_spinner, context);
            }
            if (b((int[]) this.f717b, i9)) {
                return j3.d(R$attr.colorControlNormal, context);
            }
            if (b((int[]) this.f718e, i9)) {
                return r.g.c(R$color.abc_tint_default, context);
            }
            if (b((int[]) this.f719f, i9)) {
                return r.g.c(R$color.abc_tint_btn_checkable, context);
            }
            if (i9 == R$drawable.abc_seekbar_thumb_material) {
                return r.g.c(R$color.abc_tint_seek_thumb, context);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        int i10 = R$attr.colorSwitchThumbNormal;
        ColorStateList colorStateListD = j3.d(i10, context);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = j3.f792b;
            iArr2[0] = j3.b(i10, context);
            iArr[1] = j3.f793e;
            iArr2[1] = j3.c(R$attr.colorControlActivated, context);
            iArr[2] = j3.f794f;
            iArr2[2] = j3.c(i10, context);
        } else {
            int[] iArr3 = j3.f792b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = j3.f793e;
            iArr2[1] = j3.c(R$attr.colorControlActivated, context);
            iArr[2] = j3.f794f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public List o(boolean z10) {
        String str;
        String str2;
        com.oplus.drs.core.db.service.t tVar = (com.oplus.drs.core.db.service.t) this.f716a;
        List<h9.c> listEmptyList = tVar.f7473b == null ? Collections.emptyList() : (List) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.r(tVar, z10));
        if (listEmptyList == null || listEmptyList.isEmpty() || (str = ((h9.c) listEmptyList.get(0)).f9582i) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (h9.c cVar : listEmptyList) {
            if (cVar != null && (str2 = cVar.f9582i) != null && str.equals(str2)) {
                cVar.f9592s = false;
                cVar.f9593t = true;
                arrayList.add(cVar);
            }
        }
        List listG = g(arrayList);
        if (listG.isEmpty()) {
            return null;
        }
        return j(D(1, 0, str, listG, false));
    }

    public List p(boolean z10, long[] jArr, long[] jArr2, int[] iArr) {
        com.oplus.drs.core.db.service.t tVar = (com.oplus.drs.core.db.service.t) this.f716a;
        tVar.getClass();
        tVar.i(System.currentTimeMillis());
        List listQ = q(z10, true, jArr2, iArr);
        if (listQ != null && !((ArrayList) listQ).isEmpty()) {
            return listQ;
        }
        List listQ2 = q(z10, false, jArr, iArr);
        if (listQ2 == null || ((ArrayList) listQ2).isEmpty()) {
            return null;
        }
        return listQ2;
    }

    public List q(boolean z10, boolean z11, long[] jArr, int[] iArr) {
        long j2;
        boolean z12;
        char c;
        char c4;
        long j3;
        char c6 = 0;
        long j4 = jArr.length > 0 ? jArr[0] : 0L;
        char c10 = 1;
        long j10 = jArr.length > 1 ? jArr[1] : 0L;
        boolean zC = ((com.oplus.drs.core.upload.gate.n) this.c).f7606a.c();
        HashSet hashSetK = k();
        int i9 = 0;
        while (i9 < 100) {
            com.oplus.drs.core.db.service.t tVar = (com.oplus.drs.core.db.service.t) this.f716a;
            tVar.getClass();
            int i10 = i9;
            Object[] objArr = (Object[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.o(tVar, j4, j10, z10, z11, zC, hashSetK, iArr));
            if (objArr == null) {
                return null;
            }
            String str = (String) objArr[c6];
            int iIntValue = ((Integer) objArr[c10]).intValue();
            int iIntValue2 = ((Integer) objArr[2]).intValue();
            long jLongValue = ((Long) objArr[3]).longValue();
            nd.b bVar = (nd.b) this.f717b;
            com.oplus.drs.core.upload.a aVarI = bVar == null ? com.oplus.drs.core.upload.a.f7544e : bVar.i(str);
            boolean z13 = o9.e.z(str);
            if (!aVarI.a() || z13) {
                j2 = j4;
                List list = (List) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.p(tVar, str, iIntValue2, jLongValue, j2, j10, z10, zC, iArr, 0));
                if (list == null || list.isEmpty()) {
                    z12 = zC;
                    long j11 = j10;
                    tVar.getClass();
                    long[] jArr2 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.p(tVar, str, iIntValue2, jLongValue, j2, j11, z10, z12, iArr, 1));
                    if (jArr2 == null || jArr2.length < 2) {
                        break;
                    }
                    c = 0;
                    long j12 = jArr2[0];
                    c4 = 1;
                    long j13 = jArr2[1];
                    if (jArr.length > 1) {
                        jArr[0] = j12;
                        jArr[1] = j13;
                    }
                    j2 = j12;
                    j3 = j13;
                } else {
                    Iterator it = list.iterator();
                    long j14 = j10;
                    long j15 = j2;
                    while (it.hasNext()) {
                        h9.c cVar = (h9.c) it.next();
                        Iterator it2 = it;
                        cVar.f9592s = true;
                        cVar.f9593t = false;
                        boolean z14 = zC;
                        long j16 = j10;
                        long j17 = cVar.f9590q;
                        if (j17 > j15) {
                            j14 = cVar.f9576a;
                            j15 = j17;
                        } else if (j17 == j15) {
                            long j18 = cVar.f9576a;
                            if (j18 > j14) {
                                j14 = j18;
                            }
                        }
                        it = it2;
                        j10 = j16;
                        zC = z14;
                    }
                    z12 = zC;
                    j3 = j10;
                    List listG = g(list);
                    if (!listG.isEmpty()) {
                        if (jArr.length > 1) {
                            jArr[0] = j15;
                            jArr[1] = j14;
                        }
                        boolean z15 = iIntValue2 == 0;
                        List listJ = j(D(iIntValue, z15 ? (int) jLongValue : 0, str, listG, z15));
                        if (listJ != null && !((ArrayList) listJ).isEmpty()) {
                            return listJ;
                        }
                        v8.d.j("UploadBatchAssembler", "prepareNrByGroupInternal all batches filtered by quota, appId=" + str);
                    }
                }
                i9 = i10 + 1;
                c6 = c;
                c10 = c4;
                j10 = j3;
                j4 = j2;
                zC = z12;
            } else {
                long j19 = j4;
                if (aVarI.f7545a == AppServerDirectiveStore$DirectiveType.BACKOFF) {
                    u(aVarI.c);
                }
                StringBuilder sbV = androidx.view.e.v("prepareNrByGroup skip blocked appId=", str, ", untilMs=");
                sbV.append(aVarI.f7546b);
                v8.d.j("UploadBatchAssembler", sbV.toString());
                tVar.getClass();
                long[] jArr3 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.p(tVar, str, iIntValue2, jLongValue, j19, j10, z10, zC, iArr, 1));
                if (jArr3 == null || jArr3.length < 2) {
                    return null;
                }
                long j20 = jArr3[0];
                long j21 = jArr3[1];
                if (jArr.length > 1) {
                    jArr[0] = j20;
                    jArr[1] = j21;
                }
                z12 = zC;
                j2 = j20;
                j3 = j21;
            }
            c = 0;
            c4 = 1;
            i9 = i10 + 1;
            c6 = c;
            c10 = c4;
            j10 = j3;
            j4 = j2;
            zC = z12;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x0339  */
    /* JADX WARN: Code duplicated, block: B:122:0x0354  */
    /* JADX WARN: Code duplicated, block: B:135:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0218 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01db  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x021c  */
    /* JADX WARN: Code duplicated, block: B:84:0x022d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0233  */
    /* JADX WARN: Code duplicated, block: B:88:0x0243 A[ADDED_TO_REGION] */
    public List r(boolean z10, long[] jArr, long[] jArr2, boolean z11) {
        int i9;
        String str;
        com.oplus.drs.core.upload.d dVarI;
        long j2;
        long j3;
        boolean zC;
        int[] iArr;
        HashSet hashSetK;
        long j4;
        long j10;
        int i10;
        int i11;
        List listJ;
        Object[] objArr;
        String str2;
        nd.b bVar;
        com.oplus.drs.core.upload.a aVarI;
        List list;
        long[] jArr3;
        int i12;
        char c = 0;
        long j11 = jArr2.length > 0 ? jArr2[0] : 0L;
        int i13 = 1;
        long j12 = jArr2.length > 1 ? jArr2[1] : 0L;
        com.oplus.drs.core.upload.gate.n nVar = (com.oplus.drs.core.upload.gate.n) this.c;
        boolean zC2 = nVar.f7606a.c();
        int[] iArr2 = z11 ? new int[]{2, 1} : new int[]{2};
        HashSet hashSetK2 = k();
        int i14 = 0;
        while (true) {
            com.oplus.drs.core.db.service.t tVar = (com.oplus.drs.core.db.service.t) this.f716a;
            nd.b bVar2 = (nd.b) this.f717b;
            if (i14 < 100) {
                tVar.getClass();
                str = "UploadBatchAssembler";
                int i15 = i14;
                Object[] objArr2 = (Object[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.l(tVar, j11, j12, z10, zC2, hashSetK2, iArr2, 0));
                if (objArr2 == null) {
                    i9 = i13;
                } else {
                    String str3 = (String) objArr2[c];
                    int iIntValue = ((Integer) objArr2[i13]).intValue();
                    long j13 = j12;
                    long jLongValue = ((Long) objArr2[2]).longValue();
                    com.oplus.drs.core.upload.a aVarI2 = bVar2 == null ? com.oplus.drs.core.upload.a.f7544e : bVar2.i(str3);
                    boolean z12 = o9.e.z(str3);
                    if (!aVarI2.a() || z12) {
                        List list2 = (List) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.m(tVar, str3, jLongValue, j11, j13, z10, zC2, iArr2, 0));
                        if (list2 == null || list2.isEmpty()) {
                            tVar.getClass();
                            long[] jArr4 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.m(tVar, str3, jLongValue, j11, j13, z10, zC2, iArr2, 1));
                            if (jArr4 == null || jArr4.length < 2) {
                                i9 = 1;
                            } else {
                                long j14 = jArr4[0];
                                i12 = 1;
                                long j15 = jArr4[1];
                                E(jArr2, j14, j15);
                                j12 = j15;
                                j11 = j14;
                            }
                        } else {
                            long[] jArrN = n(list2, j11, j13);
                            List listG = g(list2);
                            if (!listG.isEmpty()) {
                                E(jArr2, jArrN[0], jArrN[1]);
                                dVarI = i(new com.oplus.drs.core.upload.d(str3, iIntValue, listG, true, (int) jLongValue, UploadBatchAssembler$ProtocolType.TRACK));
                                if (dVarI != null) {
                                    i9 = 1;
                                    if (dVarI != null) {
                                        ArrayList arrayList = new ArrayList(i9);
                                        arrayList.add(dVarI);
                                        return arrayList;
                                    }
                                    if (jArr.length > 0) {
                                        j2 = jArr[0];
                                    } else {
                                        j2 = 0;
                                    }
                                    if (jArr.length > i9) {
                                        j3 = jArr[i9];
                                    } else {
                                        j3 = 0;
                                    }
                                    zC = nVar.f7606a.c();
                                    if (z11) {
                                        iArr = new int[2];
                                        iArr[0] = 2;
                                        iArr[i9] = i9;
                                    } else {
                                        iArr = new int[i9];
                                        iArr[0] = 2;
                                    }
                                    hashSetK = k();
                                    j4 = j2;
                                    j10 = j3;
                                    i10 = 100;
                                    i11 = 0;
                                    while (true) {
                                        if (i11 < i10) {
                                            tVar.getClass();
                                            objArr = (Object[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.l(tVar, j4, j10, z10, zC, hashSetK, iArr, 1));
                                            if (objArr != null) {
                                                str2 = (String) objArr[0];
                                                int iIntValue2 = ((Integer) objArr[1]).intValue();
                                                if (bVar2 == null) {
                                                    aVarI = com.oplus.drs.core.upload.a.f7544e;
                                                    bVar = bVar2;
                                                } else {
                                                    bVar = bVar2;
                                                    aVarI = bVar.i(str2);
                                                }
                                                boolean z13 = o9.e.z(str2);
                                                if (aVarI.a() || z13) {
                                                    bVar2 = bVar;
                                                    list = (List) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.n(tVar, str2, j4, j10, z10, zC, iArr, 0));
                                                    if (list != null || list.isEmpty()) {
                                                        hashSetK = hashSetK;
                                                        iArr = iArr;
                                                        long j16 = j10;
                                                        tVar.getClass();
                                                        jArr3 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.n(tVar, str2, j4, j16, z10, zC, iArr, 1));
                                                        if (jArr3 == null && jArr3.length >= 2) {
                                                            j4 = jArr3[0];
                                                            j10 = jArr3[1];
                                                            E(jArr, j4, j10);
                                                            i11++;
                                                            iArr = iArr;
                                                            hashSetK = hashSetK;
                                                            i10 = 100;
                                                        }
                                                    } else {
                                                        long[] jArrN2 = n(list, j4, j10);
                                                        List listG2 = g(list);
                                                        if (!listG2.isEmpty()) {
                                                            E(jArr, jArrN2[0], jArrN2[1]);
                                                            listJ = j(D(iIntValue2, 0, str2, listG2, false));
                                                            if (listJ != null && !((ArrayList) listJ).isEmpty()) {
                                                                break;
                                                            }
                                                            v8.d.j(str, "prepareRtNormalPriority all batches filtered by quota, appId=" + str2);
                                                        }
                                                        j10 = j10;
                                                        i11++;
                                                        iArr = iArr;
                                                        hashSetK = hashSetK;
                                                        i10 = 100;
                                                    }
                                                } else {
                                                    bVar2 = bVar;
                                                    if (aVarI.f7545a == AppServerDirectiveStore$DirectiveType.BACKOFF) {
                                                        u(aVarI.c);
                                                    }
                                                    v8.d.j(str, "prepareRtNormalPriority skip blocked appId=" + str2);
                                                    tVar.getClass();
                                                    long[] jArr5 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.n(tVar, str2, j4, j10, z10, zC, iArr, 1));
                                                    if (jArr5 != null && jArr5.length >= 2) {
                                                        j4 = jArr5[0];
                                                        j10 = jArr5[1];
                                                        E(jArr, j4, j10);
                                                        hashSetK = hashSetK;
                                                        iArr = iArr;
                                                        i11++;
                                                        iArr = iArr;
                                                        hashSetK = hashSetK;
                                                        i10 = 100;
                                                    }
                                                }
                                            }
                                        }
                                        listJ = null;
                                        break;
                                    }
                                    if (listJ != null || listJ.isEmpty()) {
                                        return null;
                                    }
                                    return listJ;
                                }
                                v8.d.j(str, "prepareRtHighPriority skip quota-limited appId=" + str3);
                            }
                            j12 = j13;
                            i12 = 1;
                        }
                        i14 = i15 + 1;
                        i13 = i12;
                        c = 0;
                    } else {
                        if (aVarI2.f7545a == AppServerDirectiveStore$DirectiveType.BACKOFF) {
                            u(aVarI2.c);
                        }
                        v8.d.j(str, "prepareRtHighPriority skip blocked appId=" + str3);
                        tVar.getClass();
                        long[] jArr6 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.m(tVar, str3, jLongValue, j11, j13, z10, zC2, iArr2, 1));
                        if (jArr6 == null || jArr6.length < 2) {
                            dVarI = null;
                            i9 = 1;
                            if (dVarI != null) {
                                ArrayList arrayList2 = new ArrayList(i9);
                                arrayList2.add(dVarI);
                                return arrayList2;
                            }
                            if (jArr.length > 0) {
                                j2 = jArr[0];
                            } else {
                                j2 = 0;
                            }
                            if (jArr.length > i9) {
                                j3 = jArr[i9];
                            } else {
                                j3 = 0;
                            }
                            zC = nVar.f7606a.c();
                            if (z11) {
                                iArr = new int[2];
                                iArr[0] = 2;
                                iArr[i9] = i9;
                            } else {
                                iArr = new int[i9];
                                iArr[0] = 2;
                            }
                            hashSetK = k();
                            j4 = j2;
                            j10 = j3;
                            i10 = 100;
                            i11 = 0;
                            while (true) {
                                if (i11 < i10) {
                                    tVar.getClass();
                                    objArr = (Object[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.l(tVar, j4, j10, z10, zC, hashSetK, iArr, 1));
                                    if (objArr != null) {
                                        str2 = (String) objArr[0];
                                        int iIntValue3 = ((Integer) objArr[1]).intValue();
                                        if (bVar2 == null) {
                                            aVarI = com.oplus.drs.core.upload.a.f7544e;
                                            bVar = bVar2;
                                        } else {
                                            bVar = bVar2;
                                            aVarI = bVar.i(str2);
                                        }
                                        boolean z14 = o9.e.z(str2);
                                        if (aVarI.a()) {
                                        }
                                        bVar2 = bVar;
                                        list = (List) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.n(tVar, str2, j4, j10, z10, zC, iArr, 0));
                                        if (list != null) {
                                        }
                                        hashSetK = hashSetK;
                                        iArr = iArr;
                                        long j17 = j10;
                                        tVar.getClass();
                                        jArr3 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.n(tVar, str2, j4, j17, z10, zC, iArr, 1));
                                        if (jArr3 == null) {
                                        }
                                    }
                                }
                                listJ = null;
                                i11++;
                                iArr = iArr;
                                hashSetK = hashSetK;
                                i10 = 100;
                            }
                            if (listJ != null) {
                            }
                            return null;
                        }
                        long j18 = jArr6[0];
                        long j19 = jArr6[1];
                        E(jArr2, j18, j19);
                        j11 = j18;
                        j12 = j19;
                        i12 = 1;
                        i14 = i15 + 1;
                        i13 = i12;
                        c = 0;
                    }
                }
            } else {
                i9 = i13;
                str = "UploadBatchAssembler";
            }
            dVarI = null;
            if (dVarI != null) {
                ArrayList arrayList3 = new ArrayList(i9);
                arrayList3.add(dVarI);
                return arrayList3;
            }
            if (jArr.length > 0) {
                j2 = jArr[0];
            } else {
                j2 = 0;
            }
            if (jArr.length > i9) {
                j3 = jArr[i9];
            } else {
                j3 = 0;
            }
            zC = nVar.f7606a.c();
            if (z11) {
                iArr = new int[2];
                iArr[0] = 2;
                iArr[i9] = i9;
            } else {
                iArr = new int[i9];
                iArr[0] = 2;
            }
            hashSetK = k();
            j4 = j2;
            j10 = j3;
            i10 = 100;
            i11 = 0;
            while (true) {
                if (i11 < i10) {
                    tVar.getClass();
                    objArr = (Object[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.l(tVar, j4, j10, z10, zC, hashSetK, iArr, 1));
                    if (objArr != null) {
                        str2 = (String) objArr[0];
                        int iIntValue4 = ((Integer) objArr[1]).intValue();
                        if (bVar2 == null) {
                            aVarI = com.oplus.drs.core.upload.a.f7544e;
                            bVar = bVar2;
                        } else {
                            bVar = bVar2;
                            aVarI = bVar.i(str2);
                        }
                        boolean z15 = o9.e.z(str2);
                        if (aVarI.a()) {
                        }
                        bVar2 = bVar;
                        list = (List) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.n(tVar, str2, j4, j10, z10, zC, iArr, 0));
                        if (list != null) {
                        }
                        hashSetK = hashSetK;
                        iArr = iArr;
                        long j110 = j10;
                        tVar.getClass();
                        jArr3 = (long[]) com.oplus.drs.core.db.service.t.m(new com.oplus.drs.core.db.service.n(tVar, str2, j4, j110, z10, zC, iArr, 1));
                        if (jArr3 == null) {
                        }
                    }
                }
                listJ = null;
                i11++;
                iArr = iArr;
                hashSetK = hashSetK;
                i10 = 100;
            }
            if (listJ != null) {
            }
            return null;
        }
    }

    public j8.b s() throws GeneralSecurityException, IOException {
        int i9 = 3;
        try {
            d7.b bVar = (d7.b) this.d;
            if (bVar != null) {
                try {
                    j7.d2 d2Var = (j7.d2) fa.j.w((a8.d) this.f716a, bVar).f8911b;
                    com.google.crypto.tink.shaded.protobuf.d0 d0Var = (com.google.crypto.tink.shaded.protobuf.d0) d2Var.d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
                    d0Var.d();
                    com.google.crypto.tink.shaded.protobuf.d0.f(d0Var.f6817b, d2Var);
                    return new j8.b((j7.a2) d0Var, i9);
                } catch (InvalidProtocolBufferException | GeneralSecurityException e3) {
                    Log.w("s", "cannot decrypt keyset: ", e3);
                }
            }
            j7.d2 d2VarT = j7.d2.t(((a8.d) this.f716a).x(), com.google.crypto.tink.shaded.protobuf.x.a());
            if (d2VarT.p() <= 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            com.google.crypto.tink.shaded.protobuf.d0 d0Var2 = (com.google.crypto.tink.shaded.protobuf.d0) d2VarT.d(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
            d0Var2.d();
            com.google.crypto.tink.shaded.protobuf.d0.f(d0Var2.f6817b, d2VarT);
            return new j8.b((j7.a2) d0Var2, i9);
        } catch (FileNotFoundException e10) {
            Log.w("s", "keyset not found, will generate a new one", e10);
            if (((c7.f) this.f718e) == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            j7.a2 a2VarS = j7.d2.s();
            j8.b bVar2 = new j8.b(a2VarS, i9);
            c7.f fVar = (c7.f) this.f718e;
            synchronized (bVar2) {
                j7.w1 w1Var = fVar.f2747a;
                synchronized (bVar2) {
                    j7.c2 c2VarR = bVar2.r(w1Var);
                    a2VarS.d();
                    j7.d2.n((j7.d2) a2VarS.f6817b, c2VarR);
                    int iQ = c7.p.a((j7.d2) bVar2.m().f8911b).o().q();
                    synchronized (bVar2) {
                        for (int i10 = 0; i10 < ((j7.d2) ((j7.a2) bVar2.f10401b).f6817b).p(); i10++) {
                            try {
                                j7.c2 c2VarO = ((j7.d2) ((j7.a2) bVar2.f10401b).f6817b).o(i10);
                                if (c2VarO.r() == iQ) {
                                    if (!c2VarO.t().equals(KeyStatusType.ENABLED)) {
                                        throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + iQ);
                                    }
                                    j7.a2 a2Var = (j7.a2) bVar2.f10401b;
                                    a2Var.d();
                                    j7.d2.m((j7.d2) a2Var.f6817b, iQ);
                                    if (((d7.b) this.d) != null) {
                                        fa.j jVarM = bVar2.m();
                                        aa.g gVar = (aa.g) this.f717b;
                                        d7.b bVar3 = (d7.b) this.d;
                                        j7.d2 d2Var2 = (j7.d2) jVarM.f8911b;
                                        byte[] bArrA = bVar3.a(d2Var2.b(), new byte[0]);
                                        try {
                                            if (!j7.d2.t(bVar3.b(bArrA, new byte[0]), com.google.crypto.tink.shaded.protobuf.x.a()).equals(d2Var2)) {
                                                throw new GeneralSecurityException("cannot encrypt keyset");
                                            }
                                            j7.i1 i1VarP = j7.j1.p();
                                            ByteString byteStringCopyFrom = ByteString.copyFrom(bArrA);
                                            i1VarP.d();
                                            j7.j1.m((j7.j1) i1VarP.f6817b, byteStringCopyFrom);
                                            j7.i2 i2VarA = c7.p.a(d2Var2);
                                            i1VarP.d();
                                            j7.j1.n((j7.j1) i1VarP.f6817b, i2VarA);
                                            j7.j1 j1Var = (j7.j1) i1VarP.b();
                                            gVar.getClass();
                                            if (!((SharedPreferences.Editor) gVar.f195b).putString((String) gVar.c, hg.c.m(j1Var.b())).commit()) {
                                                throw new IOException("Failed to write to SharedPreferences");
                                            }
                                        } catch (InvalidProtocolBufferException unused) {
                                            throw new GeneralSecurityException("invalid keyset, corrupted key material");
                                        }
                                    } else {
                                        fa.j jVarM2 = bVar2.m();
                                        aa.g gVar2 = (aa.g) this.f717b;
                                        j7.d2 d2Var3 = (j7.d2) jVarM2.f8911b;
                                        gVar2.getClass();
                                        if (!((SharedPreferences.Editor) gVar2.f195b).putString((String) gVar2.c, hg.c.m(d2Var3.b())).commit()) {
                                            throw new IOException("Failed to write to SharedPreferences");
                                        }
                                    }
                                    return bVar2;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        throw new GeneralSecurityException("key not found: " + iQ);
                    }
                }
            }
        }
    }

    public d7.b t() throws KeyStoreException {
        g7.a aVar = new g7.a();
        boolean zC = aVar.c((String) this.c);
        if (!zC) {
            try {
                g7.a.a((String) this.c);
            } catch (GeneralSecurityException | ProviderException e3) {
                Log.w("s", "cannot use Android Keystore, it'll be disabled", e3);
                return null;
            }
        }
        try {
            return aVar.b((String) this.c);
        } catch (GeneralSecurityException | ProviderException e10) {
            if (zC) {
                throw new KeyStoreException(dc.a.u("the master key ", (String) this.c, " exists but is unusable"), e10);
            }
            Log.w("s", "cannot use Android Keystore, it'll be disabled", e10);
            return null;
        }
    }

    public void u(long j2) {
        if (j2 <= 0) {
            return;
        }
        ThreadLocal threadLocal = (ThreadLocal) this.f718e;
        Long l4 = (Long) threadLocal.get();
        if (l4 == null || l4.longValue() <= 0 || j2 < l4.longValue()) {
            threadLocal.set(Long.valueOf(j2));
        }
    }

    public void v(h5.b bVar) {
        this.d = bVar;
    }

    public void w(h5.b bVar) {
        this.f719f = bVar;
    }

    public void x(ImmutableList immutableList) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) immutableList);
        if (immutableListCopyOf == null) {
            throw new NullPointerException("Null networkTransport");
        }
        this.f716a = immutableListCopyOf;
    }

    public void y(h5.b bVar) {
        this.f717b = bVar;
    }

    public c0(int i9) {
        switch (i9) {
            case 2:
                this.f716a = null;
                this.f717b = null;
                this.c = null;
                this.d = null;
                this.f718e = null;
                break;
            default:
                this.f716a = new int[]{R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};
                this.f717b = new int[]{R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.c = new int[]{R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};
                this.d = new int[]{R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};
                this.f718e = new int[]{R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};
                this.f719f = new int[]{R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};
                break;
        }
    }
}
