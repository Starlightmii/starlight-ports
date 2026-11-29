package t8;

import android.R;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.f0;
import androidx.emoji2.text.o;
import androidx.emoji2.text.p;
import androidx.emoji2.text.s;
import androidx.emoji2.text.t;
import androidx.emoji2.text.x;
import androidx.lifecycle.p0;
import androidx.lifecycle.t0;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import androidx.lifecycle.y0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.s1;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.manager.m;
import com.coui.appcompat.baseview.base.COUIBaseActivity;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.coui.appcompat.progressbar.q;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.util.networkmonitor.bean.NetworkState;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import g3.w;
import h0.d;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import k2.c;
import l9.g;
import m2.b;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p.f;
import r8.g0;
import r8.m0;
import x1.b0;
import x2.i;
import x4.j;
import x4.k;
import x4.l;
import x4.u0;
import y8.e;
import z2.n;
import z2.r;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l3.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f9421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static a f9422f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9425c;
    public Object d;

    public /* synthetic */ a(int i7) {
        this.f9423a = i7;
    }

    private final void G() {
    }

    private final void H() {
    }

    public static void b(a aVar, NetworkState networkState) {
        Iterator it = ((ConcurrentHashMap) aVar.f9425c).entrySet().iterator();
        while (it.hasNext()) {
            v8.a aVar2 = (v8.a) ((Map.Entry) it.next()).getValue();
            if (aVar2 != null) {
                try {
                    for (NetworkState networkState2 : aVar2.f9875c) {
                        if (networkState2 == networkState) {
                            aVar2.f9873a.invoke(aVar2.f9874b, networkState);
                            break;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    g0.b("NetworkMonitor >>> : ", "invokeMethod " + e10.getMessage());
                } catch (InvocationTargetException e11) {
                    g0.b("NetworkMonitor >>> : ", "invokeMethod " + e11.getMessage());
                }
            }
        }
    }

    public static boolean h(Editable editable, KeyEvent keyEvent, boolean z10) {
        x[] xVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (xVarArr = (x[]) editable.getSpans(selectionStart, selectionEnd, x.class)) != null && xVarArr.length > 0) {
                for (x xVar : xVarArr) {
                    int spanStart = editable.getSpanStart(xVar);
                    int spanEnd = editable.getSpanEnd(xVar);
                    if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static a m() {
        if (f9421e == null) {
            synchronized (a.class) {
                try {
                    if (f9421e == null) {
                        a aVar = new a(0);
                        aVar.f9425c = new ConcurrentHashMap();
                        new f0(4, aVar);
                        aVar.d = new m(1, aVar);
                        f9421e = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f9421e;
    }

    public int A(String str, String str2, b bVar) throws c {
        if (str == null) {
            throw new c("Missing available url");
        }
        Response responseA = null;
        try {
            try {
                responseA = t2.a.a(str, str2);
                int iZ = z(responseA, bVar);
                responseA.close();
                return iZ;
            } catch (c2.c | CertificateException | c | JSONException e10) {
                t2.b.b("CertUpgradeManager", "post parseResponse error. " + e10);
                if (responseA == null) {
                    return -1;
                }
                responseA.close();
                return -1;
            } catch (IOException e11) {
                t2.b.b("CertUpgradeManager", "post execute fail: ".concat(e11.getClass().getName()));
                if (responseA == null) {
                    return -1;
                }
                responseA.close();
                return -1;
            }
        } catch (Throwable th) {
            if (responseA != null) {
                responseA.close();
            }
            throw th;
        }
    }

    public void B(Call$Callback call$Callback, boolean z10) {
        ArrayList arrayList = new ArrayList(com.oplus.epona.a.a().f5316b);
        arrayList.add(new x8.a(0));
        arrayList.add(new x8.a(1));
        arrayList.add(new x8.a(3));
        arrayList.add(com.oplus.epona.a.a().f5318e);
        int size = arrayList.size();
        Request request = (Request) this.f9425c;
        if (size > 0) {
            ((x8.a) arrayList.get(0)).a(new e(arrayList, 1, request, call$Callback, z10));
            return;
        }
        call$Callback.onReceive(new com.oplus.epona.Response(request.getComponentName() + "#" + request.getActionName() + " cannot be proceeded"));
    }

    public Object C(CharSequence charSequence, int i7, int i10, int i11, boolean z10, o oVar) {
        int i12;
        char c5;
        p pVar = new p((s) ((t) this.f9425c).d);
        int iCodePointAt = Character.codePointAt(charSequence, i7);
        boolean zC = true;
        int i13 = 0;
        int iCharCount = i7;
        loop0: while (true) {
            i12 = iCharCount;
            while (true) {
                if (iCharCount < i10 && i13 < i11 && zC) {
                    SparseArray sparseArray = pVar.f1400c.f1410a;
                    s sVar = sparseArray == null ? null : (s) sparseArray.get(iCodePointAt);
                    if (pVar.f1398a == 2) {
                        if (sVar != null) {
                            pVar.f1400c = sVar;
                            pVar.f1402f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                pVar.a();
                            } else if (iCodePointAt != 65039) {
                                s sVar2 = pVar.f1400c;
                                if (sVar2.f1411b != null) {
                                    if (pVar.f1402f != 1) {
                                        pVar.d = sVar2;
                                        pVar.a();
                                    } else if (pVar.b()) {
                                        pVar.d = pVar.f1400c;
                                        pVar.a();
                                    } else {
                                        pVar.a();
                                    }
                                    c5 = 3;
                                } else {
                                    pVar.a();
                                }
                            }
                            c5 = 1;
                        }
                        c5 = 2;
                    } else if (sVar == null) {
                        pVar.a();
                        c5 = 1;
                    } else {
                        pVar.f1398a = 2;
                        pVar.f1400c = sVar;
                        pVar.f1402f = 1;
                        c5 = 2;
                    }
                    pVar.f1401e = iCodePointAt;
                    if (c5 == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i12)) + i12;
                        if (iCharCount >= i10) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c5 == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i10) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c5 == 3) {
                        if (!z10 && q(charSequence, i12, iCharCount, pVar.d.f1411b)) {
                            break;
                        }
                        zC = oVar.c(charSequence, i12, iCharCount, pVar.d.f1411b);
                        i13++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (pVar.f1398a == 2 && pVar.f1400c.f1411b != null && ((pVar.f1402f > 1 || pVar.b()) && i13 < i11 && zC && (z10 || !q(charSequence, i12, iCharCount, pVar.f1400c.f1411b)))) {
            oVar.c(charSequence, i12, iCharCount, pVar.f1400c.f1411b);
        }
        return oVar.b();
    }

    public void D(AppCompatActivity appCompatActivity) {
        v8.a aVar;
        Class<?>[] parameterTypes;
        if (((CotaApplication) this.f9424b) == null) {
            throw new NullPointerException("application can not be null,please call the method init(Application application) to add the Application");
        }
        Method[] declaredMethods = appCompatActivity.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                aVar = null;
                break;
            }
            Method method = declaredMethods[i7];
            if (method.getParameterCount() == 1 && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length == 1 && parameterTypes[0].getName().equals(NetworkState.class.getName())) {
                u8.a aVar2 = (u8.a) method.getAnnotation(u8.a.class);
                aVar = new v8.a();
                aVar.f9875c = new NetworkState[]{NetworkState.f5290b, NetworkState.f5289a, NetworkState.f5291c};
                if (aVar2 != null) {
                    aVar.f9875c = aVar2.monitorFilter();
                }
                aVar.f9873a = method;
                aVar.f9874b = appCompatActivity;
                break;
            }
            i7++;
        }
        if (aVar != null) {
            ((ConcurrentHashMap) this.f9425c).put(appCompatActivity, aVar);
        }
    }

    public boolean E(Object obj) {
        if (obj instanceof t3.b) {
            ((t3.b) obj).b().f9369a = true;
        }
        switch (((w6.e) this.f9425c).f10047a) {
            case 26:
                break;
            default:
                ((List) obj).clear();
                break;
        }
        return ((d) this.d).c(obj);
    }

    public void F(f fVar, int i7, int i10, int i11) {
        int i12 = fVar.d0;
        int i13 = fVar.f8028e0;
        fVar.d0 = 0;
        fVar.f8028e0 = 0;
        fVar.P(i10);
        fVar.M(i11);
        if (i12 < 0) {
            fVar.d0 = 0;
        } else {
            fVar.d0 = i12;
        }
        if (i13 < 0) {
            fVar.f8028e0 = 0;
        } else {
            fVar.f8028e0 = i13;
        }
        f fVar2 = (f) this.d;
        fVar2.f8067x0 = i7;
        fVar2.V();
    }

    public void I(f fVar) {
        ArrayList arrayList = (ArrayList) this.f9424b;
        arrayList.clear();
        int size = fVar.f8064u0.size();
        for (int i7 = 0; i7 < size; i7++) {
            p.e eVar = (p.e) fVar.f8064u0.get(i7);
            p.d[] dVarArr = eVar.U;
            p.d dVar = dVarArr[0];
            p.d dVar2 = p.d.f8019c;
            if (dVar == dVar2 || dVarArr[1] == dVar2) {
                arrayList.add(eVar);
            }
        }
        fVar.f8066w0.f8322b = true;
    }

    public int J(b bVar) throws JSONException, c {
        String str = (String) this.f9425c;
        if (str == null) {
            throw new c("Hostname cannot be empty");
        }
        g gVar = (g) this.f9424b;
        if (((String) gVar.f7074b) == null) {
            throw new c("Biz name cannot be empty");
        }
        String strB = t2.a.b(str, "/crypto/cert/upgrade");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biz", (String) gVar.f7074b);
        long j = gVar.f7075c;
        if (j != 0) {
            jSONObject.put("version", Long.valueOf(j));
        }
        t2.b.a("CertUpgradeManager", "upgradeCert start to request " + ((String) gVar.f7074b) + " certificate online.");
        return A(strB, jSONObject.toString(), bVar);
    }

    public void K(b bVar) throws JSONException, c {
        String str = (String) this.f9425c;
        if (str == null) {
            throw new c("Hostname cannot be empty");
        }
        g gVar = (g) this.f9424b;
        if (((String) gVar.f7074b) == null) {
            throw new c("Biz name cannot be empty");
        }
        String strB = t2.a.b(str, "/crypto/cert/fetchByVersion");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biz", (String) gVar.f7074b);
        jSONObject.put("version", Long.valueOf(gVar.f7075c));
        t2.b.a("CertUpgradeManager", "upgradeCertByVersion start to request " + ((String) gVar.f7074b) + " certificate online.");
        A(strB, jSONObject.toString(), bVar);
    }

    @Override // l3.a
    public z a(z zVar, i iVar) {
        Drawable drawable = (Drawable) zVar.get();
        if (drawable instanceof BitmapDrawable) {
            return ((m0) this.f9425c).a(g3.d.b((a3.b) this.f9424b, ((BitmapDrawable) drawable).getBitmap()), iVar);
        }
        if (drawable instanceof k3.c) {
            return ((l3.d) this.d).a(zVar, iVar);
        }
        return null;
    }

    public Object c() {
        Object objA = ((d) this.d).a();
        if (objA == null) {
            objA = ((t3.a) this.f9424b).h();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objA.getClass());
            }
        }
        if (objA instanceof t3.b) {
            ((t3.b) objA).b().f9369a = false;
        }
        return objA;
    }

    public synchronized void d(z2.s sVar, z2.t tVar) {
        z2.a aVar = (z2.a) ((HashMap) this.f9424b).put(sVar, new z2.a(sVar, tVar, (ReferenceQueue) this.f9425c));
        if (aVar != null) {
            aVar.f10893c = null;
            aVar.clear();
        }
    }

    public void e(double d, float f2) {
        int length = ((float[]) this.f9424b).length + 1;
        int iBinarySearch = Arrays.binarySearch((double[]) this.f9425c, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f9425c = Arrays.copyOf((double[]) this.f9425c, length);
        this.f9424b = Arrays.copyOf((float[]) this.f9424b, length);
        this.d = new double[length];
        double[] dArr = (double[]) this.f9425c;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        ((double[]) this.f9425c)[iBinarySearch] = d;
        ((float[]) this.f9424b)[iBinarySearch] = f2;
    }

    public void f(z2.a aVar) {
        z zVar;
        synchronized (this) {
            ((HashMap) this.f9424b).remove(aVar.f10891a);
            if (aVar.f10892b && (zVar = aVar.f10893c) != null) {
                ((n) this.d).e(aVar.f10891a, new z2.t(zVar, true, false, aVar.f10891a, (n) this.d));
            }
        }
    }

    public Bitmap g(BitmapFactory.Options options) {
        switch (this.f9423a) {
            case 9:
                return BitmapFactory.decodeStream(new s3.a(s3.b.c((ByteBuffer) this.f9424b)), null, options);
            case 10:
                w wVar = (w) ((com.bumptech.glide.load.data.i) this.f9424b).f2960b;
                wVar.reset();
                return BitmapFactory.decodeStream(wVar, null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.i) this.d).e().getFileDescriptor(), null, options);
        }
    }

    public com.oplus.epona.Response i() {
        a aVar = (a) this.f9424b;
        if (((AtomicBoolean) this.d).getAndSet(true)) {
            if (r9.a.f8699a) {
                Log.w("Epona->RealCall", "execute has been executed");
            }
            return com.oplus.epona.Response.a();
        }
        try {
            try {
                aVar.getClass();
                q qVar = new q(17, false);
                qVar.f3684b = null;
                B(qVar, false);
                return (com.oplus.epona.Response) qVar.f3684b;
            } catch (Exception e10) {
                r9.a.b("Epona->RealCall", "call has exception:" + e10.toString() + ", message:" + e10.getMessage(), new Object[0]);
                com.oplus.epona.Response response = new com.oplus.epona.Response(e10.getMessage());
                aVar.getClass();
                return response;
            }
        } catch (Throwable th) {
            aVar.getClass();
            throw th;
        }
    }

    public void j(y8.d dVar, boolean z10) {
        synchronized (this) {
            try {
                ((ArrayDeque) this.d).remove(dVar);
                if (!z10) {
                    ((ArrayDeque) this.f9425c).add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            if (((ArrayDeque) this.d).size() >= 64) {
                return;
            }
            if (((ArrayDeque) this.f9425c).isEmpty()) {
                return;
            }
            for (y8.d dVar2 : (ArrayDeque) this.f9425c) {
                ((ArrayDeque) this.d).add(dVar2);
                ((ThreadPoolExecutor) this.f9424b).execute(dVar2);
                ((ArrayDeque) this.f9425c).remove(dVar2);
                if (((ArrayDeque) this.d).size() >= 64) {
                    return;
                }
            }
        }
    }

    public v0 k(Class cls, String str) {
        v0 v0VarF;
        ka.i.e(str, "key");
        z0 z0Var = (z0) this.f9424b;
        z0Var.getClass();
        LinkedHashMap linkedHashMap = z0Var.f1765a;
        v0 v0Var = (v0) linkedHashMap.get(str);
        boolean zIsInstance = cls.isInstance(v0Var);
        y0 y0Var = (y0) this.f9425c;
        if (!zIsInstance) {
            w0.c cVar = new w0.c((w0.b) this.d);
            cVar.f9893a.put(w0.f1757b, str);
            try {
                v0VarF = y0Var.o(cls, cVar);
            } catch (AbstractMethodError unused) {
                v0VarF = y0Var.f(cls);
            }
            ka.i.e(v0VarF, "viewModel");
            v0 v0Var2 = (v0) linkedHashMap.put(str, v0VarF);
            if (v0Var2 != null) {
                v0Var2.b();
            }
            return v0VarF;
        }
        t0 t0Var = y0Var instanceof t0 ? (t0) y0Var : null;
        if (t0Var != null) {
            ka.i.b(v0Var);
            androidx.lifecycle.o oVar = t0Var.d;
            if (oVar != null) {
                z0.d dVar = t0Var.f1741e;
                ka.i.b(dVar);
                p0.a(v0Var, dVar, oVar);
            }
        }
        ka.i.c(v0Var, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return v0Var;
    }

    public ImageHeaderParser$ImageType l() throws Throwable {
        switch (this.f9423a) {
            case 9:
                return b0.u((ArrayList) this.f9425c, s3.b.c((ByteBuffer) this.f9424b));
            case 10:
                w wVar = (w) ((com.bumptech.glide.load.data.i) this.f9424b).f2960b;
                wVar.reset();
                return b0.t((ArrayList) this.d, wVar, (a3.g) this.f9425c);
            default:
                com.bumptech.glide.load.data.i iVar = (com.bumptech.glide.load.data.i) this.d;
                a3.g gVar = (a3.g) this.f9424b;
                ArrayList arrayList = (ArrayList) this.f9425c;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    x2.e eVar = (x2.e) arrayList.get(i7);
                    w wVar2 = null;
                    try {
                        w wVar3 = new w(new FileInputStream(iVar.e().getFileDescriptor()), gVar);
                        try {
                            ImageHeaderParser$ImageType imageHeaderParser$ImageTypeD = eVar.d(wVar3);
                            wVar3.j();
                            iVar.e();
                            if (imageHeaderParser$ImageTypeD != ImageHeaderParser$ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageTypeD;
                            }
                        } catch (Throwable th) {
                            th = th;
                            wVar2 = wVar3;
                            if (wVar2 != null) {
                                wVar2.j();
                            }
                            iVar.e();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public double n(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) this.f9425c, d);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i7 = -iBinarySearch;
        int i10 = i7 - 1;
        float[] fArr = (float[]) this.f9424b;
        float f2 = fArr[i10];
        int i11 = i7 - 2;
        float f10 = fArr[i11];
        double[] dArr = (double[]) this.f9425c;
        double d2 = dArr[i10];
        double d9 = dArr[i11];
        double d10 = ((double) (f2 - f10)) / (d2 - d9);
        return ((((d * d) - (d9 * d9)) * d10) / 2.0d) + ((d - d9) * (((double) f10) - (d10 * d9))) + ((double[]) this.d)[i11];
    }

    public ContentProviderClient o(ContentResolver contentResolver) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        synchronized (this.f9424b) {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.f9425c).get(-100);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(((Uri) this.d).getAuthority());
                    ((ConcurrentHashMap) this.f9425c).put(-100, contentProviderClientAcquireUnstableContentProviderClient);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return contentProviderClientAcquireUnstableContentProviderClient;
    }

    public double p(double d, double d2) {
        return Math.sin((n(d) + d2) * 6.283185307179586d);
    }

    public boolean q(CharSequence charSequence, int i7, int i10, androidx.emoji2.text.w wVar) {
        if ((wVar.f1422c & 3) == 0) {
            androidx.emoji2.text.c cVar = (androidx.emoji2.text.c) this.d;
            r0.a aVarB = wVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarB.d).getShort(iA + aVarB.f6300a);
            }
            cVar.getClass();
            ThreadLocal threadLocal = androidx.emoji2.text.c.f1374b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i7 < i10) {
                sb.append(charSequence.charAt(i7));
                i7++;
            }
            TextPaint textPaint = cVar.f1375a;
            String string = sb.toString();
            int i11 = a0.i.f13a;
            boolean zA = a0.g.a(textPaint, string);
            int i12 = wVar.f1422c & 4;
            wVar.f1422c = zA ? i12 | 2 : i12 | 1;
        }
        return (wVar.f1422c & 3) == 2;
    }

    public boolean r(int i7, androidx.constraintlayout.widget.d dVar, p.e eVar) {
        p.d[] dVarArr = eVar.U;
        p.d dVar2 = dVarArr[0];
        q.b bVar = (q.b) this.f9425c;
        bVar.f8311a = dVar2;
        bVar.f8312b = dVarArr[1];
        bVar.f8313c = eVar.r();
        bVar.d = eVar.l();
        bVar.f8318i = false;
        bVar.j = i7;
        p.d dVar3 = bVar.f8311a;
        p.d dVar4 = p.d.f8019c;
        boolean z10 = dVar3 == dVar4;
        boolean z11 = bVar.f8312b == dVar4;
        boolean z12 = z10 && eVar.Y > 0.0f;
        boolean z13 = z11 && eVar.Y > 0.0f;
        p.d dVar5 = p.d.f8017a;
        int[] iArr = eVar.f8056t;
        if (z12 && iArr[0] == 4) {
            bVar.f8311a = dVar5;
        }
        if (z13 && iArr[1] == 4) {
            bVar.f8312b = dVar5;
        }
        dVar.b(eVar, bVar);
        eVar.P(bVar.f8314e);
        eVar.M(bVar.f8315f);
        eVar.E = bVar.f8317h;
        eVar.J(bVar.f8316g);
        bVar.j = 0;
        return bVar.f8318i;
    }

    public void s() {
        View childAt;
        COUITouchRecyclerView cOUITouchRecyclerView;
        View view;
        l lVar = ((COUIPopupMenuRootView) this.d).f3415s;
        if (lVar != null) {
            j jVar = (j) ((r7.b) lVar).f8510a;
            if (!jVar.f10569v || (cOUITouchRecyclerView = jVar.f10563p) == null) {
                ListView listView = jVar.f10560m;
                if (listView == null || (childAt = listView.getChildAt(0)) == null) {
                    return;
                }
                childAt.performAccessibilityAction(64, null);
                return;
            }
            s1 s1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
            if (s1VarFindViewHolderForAdapterPosition == null || (view = s1VarFindViewHolderForAdapterPosition.itemView) == null) {
                return;
            }
            view.performAccessibilityAction(64, null);
        }
    }

    public void t() {
        l lVar = ((COUIPopupMenuRootView) this.d).f3415s;
        if (lVar != null) {
            j jVar = (j) ((r7.b) lVar).f8510a;
            jVar.M = false;
            jVar.j = null;
            j.m(jVar.f10557i, false);
            jVar.A = 0;
            jVar.B = 0;
            try {
                super/*android.widget.PopupWindow*/.dismiss();
            } catch (IllegalArgumentException e10) {
                w4.a.e("COUIPopupListWindow", "Failed to dismiss popup window, view may be detached: " + e10.getMessage());
            }
        }
    }

    public String toString() {
        switch (this.f9423a) {
            case 16:
                return "pos =" + Arrays.toString((double[]) this.f9425c) + " period=" + Arrays.toString((float[]) this.f9424b);
            default:
                return super.toString();
        }
    }

    public void u() {
        boolean z10;
        l lVar = ((COUIPopupMenuRootView) this.d).f3415s;
        if (lVar != null) {
            j jVar = (j) ((r7.b) lVar).f8510a;
            jVar.M = false;
            boolean z11 = true;
            if (jVar.P) {
                jVar.setTouchable(true);
                jVar.P = false;
                z10 = true;
            } else {
                z10 = false;
            }
            if (jVar.Q) {
                jVar.setFocusable(true);
                jVar.P = false;
            } else {
                z11 = z10;
            }
            if (z11) {
                jVar.update();
            }
        }
    }

    public void v() {
        View childAt;
        COUITouchRecyclerView cOUITouchRecyclerView;
        View view;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        cOUIPopupMenuRootView.f3402e = true;
        u0 u0Var = cOUIPopupMenuRootView.f3405h;
        if (u0Var != null) {
            u0Var.f10666p = true;
        }
        l lVar = cOUIPopupMenuRootView.f3415s;
        if (lVar != null) {
            j jVar = (j) ((r7.b) lVar).f8510a;
            if (!jVar.f10569v || (cOUITouchRecyclerView = jVar.f10564q) == null) {
                ListView listView = jVar.f10561n;
                if (listView != null && (childAt = listView.getChildAt(0)) != null) {
                    childAt.performAccessibilityAction(64, null);
                }
            } else {
                s1 s1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
                if (s1VarFindViewHolderForAdapterPosition != null && (view = s1VarFindViewHolderForAdapterPosition.itemView) != null) {
                    view.performAccessibilityAction(64, null);
                }
            }
        }
        RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.f3407k;
        if (roundFrameLayout != null) {
            roundFrameLayout.f3461b.setEmpty();
            roundFrameLayout.j = 1.0f;
            roundFrameLayout.invalidateOutline();
        }
    }

    public void w() {
        RoundFrameLayout roundFrameLayout;
        COUITouchRecyclerView cOUITouchRecyclerView;
        View view;
        COUITouchRecyclerView cOUITouchRecyclerView2;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        u0 u0Var = cOUIPopupMenuRootView.f3405h;
        if (u0Var != null) {
            u0Var.f10666p = false;
        }
        cOUIPopupMenuRootView.f3399a = false;
        RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.f3407k;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setAllowDispatchEvent(true);
        }
        RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.j;
        if (roundFrameLayout3 != null) {
            roundFrameLayout3.setSpotLightTouchEnabled(true);
        }
        l lVar = cOUIPopupMenuRootView.f3415s;
        if (lVar != null) {
            j jVar = (j) ((r7.b) lVar).f8510a;
            if (jVar.f10569v && (cOUITouchRecyclerView2 = jVar.f10564q) != null) {
                l5.a aVar = cOUITouchRecyclerView2.f3448o;
                if (aVar != null) {
                    aVar.c(R.attr.state_hovered, false, false, false);
                    cOUITouchRecyclerView2.f3448o.c(1, false, false, false);
                }
                cOUITouchRecyclerView2.x(false);
            }
            if (jVar.j != null) {
                if (!jVar.f10569v || (cOUITouchRecyclerView = jVar.f10564q) == null) {
                    ListView listView = jVar.f10561n;
                    if (listView != null && listView.getChildAt(0) != null) {
                        jVar.f10561n.getChildAt(0).setBackground(null);
                    }
                } else {
                    s1 s1VarFindViewHolderForAdapterPosition = cOUITouchRecyclerView.findViewHolderForAdapterPosition(0);
                    if (s1VarFindViewHolderForAdapterPosition != null && (view = s1VarFindViewHolderForAdapterPosition.itemView) != null) {
                        view.setBackground(null);
                    }
                }
                jVar.j = null;
            }
        }
        if (cOUIPopupMenuRootView.f3403f && (roundFrameLayout = cOUIPopupMenuRootView.j) != null) {
            COUIPopupMenuRootView.a(roundFrameLayout, true);
            cOUIPopupMenuRootView.f3403f = false;
        }
        COUIPopupMenuRootView.b(cOUIPopupMenuRootView.j, true);
        cOUIPopupMenuRootView.f3404g = null;
        cOUIPopupMenuRootView.d();
        Runnable runnable = cOUIPopupMenuRootView.f3400b;
        if (runnable != null) {
            cOUIPopupMenuRootView.f3400b = null;
            runnable.run();
        }
    }

    public void x() {
        k5.c cVar;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        cOUIPopupMenuRootView.f3399a = false;
        cOUIPopupMenuRootView.d = false;
        cOUIPopupMenuRootView.f3402e = false;
        RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.f3407k;
        if (roundFrameLayout != null) {
            roundFrameLayout.setAllowDispatchEvent(true);
        }
        l lVar = cOUIPopupMenuRootView.f3415s;
        if (lVar != null) {
            j jVar = (j) ((r7.b) lVar).f8510a;
            j.d(jVar, true);
            if (jVar.f10569v) {
                COUITouchRecyclerView cOUITouchRecyclerView = jVar.f10563p;
                if (cOUITouchRecyclerView != null) {
                    cOUITouchRecyclerView.setFocusable(false);
                    for (int i7 = 0; i7 < cOUITouchRecyclerView.getChildCount(); i7++) {
                        cOUITouchRecyclerView.getChildAt(i7).setFocusable(false);
                    }
                }
            } else {
                ListView listView = jVar.f10560m;
                if (listView != null) {
                    listView.setFocusable(false);
                    for (int i10 = 0; i10 < listView.getChildCount(); i10++) {
                        listView.getChildAt(i10).setFocusable(false);
                    }
                }
            }
        }
        RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.j;
        if (roundFrameLayout2 != null) {
            if (roundFrameLayout2.f3471n.d && (cVar = roundFrameLayout2.f3462c.f6575c) != null) {
                cVar.a(false);
            }
            cOUIPopupMenuRootView.j.setSpotLightTouchEnabled(false);
            COUIPopupMenuRootView.a(cOUIPopupMenuRootView.j, false);
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.j, false);
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.f3407k, true);
            k kVar = (k) this.f9424b;
            cOUIPopupMenuRootView.f3404g = kVar;
            cOUIPopupMenuRootView.j.setOnClickListener(kVar);
        }
    }

    public void y() {
        k5.c cVar;
        COUIPopupMenuRootView cOUIPopupMenuRootView = (COUIPopupMenuRootView) this.d;
        cOUIPopupMenuRootView.f3399a = true;
        cOUIPopupMenuRootView.d = false;
        cOUIPopupMenuRootView.f3402e = false;
        RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.f3407k;
        if (roundFrameLayout != null) {
            roundFrameLayout.setAllowDispatchEvent(false);
        }
        l lVar = cOUIPopupMenuRootView.f3415s;
        if (lVar != null) {
            j jVar = (j) ((r7.b) lVar).f8510a;
            j.d(jVar, false);
            if (jVar.f10569v) {
                COUITouchRecyclerView cOUITouchRecyclerView = jVar.f10563p;
                if (cOUITouchRecyclerView != null) {
                    cOUITouchRecyclerView.setFocusable(false);
                    for (int i7 = 0; i7 < cOUITouchRecyclerView.getChildCount(); i7++) {
                        cOUITouchRecyclerView.getChildAt(i7).setFocusable(true);
                    }
                }
                COUITouchRecyclerView cOUITouchRecyclerView2 = jVar.f10564q;
                if (cOUITouchRecyclerView2 != null) {
                    cOUITouchRecyclerView2.x(true);
                }
            } else {
                ListView listView = jVar.f10560m;
                if (listView != null) {
                    listView.setFocusable(false);
                    for (int i10 = 0; i10 < listView.getChildCount(); i10++) {
                        listView.getChildAt(i10).setFocusable(true);
                    }
                }
            }
        }
        RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.j;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setFocusable(false);
            cOUIPopupMenuRootView.j.setClickable(false);
            cOUIPopupMenuRootView.j.setOnClickListener(null);
            if (!cOUIPopupMenuRootView.f3403f) {
                COUIPopupMenuRootView.a(cOUIPopupMenuRootView.j, true);
            }
            COUIPopupMenuRootView.b(cOUIPopupMenuRootView.f3407k, false);
            cOUIPopupMenuRootView.f3404g = (k) this.f9425c;
        }
        RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView.f3407k;
        if (roundFrameLayout3 == null || !roundFrameLayout3.f3471n.d || (cVar = roundFrameLayout3.f3462c.f6575c) == null) {
            return;
        }
        cVar.a(false);
    }

    public int z(Response response, b bVar) throws JSONException, c2.c, IOException {
        int iCode = response.code();
        t2.b.a("CertUpgradeManager", "parseResponse postServer server response code " + iCode);
        if (iCode != 200) {
            StringBuilder sbS = a0.c.s("parseResponse request error, status: ", iCode, StringUtils.SPACE);
            sbS.append(response.message());
            t2.b.b("CertUpgradeManager", sbS.toString());
            return -1;
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            t2.b.b("CertUpgradeManager", "parseResponse returns null on responses");
            return -1;
        }
        JSONObject jSONObject = new JSONObject(responseBodyBody.string());
        int i7 = jSONObject.getInt(com.heytap.mcssdk.constant.b.f5054x);
        if (i7 != 200) {
            if (i7 == 304 || i7 == 3001403) {
                t2.b.a("CertUpgradeManager", "parseResponse not modified.");
                return i7;
            }
            StringBuilder sbS2 = a0.c.s("parseResponse error, code = ", i7, ", message = ");
            sbS2.append(jSONObject.optString(com.heytap.mcssdk.constant.b.f5033a));
            sbS2.append(", traceId = ");
            sbS2.append(jSONObject.optString("traceId"));
            t2.b.b("CertUpgradeManager", sbS2.toString());
            return -1;
        }
        t2.b.a("CertUpgradeManager", "parseResponse ok.");
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        String strOptString = jSONObject2.optString("cert4Sign");
        String strOptString2 = jSONObject2.optString("cert4Encrypt");
        long jOptLong = jSONObject2.optLong("version");
        if (!strOptString.isEmpty() && !strOptString2.isEmpty()) {
            Charset charset = StandardCharsets.UTF_8;
            X509Certificate x509CertificateZ = x1.d.z(strOptString.getBytes(charset));
            X509Certificate x509CertificateZ2 = x1.d.z(strOptString2.getBytes(charset));
            x1.i iVar = new x1.i(7);
            Context context = (Context) this.d;
            iVar.f10276b = context;
            iVar.k(x509CertificateZ);
            q8.b bVarD = iVar.d();
            x1.i iVar2 = new x1.i(7);
            iVar2.f10276b = context;
            iVar2.k(x509CertificateZ2);
            q8.b bVarD2 = iVar2.d();
            boolean zE = x1.d.e(bVarD);
            g gVar = (g) this.f9424b;
            if (zE && x1.d.e(bVarD2)) {
                t2.b.a("CertUpgradeManager", "extractCertificate request " + ((String) gVar.f7074b) + " certificate online succeed and certificate verification passed.");
                String str = (String) gVar.f7074b;
                synchronized (bVar.f7148a) {
                    bVar.f7149b = str;
                    bVar.f7150c = x509CertificateZ;
                    bVar.d = x509CertificateZ2;
                    bVar.f7151e = jOptLong;
                }
                return 200;
            }
            t2.b.a("CertUpgradeManager", "extractCertificate request " + ((String) gVar.f7074b) + " certificate online succeed and certificate verification failed.");
        }
        return -1;
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i7) {
        this.f9423a = i7;
        this.f9424b = obj;
        this.f9425c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ a(Object obj, boolean z10, int i7) {
        this.f9423a = i7;
        this.f9424b = obj;
    }

    public a(a aVar, Request request) {
        this.f9423a = 22;
        this.d = new AtomicBoolean(false);
        this.f9424b = aVar;
        this.f9425c = request;
    }

    public a() {
        this.f9423a = 23;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new f0.j(1));
        this.f9424b = new HashMap();
        this.f9425c = new ReferenceQueue();
        executorServiceNewSingleThreadExecutor.execute(new a8.m(22, this));
    }

    public a(COUIBaseActivity cOUIBaseActivity) {
        this.f9423a = 7;
        this.f9424b = cOUIBaseActivity;
        new ArrayList();
        new ArrayList();
        this.f9425c = new ArrayList();
    }

    public a(z0 z0Var, y0 y0Var, w0.b bVar) {
        this.f9423a = 3;
        ka.i.e(z0Var, "store");
        ka.i.e(bVar, "defaultCreationExtras");
        this.f9424b = z0Var;
        this.f9425c = y0Var;
        this.d = bVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(z0 z0Var, y0 y0Var) {
        this(z0Var, y0Var, w0.a.f9892b);
        this.f9423a = 3;
        ka.i.e(z0Var, "store");
    }

    public a(COUIPopupMenuRootView cOUIPopupMenuRootView) {
        this.f9423a = 20;
        this.d = cOUIPopupMenuRootView;
        final int i7 = 0;
        this.f9424b = new View.OnClickListener(this) { // from class: x4.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t8.a f10576b;

            {
                this.f10576b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        COUIPopupMenuRootView cOUIPopupMenuRootView2 = (COUIPopupMenuRootView) this.f10576b.d;
                        cOUIPopupMenuRootView2.c(true);
                        cOUIPopupMenuRootView2.j.setOnClickListener(null);
                        break;
                    default:
                        ((COUIPopupMenuRootView) this.f10576b.d).f3412p.h();
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f9425c = new View.OnClickListener(this) { // from class: x4.k

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t8.a f10576b;

            {
                this.f10576b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        COUIPopupMenuRootView cOUIPopupMenuRootView2 = (COUIPopupMenuRootView) this.f10576b.d;
                        cOUIPopupMenuRootView2.c(true);
                        cOUIPopupMenuRootView2.j.setOnClickListener(null);
                        break;
                    default:
                        ((COUIPopupMenuRootView) this.f10576b.d).f3412p.h();
                        break;
                }
            }
        };
    }

    public a(Context context) {
        this.f9423a = 13;
        g gVar = new g(1);
        gVar.f7075c = 0L;
        this.d = context;
        this.f9424b = gVar;
    }

    public a(Uri uri) {
        this.f9423a = 12;
        this.f9424b = new Object();
        this.d = uri;
        this.f9425c = new ConcurrentHashMap();
    }

    public a(Context context, LocationManager locationManager) {
        this.f9423a = 1;
        this.d = new androidx.appcompat.app.t0();
        this.f9424b = context;
        this.f9425c = locationManager;
    }

    public a(f fVar) {
        this.f9423a = 17;
        this.f9424b = new ArrayList();
        this.f9425c = new q.b();
        this.d = fVar;
    }

    public a(t tVar, w6.e eVar, androidx.emoji2.text.c cVar, Set set) {
        this.f9423a = 2;
        this.f9424b = eVar;
        this.f9425c = tVar;
        this.d = cVar;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            C(str, 0, str.length(), 1, true, new n1.d(2, str));
        }
    }

    public a(d dVar, t3.a aVar, w6.e eVar) {
        this.f9423a = 19;
        this.d = dVar;
        this.f9424b = aVar;
        this.f9425c = eVar;
    }

    public a(s3.l lVar, ArrayList arrayList, a3.g gVar) {
        this.f9423a = 10;
        s3.g.c(gVar, "Argument must not be null");
        this.f9425c = gVar;
        s3.g.c(arrayList, "Argument must not be null");
        this.d = arrayList;
        this.f9424b = new com.bumptech.glide.load.data.i(lVar, gVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(y8.c cVar) {
        this((Object) cVar, false, 18);
        this.f9423a = 18;
        this.f9425c = Choreographer.getInstance();
        this.d = new a6.a(2, this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(y8.c cVar, byte b10) {
        this((Object) cVar, false, 21);
        this.f9423a = 21;
        this.f9425c = Choreographer.getInstance();
        this.d = new a6.a(3, this);
    }

    public a(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, a3.g gVar) {
        this.f9423a = 11;
        s3.g.c(gVar, "Argument must not be null");
        this.f9424b = gVar;
        s3.g.c(arrayList, "Argument must not be null");
        this.f9425c = arrayList;
        this.d = new com.bumptech.glide.load.data.i(parcelFileDescriptor);
    }

    public a(n nVar, o3.f fVar, r rVar) {
        this.f9423a = 26;
        this.d = nVar;
        this.f9425c = fVar;
        this.f9424b = rVar;
    }
}
