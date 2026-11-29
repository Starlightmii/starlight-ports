package o3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.appcompat.widget.c0;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import n7.d;
import p3.e;
import p3.g;
import p3.h;
import p3.i;
import p3.j;
import p3.l;
import p3.m;
import p3.o;
import p3.p;
import p3.q;
import p3.r;
import p3.s;
import p3.t;
import r3.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j8.c f11989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f11990b;
    public final Context c;
    public final URL d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x3.a f11991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x3.a f11992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11993g;

    public c(Context context, x3.a aVar, x3.a aVar2) {
        d dVar = new d();
        p3.c cVar = p3.c.f12512a;
        dVar.a(p.class, cVar);
        dVar.a(i.class, cVar);
        p3.f fVar = p3.f.f12522a;
        dVar.a(s.class, fVar);
        dVar.a(m.class, fVar);
        p3.d dVar2 = p3.d.f12514a;
        dVar.a(q.class, dVar2);
        dVar.a(j.class, dVar2);
        p3.b bVar = p3.b.f12501a;
        dVar.a(p3.a.class, bVar);
        dVar.a(h.class, bVar);
        e eVar = e.f12516a;
        dVar.a(r.class, eVar);
        dVar.a(l.class, eVar);
        g gVar = g.f12528a;
        dVar.a(t.class, gVar);
        dVar.a(o.class, gVar);
        dVar.d = true;
        this.f11989a = new j8.c(dVar);
        this.c = context;
        this.f11990b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(a.c);
        this.f11991e = aVar2;
        this.f11992f = aVar;
        this.f11993g = 40000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e3) {
            throw new IllegalArgumentException(androidx.view.e.D("Invalid url: ", str), e3);
        }
    }

    public final q3.a a(q3.a aVar) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.f11990b.getActiveNetworkInfo();
        c0 c0VarC = aVar.c();
        int i9 = Build.VERSION.SDK_INT;
        HashMap map = (HashMap) c0VarC.f719f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("sdk-version", String.valueOf(i9));
        c0VarC.a("model", Build.MODEL);
        c0VarC.a("hardware", Build.HARDWARE);
        c0VarC.a("device", Build.DEVICE);
        c0VarC.a("product", Build.PRODUCT);
        c0VarC.a("os-uild", Build.ID);
        c0VarC.a("manufacturer", Build.MANUFACTURER);
        c0VarC.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map2 = (HashMap) c0VarC.f719f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("tz-offset", String.valueOf(offset));
        int value = activeNetworkInfo == null ? NetworkConnectionInfo$NetworkType.NONE.getValue() : activeNetworkInfo.getType();
        HashMap map3 = (HashMap) c0VarC.f719f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("net-type", String.valueOf(value));
        int i10 = -1;
        if (activeNetworkInfo == null) {
            subtype = NetworkConnectionInfo$MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = NetworkConnectionInfo$MobileSubtype.COMBINED.getValue();
            } else if (NetworkConnectionInfo$MobileSubtype.forNumber(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = (HashMap) c0VarC.f719f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        c0VarC.a("country", Locale.getDefault().getCountry());
        c0VarC.a("locale", Locale.getDefault().getLanguage());
        Context context = this.c;
        c0VarC.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
        try {
            i10 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Unable to find version code for package", e3);
        }
        c0VarC.a("application_build", Integer.toString(i10));
        return c0VarC.f();
    }
}
