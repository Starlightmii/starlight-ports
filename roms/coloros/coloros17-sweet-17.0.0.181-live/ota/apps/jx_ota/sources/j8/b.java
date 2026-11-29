package j8;

import a0.r;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R$color;
import androidx.appcompat.app.f0;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.c4;
import androidx.core.view.e0;
import androidx.core.view.e1;
import androidx.core.view.l0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import androidx.core.view.w;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;
import c7.o;
import com.coui.appcompat.progressbar.m;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.gson.JsonIOException;
import com.google.gson.internal.i;
import com.heytap.msp.okipc.client.Callback;
import com.heytap.msp.okipc.client.ICall;
import com.heytap.msp.okipc.client.Response;
import com.oplus.anim.network.FileExtension;
import com.oplus.drs.core.db.service.k;
import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import com.oppo.obus.common.configmetadata.core.entity.host.AppHost;
import com.oppo.obus.common.configmetadata.core.enums.Area;
import fa.j;
import g8.e;
import h9.f;
import io.protostuff.p;
import io.protostuff.q;
import io.protostuff.runtime.m0;
import io.protostuff.runtime.n0;
import j7.a2;
import j7.b2;
import j7.c2;
import j7.d2;
import j7.t1;
import j7.w1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import ld.h;
import okio.Segment;
import retrofit2.g;
import retrofit2.s;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements w, r, m, i, e, q, h, retrofit2.e, Callback {
    public static volatile k c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10401b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f10400a = i9;
        this.f10401b = obj;
    }

    public static String h(String str, FileExtension fileExtension, boolean z10) {
        StringBuilder sb2 = new StringBuilder("effective_anim_cache_");
        sb2.append(str.replaceAll("\\W+", ""));
        sb2.append(z10 ? fileExtension.tempExtension() : fileExtension.extension);
        return sb2.toString();
    }

    public static String i(String str, boolean z10, Area area) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        b9.e eVar = x8.b.c;
        String string = area.toString();
        eVar.k(string, str);
        HashMap map = eVar.f2640t;
        AppHost appHost = (AppHost) map.get(str);
        if (appHost == null) {
            com.oplus.drs.core.db.service.i iVar = eVar.f2632l;
            iVar.getClass();
            f fVar = (f) com.oplus.drs.core.db.service.i.h(new com.oplus.drs.core.db.service.h(iVar, str, string, 0));
            if (fVar == null) {
                appHost = null;
            } else {
                appHost = new AppHost();
                appHost.setAppId(str);
                appHost.setBizHost(fVar.c);
                appHost.setTechHost(fVar.d);
                map.put(str, appHost);
            }
        }
        if (appHost == null) {
            return null;
        }
        return z10 ? appHost.getBizHost() : appHost.getTechHost();
    }

    public static String j() {
        k kVar = c;
        if (kVar != null && System.currentTimeMillis() <= kVar.f7431b) {
            return kVar.f7430a;
        }
        return null;
    }

    public static String k(boolean z10, Area area) {
        MinCommonConfig minCommonConfig = x8.b.c.f2627g;
        if (minCommonConfig != null) {
            minCommonConfig.getDefaultHost();
        }
        d.e("DomainSelector", "Using hardcoded fallback domain, area=" + area);
        if (z10) {
            return re.c.k0((String) c9.c.f2883a.get(area.toString().toUpperCase()));
        }
        return re.c.k0((String) c9.c.f2884b.get(area.toString().toUpperCase()));
    }

    public static boolean n(String str, HashSet hashSet) {
        return (str == null || str.isEmpty() || hashSet.contains(str)) ? false : true;
    }

    public static boolean t(int i9, String str) {
        int i10;
        if (i9 >= 100000) {
            return true;
        }
        if (i9 <= 0) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str == null) {
            i10 = 0;
        } else {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            int i11 = length >> 2;
            int i12 = length;
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = i13 << 2;
                int i15 = ((bytes[i14] & 255) | ((bytes[i14 + 3] & 255) << 24) | ((bytes[i14 + 2] & 255) << 16) | ((bytes[i14 + 1] & 255) << 8)) * 1540483477;
                i12 = (i12 * 1540483477) ^ ((i15 ^ (i15 >>> 24)) * 1540483477);
            }
            int i16 = length - (i11 << 2);
            if (i16 != 0) {
                if (i16 >= 3) {
                    i12 ^= bytes[length - 3] << 16;
                }
                if (i16 >= 2) {
                    i12 ^= bytes[length - 2] << 8;
                }
                if (i16 >= 1) {
                    i12 ^= bytes[length - 1];
                }
                i12 *= 1540483477;
            }
            int i17 = ((i12 >>> 13) ^ i12) * 1540483477;
            i10 = i17 ^ (i17 >>> 15);
        }
        return Math.abs(((long) i10) % 100000) < ((long) i9);
    }

    public static int v() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[4];
        int i9 = 0;
        while (i9 == 0) {
            secureRandom.nextBytes(bArr);
            i9 = ((bArr[0] & 127) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        }
        return i9;
    }

    public static void w(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 10 || "0000".equals(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + 3600000;
        k kVar = new k();
        kVar.f7430a = str;
        kVar.f7431b = jCurrentTimeMillis;
        c = kVar;
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // retrofit2.e
    public Object adapt(retrofit2.c cVar) {
        s sVar = (s) cVar;
        g gVar = new g(sVar, 0);
        sVar.k(new j(gVar, 9));
        return gVar;
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    @Override // g8.e
    public d8.e c() {
        ArrayList arrayList = (ArrayList) this.f10401b;
        return ((m8.b) arrayList.get(0)).c() ? new d8.j(arrayList, 1) : new d8.m(arrayList);
    }

    @Override // io.protostuff.q
    public void d(io.protostuff.b bVar, Object obj) {
        ((m0) obj).f10090a = io.protostuff.runtime.b.i(bVar, this, (n0) this.f10401b);
    }

    @Override // g8.e
    public List e() {
        return (ArrayList) this.f10401b;
    }

    @Override // io.protostuff.q
    public void f(p pVar, Object obj) {
        io.protostuff.runtime.b.l(pVar, obj, (n0) this.f10401b);
    }

    @Override // g8.e
    public boolean g() {
        ArrayList arrayList = (ArrayList) this.f10401b;
        return arrayList.size() == 1 && ((m8.b) arrayList.get(0)).c();
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        throw new JsonIOException((String) this.f10401b);
    }

    public synchronized j m() {
        d2 d2Var;
        d2Var = (d2) ((a2) this.f10401b).b();
        if (d2Var.p() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        return new j(d2Var, 3);
    }

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }

    public synchronized boolean o(int i9) {
        Iterator it = Collections.unmodifiableList(((d2) ((a2) this.f10401b).f6817b).q()).iterator();
        while (it.hasNext()) {
            if (((c2) it.next()).r() == i9) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.view.w
    public n1 onApplyWindowInsets(View view, n1 n1Var) {
        boolean z10;
        n1 n1VarB;
        boolean z11;
        int iD = n1Var.d();
        f0 f0Var = (f0) this.f10401b;
        f0Var.getClass();
        int iD2 = n1Var.d();
        ActionBarContextView actionBarContextView = f0Var.f449z;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) f0Var.f449z.getLayoutParams();
            boolean z12 = true;
            if (f0Var.f449z.isShown()) {
                if (f0Var.f433g0 == null) {
                    f0Var.f433g0 = new Rect();
                    f0Var.f435h0 = new Rect();
                }
                Rect rect = f0Var.f433g0;
                Rect rect2 = f0Var.f435h0;
                rect.set(n1Var.b(), n1Var.d(), n1Var.c(), n1Var.a());
                ViewGroup viewGroup = f0Var.E;
                Method method = c4.f722a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e3) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e3);
                    }
                }
                int i9 = rect.top;
                int i10 = rect.left;
                int i11 = rect.right;
                ViewGroup viewGroup2 = f0Var.E;
                WeakHashMap weakHashMap = t0.f1408a;
                n1 n1VarA = l0.a(viewGroup2);
                int iB = n1VarA == null ? 0 : n1VarA.b();
                int iC = n1VarA == null ? 0 : n1VarA.c();
                if (marginLayoutParams.topMargin == i9 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i9;
                    marginLayoutParams.leftMargin = i10;
                    marginLayoutParams.rightMargin = i11;
                    z11 = true;
                }
                Context context = f0Var.f436i;
                if (i9 <= 0 || f0Var.G != null) {
                    View view2 = f0Var.G;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i12 = marginLayoutParams2.height;
                        int i13 = marginLayoutParams.topMargin;
                        if (i12 != i13 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i13;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            f0Var.G.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    f0Var.G = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    f0Var.E.addView(f0Var.G, -1, layoutParams);
                }
                View view4 = f0Var.G;
                z12 = view4 != null;
                if (z12 && view4.getVisibility() != 0) {
                    View view5 = f0Var.G;
                    view5.setBackgroundColor((e0.g(view5) & Segment.SIZE) != 0 ? r.d.a(context, R$color.abc_decor_view_status_guard_light) : r.d.a(context, R$color.abc_decor_view_status_guard));
                }
                if (!f0Var.L && z12) {
                    iD2 = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                f0Var.f449z.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = f0Var.G;
        if (view6 != null) {
            view6.setVisibility(z10 ? 0 : 8);
        }
        if (iD != iD2) {
            int iB2 = n1Var.b();
            int iC2 = n1Var.c();
            int iA = n1Var.a();
            e1 e1Var = new e1(n1Var);
            e1Var.d(u.c.a(iB2, iD2, iC2, iA));
            n1VarB = e1Var.b();
        } else {
            n1VarB = n1Var;
        }
        return t0.f(view, n1VarB);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c7  */
    @Override // com.heytap.msp.okipc.client.Callback
    public void onFailure(ICall iCall, Throwable th) {
        String lowerCase;
        ya.c cVar;
        int i9;
        com.google.android.material.datepicker.c cVar2 = (com.google.android.material.datepicker.c) this.f10401b;
        Handler handler = ((ya.c) cVar2.f5505g).f13672l;
        if (handler != null) {
            handler.removeCallbacks((ya.b) cVar2.c);
        }
        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_UploadStrategyManager", "IPC track failed, code=%s, msg=%s", th, 0, "");
        ((ya.c) cVar2.f5505g).getClass();
        ya.c.c((ya.c) cVar2.f5505g, (ArrayList) cVar2.f5503e, ((ArrayList) cVar2.f5504f).size(), "IPC track failed: code=0, msg=");
        ya.c cVar3 = (ya.c) cVar2.f5505g;
        IpcFailoverManager.a(cVar3.f13665e, cVar3.f13669i, "IPC track failed: code=0, msg=");
        ((ya.c) cVar2.f5505g).getClass();
        if (th != null) {
            String lowerCase2 = String.valueOf(th).toLowerCase();
            if (lowerCase2.contains("transaction too large") || lowerCase2.contains("failed binder transaction") || lowerCase2.contains("ashmem") || lowerCase2.contains("parcel")) {
                cVar = (ya.c) cVar2.f5505g;
                i9 = cVar.d;
                if (i9 > 307200) {
                    int iMax = Math.max(i9 - 307200, 307200);
                    cVar.d = iMax;
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "IPC body limit degraded: %s -> %s", null, Integer.valueOf(i9), Integer.valueOf(iMax));
                }
            } else {
                lowerCase = "".toLowerCase();
                if (lowerCase.contains("transaction too large") || lowerCase.contains("binder") || lowerCase.contains("parcel")) {
                    cVar = (ya.c) cVar2.f5505g;
                    i9 = cVar.d;
                    if (i9 > 307200) {
                        int iMax2 = Math.max(i9 - 307200, 307200);
                        cVar.d = iMax2;
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "IPC body limit degraded: %s -> %s", null, Integer.valueOf(i9), Integer.valueOf(iMax2));
                    }
                }
            }
        } else {
            lowerCase = "".toLowerCase();
            if (lowerCase.contains("transaction too large")) {
                cVar = (ya.c) cVar2.f5505g;
                i9 = cVar.d;
                if (i9 > 307200) {
                    int iMax3 = Math.max(i9 - 307200, 307200);
                    cVar.d = iMax3;
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "IPC body limit degraded: %s -> %s", null, Integer.valueOf(i9), Integer.valueOf(iMax3));
                }
            } else {
                cVar = (ya.c) cVar2.f5505g;
                i9 = cVar.d;
                if (i9 > 307200) {
                    int iMax4 = Math.max(i9 - 307200, 307200);
                    cVar.d = iMax4;
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_UploadStrategyManager", "IPC body limit degraded: %s -> %s", null, Integer.valueOf(i9), Integer.valueOf(iMax4));
                }
            }
        }
        ((ya.c) cVar2.f5505g).f13673m.compareAndSet(true, false);
        ((ya.c) cVar2.f5505g).f13674n.set(false);
        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_UploadStrategyManager", "schedule next ipc try due to last ipc failed.", new Object[0]);
        ((ya.c) cVar2.f5505g).e();
    }

    @Override // com.heytap.msp.okipc.client.Callback
    public void onResponse(ICall iCall, Response response) {
        ((com.google.android.material.datepicker.c) this.f10401b).c(response != null ? (String) response.body : null);
    }

    public void p(String str) {
        w9.a aVar = (w9.a) this.f10401b;
        aVar.getClass();
        if (str == null || str.isEmpty() || ((Long) ((ConcurrentHashMap) aVar.f13533a).remove(str)) == null) {
            return;
        }
        d.j("DomainHealth", "Domain manually restored");
        d.h("DomainHealth", "Domain manually restored: ".concat(str));
    }

    @Override // a0.r
    public boolean perform(View view, a0.j jVar) {
        switch (this.f10400a) {
            case 2:
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = (ViewPager2) ((jc.i) this.f10401b).d;
                if (viewPager2.x) {
                    viewPager2.c(currentItem);
                }
                return true;
            default:
                DrawerLayout drawerLayout = (DrawerLayout) this.f10401b;
                drawerLayout.getClass();
                if (!DrawerLayout.j(view) || drawerLayout.g(view) == 2) {
                    return false;
                }
                drawerLayout.b(view);
                return true;
        }
    }

    public void q(String str) {
        w9.a aVar = (w9.a) this.f10401b;
        aVar.getClass();
        if (str == null || str.isEmpty()) {
            return;
        }
        ((ConcurrentHashMap) aVar.f13533a).put(str, Long.valueOf(System.currentTimeMillis() + 3600000));
        d.k("DomainHealth", "Domain marked unavailable, cooldown=3600s");
        String strU = dc.a.u("Domain marked unavailable: ", str, ", cooldown=3600s");
        if (d.b()) {
            d.d(4, "DomainHealth", strU, null);
        }
    }

    public synchronized c2 r(w1 w1Var) {
        t1 t1VarE;
        int iV;
        try {
            t1VarE = o.e(w1Var);
            synchronized (this) {
                iV = v();
                while (o(iV)) {
                    iV = v();
                }
            }
            return (c2) b2VarV.b();
        } catch (Throwable th) {
            throw th;
        }
        OutputPrefixType outputPrefixTypeQ = w1Var.q();
        if (outputPrefixTypeQ == OutputPrefixType.UNKNOWN_PREFIX) {
            outputPrefixTypeQ = OutputPrefixType.TINK;
        }
        b2 b2VarV = c2.v();
        b2VarV.d();
        c2.m((c2) b2VarV.f6817b, t1VarE);
        b2VarV.d();
        c2.p((c2) b2VarV.f6817b, iV);
        KeyStatusType keyStatusType = KeyStatusType.ENABLED;
        b2VarV.d();
        c2.o((c2) b2VarV.f6817b, keyStatusType);
        b2VarV.d();
        c2.n((c2) b2VarV.f6817b, outputPrefixTypeQ);
        return (c2) b2VarV.b();
    }

    @Override // retrofit2.e
    public Type responseType() {
        return (Type) this.f10401b;
    }

    public File s() {
        androidx.emoji2.text.m mVar = (androidx.emoji2.text.m) this.f10401b;
        mVar.getClass();
        File file = new File(mVar.f1568a.getCacheDir(), "anim_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    public androidx.appcompat.app.i u(h9.c cVar) {
        h9.d dVarC;
        Boolean bool;
        boolean zT;
        if (cVar == null) {
            d.i("DRS-IngestLogic", "process: record is null");
            return new androidx.appcompat.app.i((Object) null, -1003);
        }
        d.e("DRS-IngestLogic", "ingest.process triplet, " + cVar.a());
        long j2 = cVar.f9577b;
        if (j2 == 865432 || j2 == 868984) {
            d.j("DRS-IngestLogic", "ingest.reconciliation, triplet " + cVar.a() + ", eventKeyLong=" + cVar.f9577b);
            cVar.f9591r = 0;
            cVar.f9589p = 0;
            if (cVar.f9587n == 0) {
                cVar.f9587n = 1;
            }
            return new androidx.appcompat.app.i(cVar, 0);
        }
        String str = cVar.f9584k;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = cVar.f9582i;
        if (zIsEmpty) {
            dVarC = null;
        } else {
            String str3 = cVar.f9585l;
            if (TextUtils.isEmpty(str3)) {
                dVarC = null;
            } else {
                dVarC = ((com.oplus.drs.core.db.service.i) this.f10401b).c(str2, str, str3);
            }
        }
        if (dVarC == null) {
            d.j("DRS-IngestLogic", "ingest.no_rule, triplet " + cVar.a());
            cVar.f9591r = 1;
            cVar.f9589p = 0;
            return new androidx.appcompat.app.i(cVar, 1);
        }
        i6.e.i(cVar, dVarC, true);
        int i9 = 4;
        if (dVarC.f9603i != 4) {
            d.k("DRS-IngestLogic", "ingest.rule_not_online_drop, triplet " + cVar.a() + ", status=" + dVarC.f9603i);
            return new androidx.appcompat.app.i((Object) null, -1001);
        }
        if (cVar.f9577b <= 0) {
            long j3 = dVarC.f9598b;
            if (j3 > 0) {
                cVar.f9577b = j3;
            }
        }
        if (TextUtils.isEmpty(cVar.f9596w)) {
            String strJ = j();
            if (!TextUtils.isEmpty(strJ)) {
                cVar.f9596w = strJ;
            }
        } else {
            w(cVar.f9596w);
        }
        try {
            a9.b bVarQ = o9.e.q(str2);
            bool = (bVarQ != null && bVarQ.d == 0) ? Boolean.TRUE : null;
        } catch (Throwable unused) {
        }
        if (bool != null) {
            zT = bool.booleanValue();
        } else {
            zT = t(dVarC.f9604j, cVar.f9596w);
        }
        if (!zT) {
            d.e("DRS-IngestLogic", "ingest.sampled_out, triplet " + cVar.a());
            return new androidx.appcompat.app.i((Object) null, -1002);
        }
        int i10 = dVarC.f9602h;
        cVar.f9589p = i10;
        cVar.f9586m = dVarC.f9600f;
        cVar.f9587n = dVarC.f9601g;
        cVar.f9588o = dVarC.f9599e;
        cVar.f9591r = 0;
        int i11 = cVar.f9595v;
        boolean z10 = i10 == 4 || i10 == 5;
        boolean z11 = i11 == 1;
        if (!z10) {
            i9 = z11 ? 1 : 2;
        } else if (z11) {
            i9 = 3;
        }
        cVar.f9595v = i9;
        if ("page_visit".equals(str) && cVar.f9595v == 2) {
            cVar.f9595v = 5;
        }
        i6.e.i(cVar, dVarC, false);
        d.e("DRS-IngestLogic", "ingest.accepted, triplet " + cVar.a());
        return new androidx.appcompat.app.i(cVar, 0);
    }

    public File x(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(s(), h(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                while (true) {
                    int i9 = inputStream.read(bArr);
                    if (i9 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i9);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    public b() {
        this.f10400a = 14;
        if (w9.a.f13532b == null) {
            synchronized (w9.a.class) {
                try {
                    if (w9.a.f13532b == null) {
                        w9.a.f13532b = new w9.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f10401b = w9.a.f13532b;
    }

    public b(com.oplus.drs.core.db.service.i iVar, te.a aVar, i6.e eVar) {
        this.f10400a = 6;
        if (iVar != null) {
            this.f10401b = iVar;
            return;
        }
        throw new IllegalArgumentException("ConfigRepository must not be null for IngestLogic");
    }
}
