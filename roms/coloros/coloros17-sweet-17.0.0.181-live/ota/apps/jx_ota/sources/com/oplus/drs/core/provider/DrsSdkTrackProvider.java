package com.oplus.drs.core.provider;

import a.a;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import b9.e;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.base.ntp.b;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import hg.k;
import java.util.concurrent.atomic.AtomicLong;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public class DrsSdkTrackProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f7505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicLong f7506b;

    static {
        Uri.parse("content://com.oplus.framework.network.drs.sdk.track/track");
        Uri.parse("content://com.oplus.framework.network.drs.sdk.track/trackRt");
        f7505a = Uri.parse("content://com.oplus.framework.network.drs.sdk.track/support");
        f7506b = new AtomicLong(0L);
    }

    public static Bundle a(String str, Bundle bundle) {
        String string;
        boolean z10;
        int i9;
        int i10 = 0;
        String string2 = "";
        if (bundle != null) {
            string = bundle.getString("appId");
            int i11 = bundle.getInt(DrsTrackProvider.ARG_EVENT_VERSION, 0);
            i9 = bundle.getInt(DrsTrackProvider.ARG_SAMPLE_VERSION, 0);
            string2 = bundle.getString("duid", "");
            z10 = bundle.getBoolean(DrsTrackProvider.ARG_FORCE_FULL, false);
            i10 = i11;
        } else {
            string = null;
            z10 = false;
            i9 = 0;
        }
        if (!TextUtils.isEmpty(string)) {
            str = string;
        }
        String strB = k.b(str, i10, i9, string2, z10);
        Bundle bundle2 = new Bundle();
        bundle2.putString(DrsTrackProvider.BUNDLE_KEY_RESPONSE, strB);
        return bundle2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        byte b4;
        long jCurrentTimeMillis;
        int iIntValue;
        long jIncrementAndGet = f7506b.incrementAndGet();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            switch (str) {
                case "getServerTime":
                    b4 = 2;
                    break;
                case "getSwitchConfig":
                    b4 = 1;
                    break;
                case "support":
                    b4 = 0;
                    break;
                case "reportException":
                    b4 = 5;
                    break;
                case "getIpcFreq":
                    b4 = 3;
                    break;
                case "getEventRules":
                    b4 = 4;
                    break;
                default:
                    b4 = -1;
                    break;
            }
            if (b4 == 0) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("support", true);
                bundle2.putInt(Fields.VERSION_CODE, 1);
                return bundle2;
            }
            if (b4 == 1) {
                d.e("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call getSwitchConfig, pkg=" + str2);
                Bundle bundleB = a.B(str2, bundle);
                d.j("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call getSwitchConfig done, pkg=" + str2 + ", hasResult=true, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                return bundleB;
            }
            if (b4 == 2) {
                try {
                    jCurrentTimeMillis = ((Long) b.f7378a.b().first).longValue();
                } catch (Throwable unused) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString(DrsTrackProvider.BUNDLE_KEY_RESPONSE, String.valueOf(jCurrentTimeMillis));
                return bundle3;
            }
            if (b4 == 3) {
                try {
                    e eVar = x8.b.c;
                    MinCommonConfig minCommonConfig = eVar != null ? eVar.f2627g : null;
                    iIntValue = minCommonConfig != null ? minCommonConfig.getIpcFreq().intValue() : 0;
                } catch (Throwable th) {
                    d.d(5, "MetaConfigProviderDelegate", "handleGetIpcFreq failed", th);
                }
                Bundle bundle4 = new Bundle();
                bundle4.putString(DrsTrackProvider.BUNDLE_KEY_RESPONSE, iIntValue > 0 ? String.valueOf(iIntValue) : "");
                return bundle4;
            }
            if (b4 == 4) {
                String string = bundle != null ? bundle.getString("appId") : str2;
                d.e("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call getEventRules, appId=" + string);
                Bundle bundleA = a(str2, bundle);
                d.j("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call getEventRules done, appId=" + string + ", hasResult=true, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                return bundleA;
            }
            if (b4 != 5) {
                d.k("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] unsupported method=" + str);
                return null;
            }
            d.e("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call reportException");
            Bundle bundleZ = v6.a.z(bundle);
            d.e("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call reportException done, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
            return bundleZ;
            d.d(5, "DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call exception, method=" + str + ", costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis2), th);
            return null;
        } catch (Throwable th2) {
            d.d(5, "DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] call exception, method=" + str + ", costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis2), th2);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        String callingPackage;
        long jIncrementAndGet = f7506b.incrementAndGet();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String lastPathSegment = uri.getLastPathSegment();
        int callingPid = Binder.getCallingPid();
        try {
            callingPackage = getCallingPackage();
            if (TextUtils.isEmpty(callingPackage)) {
                callingPackage = null;
            }
        } catch (Throwable unused) {
        }
        if ("support".equals(lastPathSegment)) {
            return f7505a;
        }
        if (contentValues == null) {
            d.k("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] insert null values, path=" + lastPathSegment);
            return null;
        }
        byte[] asByteArray = contentValues.getAsByteArray(Constants.BODY);
        String asString = contentValues.getAsString("requestId");
        if (asByteArray == null || asByteArray.length == 0) {
            d.k("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] insert empty body, path=" + lastPathSegment);
            return null;
        }
        try {
            if ("track".equals(lastPathSegment)) {
                s4.a.i(asString, callingPackage, asByteArray);
            } else {
                if (!"trackRt".equals(lastPathSegment)) {
                    d.k("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] unsupported path=" + lastPathSegment);
                    return null;
                }
                s4.a.j(asString, callingPackage, asByteArray);
            }
            d.j("DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] insert ok, path=" + lastPathSegment + ", bodyLen=" + asByteArray.length + ", callingPid=" + callingPid + ", callingPkg=" + callingPackage + ", reqId=" + asString + ", costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return uri;
        } catch (IllegalStateException e3) {
            StringBuilder sbK = dc.a.k("[#", jIncrementAndGet, "] flow-controlled: ");
            sbK.append(e3.getMessage());
            d.k("DrsSdkTrackProvider", sbK.toString());
            throw e3;
        } catch (Throwable th) {
            d.d(5, "DrsSdkTrackProvider", "[#" + jIncrementAndGet + "] insert exception, path=" + lastPathSegment + ", return null to keep SDK DB rows for retry", th);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        d.j("DrsSdkTrackProvider", "onCreate: pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", authority=com.oplus.framework.network.drs.sdk.track, versionCode=1");
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
