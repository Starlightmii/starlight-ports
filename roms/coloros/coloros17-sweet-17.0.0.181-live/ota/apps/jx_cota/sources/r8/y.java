package r8;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.viewpager.widget.ViewPager;
import i0.i1;
import i0.u0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.commons.lang3.StringUtils;
import ta.z0;
import x4.r0;

/* JADX INFO: loaded from: classes.dex */
public final class y implements g.a, i0.u, r4.b, com.bumptech.glide.load.data.d {
    public static volatile y d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8692c;

    public /* synthetic */ y(int i7, Object obj, Object obj2) {
        this.f8690a = i7;
        this.f8692c = obj;
        this.f8691b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    public static String b(String str) {
        String strC;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!TextUtils.isEmpty("cota")) {
            c2.d dVarA = c2.b.a();
            try {
                try {
                    strC = dVarA.c(str);
                    c2.b.d(dVarA);
                } catch (Exception e10) {
                    g0.b("EncrypteUtils", "Encryption failed: " + e10.getMessage());
                    c2.b.d(dVarA);
                    strC = "";
                }
                if (TextUtils.isEmpty(strC)) {
                    return "";
                }
                return strC;
            } catch (Throwable th) {
                c2.b.d(dVarA);
                throw th;
            }
        }
        g0.a("EncrypteUtils", "Unable to encrypt due to lack of parameters");
        strC = "";
        if (TextUtils.isEmpty(strC)) {
            return "";
        }
        return strC;
    }

    public static String f() {
        String strE = "";
        if (TextUtils.isEmpty("cota")) {
            g0.a("EncrypteUtils", "Unable to get cipherInfo due to lack of parameters");
            return "";
        }
        c2.d dVarA = c2.b.a();
        try {
            dVarA.c("data");
            strE = dVarA.e("cota_encrypted_transmission");
            g0.d("EncrypteUtils", "getCipherInfo complete");
            return strE;
        } catch (Exception unused) {
            g0.d("EncrypteUtils", "getCipherInfo failed");
            return strE;
        } finally {
            c2.b.d(dVarA);
        }
    }

    public static y g(Context context) {
        if (d == null) {
            synchronized (y.class) {
                try {
                    if (d == null) {
                        y yVar = new y(0, false);
                        yVar.f8691b = "";
                        yVar.f8692c = context;
                        d = yVar;
                        k(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static Rect h(Rect rect, Rect rect2) {
        return new Rect(rect.left - rect2.left, rect.top - rect2.top, rect.right + rect2.right, rect.bottom + rect2.bottom);
    }

    public static void k(Context context) {
        ArrayList arrayList = new ArrayList();
        j2.f fVar = new j2.f();
        fVar.f6451b = 2;
        fVar.f6450a = j2.d.AES_GCM_NOPADDING_256;
        fVar.d = true;
        fVar.f6452c = 86400;
        arrayList.add(fVar);
        ArrayMap arrayMap = new ArrayMap();
        String strR = x1.b0.r(context.getContentResolver(), "com.oplus.cota.cota_biz_name");
        if (TextUtils.isEmpty("cota") || TextUtils.isEmpty(strR)) {
            g0.a("EncrypteUtils", "Unable to init crypto due to lack of parameters");
            return;
        }
        arrayMap.put("cota", strR);
        j2.b bVar = new j2.b(context);
        bVar.f6442c = arrayList;
        bVar.f6441b = arrayMap;
        j2.b bVar2 = new j2.b(bVar);
        AtomicBoolean atomicBoolean = c2.b.f2657c;
        if (!atomicBoolean.get()) {
            c2.b bVarC = c2.b.c();
            synchronized (bVarC) {
                try {
                    if (bVarC.f2658a == null) {
                        bVarC.f2658a = new e2.b(bVar2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            atomicBoolean.set(true);
        }
        g0.a("EncrypteUtils", "init crypto finish");
    }

    public void a(String str, j2.g gVar) {
        synchronized (this.f8691b) {
            ((ConcurrentHashMap) this.f8692c).put(str + gVar.f6453a, gVar);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(Exception exc) {
        z2.d0 d0Var = (z2.d0) this.f8692c;
        d3.r rVar = (d3.r) this.f8691b;
        d3.r rVar2 = d0Var.f10923f;
        if (rVar2 == null || rVar2 != rVar) {
            return;
        }
        z2.d0 d0Var2 = (z2.d0) this.f8692c;
        d3.r rVar3 = (d3.r) this.f8691b;
        z2.j jVar = d0Var2.f10920b;
        z2.d dVar = d0Var2.f10924g;
        com.bumptech.glide.load.data.e eVar = rVar3.f5398c;
        jVar.c(dVar, exc, eVar, eVar.e());
    }

    @Override // com.bumptech.glide.load.data.d
    public void d(Object obj) {
        z2.d0 d0Var = (z2.d0) this.f8692c;
        d3.r rVar = (d3.r) this.f8691b;
        d3.r rVar2 = d0Var.f10923f;
        if (rVar2 == null || rVar2 != rVar) {
            return;
        }
        z2.d0 d0Var2 = (z2.d0) this.f8692c;
        d3.r rVar3 = (d3.r) this.f8691b;
        z2.l lVar = d0Var2.f10919a.f10938p;
        if (obj != null && lVar.a(rVar3.f5398c.e())) {
            d0Var2.f10922e = obj;
            d0Var2.f10920b.l(2);
        } else {
            z2.j jVar = d0Var2.f10920b;
            x2.f fVar = rVar3.f5396a;
            com.bumptech.glide.load.data.e eVar = rVar3.f5398c;
            jVar.a(fVar, obj, eVar, eVar.e(), d0Var2.f10924g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y e(r0 r0Var, x4.i0 i0Var) {
        if (r0Var instanceof x4.h0) {
            ((x4.h0) r0Var).a(i0Var);
            return this;
        }
        if (r0Var instanceof x4.g0) {
            com.coui.appcompat.progressbar.q qVar = (com.coui.appcompat.progressbar.q) this.f8691b;
            x4.g0 g0Var = (x4.g0) r0Var;
            if (!g0Var.getPopupMenuRuleEnabled()) {
                w4.a.c("PopupMenuRuleExecutor", "Skip disabled rule " + g0Var);
                return this;
            }
            y yVar = (y) qVar.f3684b;
            if (((StringBuilder) yVar.f8692c) == null) {
                yVar.f8692c = new StringBuilder();
            }
            int type = g0Var.getType();
            if (type == 0) {
                ((StringBuilder) yVar.f8692c).append("#TYPE_WINDOW: display frame: ");
                ((StringBuilder) yVar.f8692c).append(g0Var.getDisplayFrame());
                ((StringBuilder) yVar.f8692c).append(" rule: ");
                ((StringBuilder) yVar.f8692c).append(g0Var);
                if (g0Var instanceof View) {
                    ((StringBuilder) yVar.f8692c).append(" parent: ");
                    ((StringBuilder) yVar.f8692c).append(((View) g0Var).getParent());
                }
                ((StringBuilder) yVar.f8692c).append(StringUtils.LF);
            } else if (type == 1) {
                ((StringBuilder) yVar.f8692c).append("#TYPE_ANCHOR: display frame: ");
                ((StringBuilder) yVar.f8692c).append(g0Var.getDisplayFrame());
                ((StringBuilder) yVar.f8692c).append(" outsets: ");
                ((StringBuilder) yVar.f8692c).append(g0Var.getOutsets());
                ((StringBuilder) yVar.f8692c).append(" rule: ");
                ((StringBuilder) yVar.f8692c).append(g0Var);
                if (g0Var instanceof View) {
                    ((StringBuilder) yVar.f8692c).append(" parent: ");
                    ((StringBuilder) yVar.f8692c).append(((View) g0Var).getParent());
                }
                ((StringBuilder) yVar.f8692c).append(StringUtils.LF);
            } else if (type == 2) {
                Rect rectH = h(g0Var.getDisplayFrame(), g0Var.getOutsets());
                int barrierDirection = g0Var.getBarrierDirection();
                if (barrierDirection == -1) {
                    ((StringBuilder) yVar.f8692c).append("#BARRIER_GONE:");
                } else if (barrierDirection == 0) {
                    ((StringBuilder) yVar.f8692c).append("#BARRIER_FROM_LEFT:");
                } else if (barrierDirection == 1) {
                    ((StringBuilder) yVar.f8692c).append("#BARRIER_FROM_TOP:");
                } else if (barrierDirection == 2) {
                    ((StringBuilder) yVar.f8692c).append("#BARRIER_FROM_RIGHT:");
                } else if (barrierDirection == 3) {
                    ((StringBuilder) yVar.f8692c).append("#BARRIER_FROM_BOTTOM:");
                } else if (barrierDirection == 4) {
                    ((StringBuilder) yVar.f8692c).append("#BARRIER_WINDOW:");
                }
                ((StringBuilder) yVar.f8692c).append("old domain window barrier:");
                ((StringBuilder) yVar.f8692c).append(i0Var.j);
                ((StringBuilder) yVar.f8692c).append(" barrier:");
                ((StringBuilder) yVar.f8692c).append(rectH);
                ((StringBuilder) yVar.f8692c).append(" domain window:");
                ((StringBuilder) yVar.f8692c).append(i0Var.f10542b);
                ((StringBuilder) yVar.f8692c).append(" rule: ");
                ((StringBuilder) yVar.f8692c).append(g0Var);
                if (g0Var instanceof View) {
                    ((StringBuilder) yVar.f8692c).append(" parent: ");
                    ((StringBuilder) yVar.f8692c).append(((View) g0Var).getParent());
                }
                ((StringBuilder) yVar.f8692c).append(StringUtils.LF);
            } else if (type == 3) {
                ((StringBuilder) yVar.f8692c).append("#TYPE_SUBMENU_ANCHOR: display frame: ");
                ((StringBuilder) yVar.f8692c).append(g0Var.getDisplayFrame());
                ((StringBuilder) yVar.f8692c).append(" rule: ");
                ((StringBuilder) yVar.f8692c).append(g0Var);
                if (g0Var instanceof View) {
                    ((StringBuilder) yVar.f8692c).append(" parent: ");
                    ((StringBuilder) yVar.f8692c).append(((View) g0Var).getParent());
                }
                ((StringBuilder) yVar.f8692c).append(StringUtils.LF);
            }
            int type2 = g0Var.getType();
            if (type2 == 0) {
                i0Var.f10542b.set(g0Var.getDisplayFrame());
            } else {
                if (type2 == 1) {
                    i0Var.f10543c.set(g0Var.getDisplayFrame());
                    i0Var.f10548i.set(g0Var.getOutsets());
                    return this;
                }
                if (type2 == 2) {
                    Rect rectH2 = h(g0Var.getDisplayFrame(), g0Var.getOutsets());
                    if (rectH2.left < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier left < 0 !!");
                        rectH2.left = 0;
                    }
                    if (rectH2.top < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier top < 0 !!");
                        rectH2.top = 0;
                    }
                    if (rectH2.right < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier right < 0 !!");
                        rectH2.right = 0;
                    }
                    if (rectH2.bottom < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier bottom < 0 !!");
                        rectH2.bottom = 0;
                    }
                    int barrierDirection2 = g0Var.getBarrierDirection();
                    if (barrierDirection2 == 0) {
                        Rect rect = i0Var.j;
                        rect.left = Math.max(rect.left, rectH2.right - i0Var.f10542b.left);
                        return this;
                    }
                    if (barrierDirection2 == 1) {
                        Rect rect2 = i0Var.j;
                        rect2.top = Math.max(rect2.top, rectH2.bottom - i0Var.f10542b.top);
                        return this;
                    }
                    if (barrierDirection2 == 2) {
                        Rect rect3 = i0Var.j;
                        rect3.right = Math.max(rect3.right, i0Var.f10542b.right - rectH2.left);
                        return this;
                    }
                    if (barrierDirection2 == 3) {
                        Rect rect4 = i0Var.j;
                        rect4.bottom = Math.max(rect4.bottom, i0Var.f10542b.bottom - rectH2.top);
                        return this;
                    }
                    if (barrierDirection2 == 4) {
                        Rect rect5 = i0Var.j;
                        int i7 = rect5.left;
                        int i10 = rectH2.left;
                        Rect rect6 = i0Var.f10542b;
                        rect5.left = Math.max(i7, i10 - rect6.left);
                        Rect rect7 = i0Var.j;
                        rect7.top = Math.max(rect7.top, rectH2.top - rect6.top);
                        rect7.right = Math.max(rect7.right, rect6.right - rectH2.right);
                        rect7.bottom = Math.max(rect7.bottom, rect6.bottom - rectH2.bottom);
                        return this;
                    }
                } else if (type2 == 3) {
                    i0Var.f10547h.set(g0Var.getDisplayFrame());
                    return this;
                }
            }
        }
        return this;
    }

    public boolean equals(Object obj) {
        switch (this.f8690a) {
            case 7:
                if (!(obj instanceof h0.b)) {
                    return false;
                }
                h0.b bVar = (h0.b) obj;
                Object obj2 = bVar.f6115a;
                String str = (String) this.f8691b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                String str2 = (String) this.f8692c;
                Object obj3 = bVar.f6116b;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f8690a) {
            case 7:
                String str = (String) this.f8691b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = (String) this.f8692c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    public j2.g i(String str) {
        synchronized (this.f8691b) {
            try {
                if (!((ConcurrentHashMap) this.f8692c).containsKey(str + "cota_encrypted_transmission")) {
                    return null;
                }
                return (j2.g) ((ConcurrentHashMap) this.f8692c).get(str + "cota_encrypted_transmission");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object j(aa.f fVar) {
        Object objG;
        Object obj = this.f8692c;
        n1.c cVar = va.c.d;
        if (obj != cVar) {
            return Boolean.TRUE;
        }
        va.f fVar2 = (va.f) this.f8691b;
        Object objG2 = fVar2.g();
        this.f8692c = objG2;
        if (objG2 != cVar) {
            return Boolean.TRUE;
        }
        ta.d dVarF = ta.t.f(x1.j.i(fVar));
        va.a aVar = new va.a(this, dVarF);
        do {
            ReentrantLock reentrantLock = fVar2.d;
            reentrantLock.lock();
            try {
                boolean zE = fVar2.e(aVar);
                reentrantLock.unlock();
                if (zE) {
                    dVarF.o(new z0(aVar, fVar2));
                } else {
                    objG = fVar2.g();
                    this.f8692c = objG;
                }
                return dVarF.l();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } while (objG == cVar);
        dVarF.s(Boolean.TRUE, dVarF.f9488c, null);
        return dVarF.l();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.appcompat.app.p, java.lang.Object] */
    public void l(g.b bVar) {
        androidx.emoji2.text.t tVar = (androidx.emoji2.text.t) this.f8691b;
        ((ActionMode.Callback) tVar.f1413b).onDestroyActionMode(tVar.b(bVar));
        androidx.appcompat.app.l0 l0Var = (androidx.appcompat.app.l0) this.f8692c;
        if (l0Var.f394u != null) {
            l0Var.j.getDecorView().removeCallbacks(l0Var.f395v);
        }
        if (l0Var.f393t != null) {
            u0 u0Var = l0Var.f396w;
            if (u0Var != null) {
                u0Var.b();
            }
            u0 u0VarA = i0.o0.a(l0Var.f393t);
            u0VarA.a(0.0f);
            l0Var.f396w = u0VarA;
            u0VarA.d(new androidx.appcompat.app.y(2, this));
        }
        l0Var.f385l.onSupportActionModeFinished(l0Var.f392s);
        l0Var.f392s = null;
        ViewGroup viewGroup = l0Var.f398y;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.d0.c(viewGroup);
        l0Var.E();
    }

    public boolean m(g.b bVar, Menu menu) {
        ViewGroup viewGroup = ((androidx.appcompat.app.l0) this.f8692c).f398y;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.d0.c(viewGroup);
        androidx.emoji2.text.t tVar = (androidx.emoji2.text.t) this.f8691b;
        g.f fVarB = tVar.b(bVar);
        l.l lVar = (l.l) tVar.f1415e;
        Menu menuWrapperICS = (Menu) lVar.getOrDefault(menu, null);
        if (menuWrapperICS == null) {
            menuWrapperICS = new MenuWrapperICS((Context) tVar.f1414c, (c0.a) menu);
            lVar.put(menu, menuWrapperICS);
        }
        return ((ActionMode.Callback) tVar.f1413b).onPrepareActionMode(fVarB, menuWrapperICS);
    }

    public void n(String str) {
        b3.b bVar;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f8691b).get(str);
                s3.g.c(obj, "Argument must not be null");
                bVar = (b3.b) obj;
                int i7 = bVar.f2524b;
                if (i7 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + bVar.f2524b);
                }
                int i10 = i7 - 1;
                bVar.f2524b = i10;
                if (i10 == 0) {
                    b3.b bVar2 = (b3.b) ((HashMap) this.f8691b).remove(str);
                    if (!bVar2.equals(bVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + bVar + ", but actually removed: " + bVar2 + ", safeKey: " + str);
                    }
                    n1.d dVar = (n1.d) this.f8692c;
                    synchronized (((ArrayDeque) dVar.f7224b)) {
                        if (((ArrayDeque) dVar.f7224b).size() < 10) {
                            ((ArrayDeque) dVar.f7224b).offer(bVar2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bVar.f2523a.unlock();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x010b A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:49:0x0101, B:51:0x010b, B:54:0x0118), top: B:63:0x0101 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean o(String str) {
        boolean zE;
        s1.b bVarL;
        String strN = "";
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty("cota")) {
            try {
                s1.e eVarF = s1.a.f(str);
                if (eVarF != null) {
                    String strN2 = eVarF.containsKey("dataSignature") ? eVarF.n("dataSignature") : "";
                    strN = eVarF.containsKey("guidSha256") ? eVarF.n("guidSha256") : "";
                    if (!TextUtils.isEmpty(strN2) && !strN2.equals("null") && !TextUtils.isEmpty(strN)) {
                        eVarF.remove("dataSignature");
                        if (eVarF.containsKey("guidSha256")) {
                            strN = eVarF.n("guidSha256");
                        }
                        if (eVarF.containsKey("moduleList") && (bVarL = eVarF.l("moduleList")) != null) {
                            for (int i7 = 0; i7 < bVarL.f8777i.size(); i7++) {
                                s1.e eVarK = bVarL.k(i7);
                                if (eVarK != null && eVarK.containsKey("multiLangAppNames")) {
                                    eVarK.remove("multiLangAppNames");
                                }
                            }
                        }
                        String strJ = s1.a.j(eVarF, x1.o0.MapSortField);
                        g0.b("EncrypteUtils", "originData: " + strJ);
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        if (messageDigest != null) {
                            Charset charset = StandardCharsets.UTF_8;
                            messageDigest.update(strJ.getBytes(charset));
                            zE = c2.b.e(c2.b.b(), Base64.encodeToString(messageDigest.digest(), 0).trim().getBytes(charset), Base64.decode(strN2, 2));
                        }
                    }
                }
            } catch (Exception e10) {
                z2.i.a(e10, new StringBuilder("failed to verify signature: "), "EncrypteUtils");
            }
            if (zE) {
                g0.b("EncrypteUtils", "Verify signature passed.");
                synchronized (y.class) {
                    try {
                        if (TextUtils.isEmpty((String) this.f8691b)) {
                            this.f8691b = v1.h.f((Context) this.f8692c);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!strN.equals((String) this.f8691b)) {
                    g0.b("EncrypteUtils", "Verify deviceId failed.");
                    return false;
                }
            } else {
                g0.b("EncrypteUtils", "Verify signature failed.");
            }
            return zE;
        }
        g0.a("EncrypteUtils", "Unable to verify due to lack of parameters");
        zE = false;
        if (zE) {
            g0.b("EncrypteUtils", "Verify signature passed.");
            synchronized (y.class) {
                if (TextUtils.isEmpty((String) this.f8691b)) {
                    this.f8691b = v1.h.f((Context) this.f8692c);
                }
                if (!strN.equals((String) this.f8691b)) {
                    g0.b("EncrypteUtils", "Verify deviceId failed.");
                    return false;
                }
            }
        } else {
            g0.b("EncrypteUtils", "Verify signature failed.");
        }
        return zE;
    }

    @Override // i0.u
    public i1 onApplyWindowInsets(View view, i1 i1Var) {
        i1 i1VarF = i0.o0.f(view, i1Var);
        if (i1VarF.f6318a.k()) {
            return i1VarF;
        }
        int iB = i1VarF.b();
        Rect rect = (Rect) this.f8691b;
        rect.left = iB;
        rect.top = i1VarF.d();
        rect.right = i1VarF.c();
        rect.bottom = i1VarF.a();
        ViewPager viewPager = (ViewPager) this.f8692c;
        int childCount = viewPager.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            i1 i1VarB = i0.o0.b(viewPager.getChildAt(i7), i1VarF);
            rect.left = Math.min(i1VarB.b(), rect.left);
            rect.top = Math.min(i1VarB.d(), rect.top);
            rect.right = Math.min(i1VarB.c(), rect.right);
            rect.bottom = Math.min(i1VarB.a(), rect.bottom);
        }
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        i0.z0 z0Var = new i0.z0(i1VarF);
        z0Var.c(a0.f.a(i10, i11, i12, i13));
        return z0Var.b();
    }

    public String toString() {
        switch (this.f8690a) {
            case 7:
                StringBuilder sb = new StringBuilder("Pair{");
                sb.append(this.f8691b);
                sb.append(StringUtils.SPACE);
                sb.append(this.f8692c);
                sb.append("}");
                return sb.toString();
            case 8:
            default:
                return super.toString();
            case 9:
                String string = "[ ";
                if (((n.g) this.f8691b) != null) {
                    for (int i7 = 0; i7 < 9; i7++) {
                        StringBuilder sbA = n.f.a(string);
                        sbA.append(((n.g) this.f8691b).f7203h[i7]);
                        sbA.append(StringUtils.SPACE);
                        string = sbA.toString();
                    }
                }
                StringBuilder sbB = n.f.b(string, "] ");
                sbB.append((n.g) this.f8691b);
                return sbB.toString();
        }
    }

    public /* synthetic */ y(int i7, boolean z10) {
        this.f8690a = i7;
    }

    public y(byte[] bArr, byte[] bArr2) {
        this.f8690a = 8;
        this.f8691b = bArr;
        this.f8692c = bArr2;
    }

    public y(int i7) {
        this.f8690a = i7;
        switch (i7) {
            case 5:
                this.f8691b = new Object();
                this.f8692c = new ConcurrentHashMap();
                break;
            case 14:
                this.f8691b = new com.coui.appcompat.progressbar.q(16, this);
                break;
            default:
                this.f8691b = new HashMap();
                this.f8692c = new n1.d(3);
                break;
        }
    }

    public y(n.e eVar) {
        this.f8690a = 9;
        this.f8692c = eVar;
    }

    public y(EditText editText) {
        this.f8690a = 12;
        this.f8691b = editText;
        s0.h hVar = new s0.h(editText);
        this.f8692c = hVar;
        editText.addTextChangedListener(hVar);
        if (s0.a.f8750b == null) {
            synchronized (s0.a.f8749a) {
                try {
                    if (s0.a.f8750b == null) {
                        s0.a aVar = new s0.a();
                        try {
                            s0.a.f8751c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, s0.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        s0.a.f8750b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(s0.a.f8750b);
    }

    public y(ViewPager viewPager) {
        this.f8690a = 4;
        this.f8692c = viewPager;
        this.f8691b = new Rect();
    }

    public y(Window window) {
        this.f8690a = 6;
        this.f8691b = window.getInsetsController();
        this.f8692c = window;
    }

    public y(va.f fVar) {
        this.f8690a = 13;
        this.f8691b = fVar;
        this.f8692c = va.c.d;
    }
}
