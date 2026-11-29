package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class R7 implements InterfaceC0455pc, InterfaceC0121dc {
    public static volatile R7 e;
    public static final Lh f = new Lh();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ R7(Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public static R7 h(Context context) {
        R7 r7;
        R7 r8 = e;
        if (r8 != null) {
            return r8;
        }
        synchronized (R7.class) {
            try {
                r7 = e;
                if (r7 == null) {
                    r7 = new R7(context);
                    e = r7;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return r7;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0455pc
    public void a(Canvas canvas, C0241hl state) {
        com.coui.appcompat.seekbar.core.b bVar;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!state.J || !state.L || state.e <= state.c || (bVar = state.U) == null || bVar.getMOrientationHandler() == null) {
            return;
        }
        int i = state.b;
        int i2 = state.c;
        int i3 = i - i2;
        float f2 = i3 > 0 ? (state.e - i2) / i3 : 0.0f;
        state.p = f2;
        state.p = AbstractC0594uc.d(f2, 0.0f, 1.0f);
        RectF rect = (RectF) this.b;
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(state, "state");
        com.coui.appcompat.seekbar.core.b seekBar = state.U;
        if (seekBar != null) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            int seekBarCenterY = seekBar.getSeekBarCenterY();
            Intrinsics.checkNotNullParameter(state, "state");
            float start = (seekBar.getStart() + state.E) - 0.0f;
            float width = ((seekBar.getWidth() - seekBar.getEnd()) - state.E) + 0.0f;
            if (state.M) {
                if (state.H) {
                    start = (start - 0.0f) + 0.0f;
                    width = (width - 0.0f) + 0.0f;
                } else {
                    start = (start - 0.0f) + 0.0f;
                    width = (width + 0.0f) - 0.0f;
                }
            }
            float f3 = width - start;
            float fD = AbstractC0594uc.d(state.p, 0.0f, 1.0f);
            boolean z = state.O;
            if (z) {
                width = (start + width) / 2;
                if (state.H) {
                    fD -= 0.5f;
                    start = width - (fD * f3);
                } else {
                    start = width;
                    width = com.heytap.log.a.a(fD, 0.5f, f3, width);
                }
            } else if (state.H) {
                start = width - (fD * f3);
            } else {
                width = (fD * f3) + start;
            }
            if (!z || start <= width) {
                float f4 = start;
                start = width;
                width = f4;
            }
            Intrinsics.checkNotNullParameter(state, "state");
            float f5 = seekBarCenterY;
            float f6 = (state.z / 2) - 0.0f;
            rect.set(width, f5 - f6, start, f5 + f6);
        }
        Paint paint = (Paint) this.a;
        paint.setColor(state.l);
        Intrinsics.checkNotNullParameter(state, "state");
        float f7 = state.z / 2;
        int iO = Hc.o();
        if (iO == 0) {
            if (state.D == 0.0f) {
                canvas.drawRoundRect(rect, f7, f7, paint);
                return;
            }
            if (canvas != ((Canvas) this.d) || ((OplusCanvas) this.c) == null) {
                this.c = new OplusCanvas(canvas);
                this.d = canvas;
            }
            OplusCanvas oplusCanvas = (OplusCanvas) this.c;
            Intrinsics.checkNotNull(oplusCanvas);
            oplusCanvas.drawSmoothRoundRect(rect, f7, f7, paint, state.D);
            return;
        }
        if (iO != 1) {
            canvas.drawRoundRect(rect, f7, f7, paint);
            return;
        }
        W4 mProgressSmoothRoundCornerHelper = bVar.getMProgressSmoothRoundCornerHelper();
        OplusPathAdapter oplusPathAdapter = mProgressSmoothRoundCornerHelper != null ? mProgressSmoothRoundCornerHelper.b : null;
        Path mProgressPath = bVar.getMProgressPath();
        if (oplusPathAdapter == null || mProgressPath == null) {
            canvas.drawRoundRect(rect, f7, f7, paint);
            return;
        }
        mProgressPath.reset();
        canvas.save();
        oplusPathAdapter.addSmoothRoundRect(rect, f7, f7, Path.Direction.CCW);
        canvas.clipPath(mProgressPath);
        canvas.drawColor(state.l);
        canvas.restore();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0455pc
    public void b(int i) {
        ((Paint) this.a).setColor(i);
    }

    public void c() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.b).get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient == null) {
            AbstractC0594uc.f("DRS_SDK_COMM_CPClientPool", "evict: no cached client for authority=com.oplus.framework.network.drs.sdk.track");
        } else if (!((Set) this.c).add("com.oplus.framework.network.drs.sdk.track")) {
            AbstractC0594uc.f("DRS_SDK_COMM_CPClientPool", "evict: ping already in-flight for authority=com.oplus.framework.network.drs.sdk.track");
        } else {
            AbstractC0594uc.K("DRS_SDK_COMM_CPClientPool", "evict: ping-verifying before evict, authority=com.oplus.framework.network.drs.sdk.track");
            ((Handler) this.d).post(new RunnableC0192g0(3, this, contentProviderClient));
        }
    }

    public ContentProviderClient d() {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        ContentProviderClient contentProviderClient = (ContentProviderClient) ((ConcurrentHashMap) this.b).get("com.oplus.framework.network.drs.sdk.track");
        if (contentProviderClient != null) {
            return contentProviderClient;
        }
        synchronized (((ConcurrentHashMap) this.b)) {
            try {
                ContentProviderClient contentProviderClient2 = (ContentProviderClient) ((ConcurrentHashMap) this.b).get("com.oplus.framework.network.drs.sdk.track");
                if (contentProviderClient2 != null) {
                    return contentProviderClient2;
                }
                AbstractC0594uc.m("DRS_SDK_COMM_CPClientPool", "acquiring new ContentProviderClient, authority=com.oplus.framework.network.drs.sdk.track");
                ContentResolver contentResolver = ((Context) this.a).getContentResolver();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient("com.oplus.framework.network.drs.sdk.track");
                } catch (Throwable unused) {
                    AbstractC0594uc.h("DRS_SDK_COMM_CPClientPool", "acquire failed, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    contentProviderClientAcquireUnstableContentProviderClient = null;
                }
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    AbstractC0594uc.K("DRS_SDK_COMM_CPClientPool", "acquire returned null, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    return null;
                }
                ((ConcurrentHashMap) this.b).put("com.oplus.framework.network.drs.sdk.track", contentProviderClientAcquireUnstableContentProviderClient);
                AbstractC0594uc.m("DRS_SDK_COMM_CPClientPool", "acquired and cached ContentProviderClient, authority=com.oplus.framework.network.drs.sdk.track, costMs=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                return contentProviderClientAcquireUnstableContentProviderClient;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Vm e(AbstractC0387n0 abstractC0387n0) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Vm vm = (Vm) arrayList.get(i);
            if (vm != null && vm.b == abstractC0387n0) {
                return vm;
            }
        }
        Vm vm2 = new Vm((Context) this.a, abstractC0387n0);
        arrayList.add(vm2);
        return vm2;
    }

    public List f() {
        List list = (List) this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            C0093cc c0093cc = (C0093cc) this.a;
            arrayList.add(C0093cc.a(d, c0093cc.b, c0093cc.c));
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.c = listUnmodifiableList;
        return listUnmodifiableList;
    }

    public List g() {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(f());
        arrayList2.add((C0093cc) this.a);
        Collections.sort(arrayList2, Comparator.comparing(new C0635vp(2, this), new Za(1)));
        this.b = arrayList2;
        return arrayList2;
    }

    public double i(C0093cc c0093cc) {
        double dDoubleValue = ((Double) ((HashMap) j()).get((C0093cc) ((ArrayList) g()).get(((ArrayList) g()).size() - 1))).doubleValue() - ((Double) ((HashMap) j()).get((C0093cc) ((ArrayList) g()).get(0))).doubleValue();
        double dDoubleValue2 = ((Double) ((HashMap) j()).get(c0093cc)).doubleValue() - ((Double) ((HashMap) j()).get((C0093cc) ((ArrayList) g()).get(0))).doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public Map j() {
        HashMap map = (HashMap) this.d;
        if (map != null) {
            return map;
        }
        ArrayList arrayList = new ArrayList(f());
        arrayList.add((C0093cc) this.a);
        HashMap map2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0093cc c0093cc = (C0093cc) obj;
            double[] dArrA = fr.A(c0093cc.d);
            map2.put(c0093cc, Double.valueOf((Math.cos(Math.toRadians(Hc.y(Hc.y(Math.toDegrees(Math.atan2(dArrA[2], dArrA[1]))) - 50.0d))) * (Math.pow(Math.hypot(dArrA[1], dArrA[2]), 1.07d) * 0.02d)) - 0.5d));
        }
        this.d = map2;
        return map2;
    }

    public boolean k(AbstractC0387n0 abstractC0387n0, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(e(abstractC0387n0), new MenuItemC0291jg((Context) this.a, (Zm) menuItem));
    }

    public boolean l(AbstractC0387n0 abstractC0387n0, MenuC0069bg menuC0069bg) {
        Vm vmE = e(abstractC0387n0);
        Xl xl = (Xl) this.d;
        Menu menuC0682xg = (Menu) xl.get(menuC0069bg);
        if (menuC0682xg == null) {
            menuC0682xg = new MenuC0682xg((Context) this.a, menuC0069bg);
            xl.put(menuC0069bg, menuC0682xg);
        }
        return ((ActionMode.Callback) this.b).onCreateActionMode(vmE, menuC0682xg);
    }

    public void m(boolean z) {
        C0253i5 c0253i5;
        C0241hl state = ((com.coui.appcompat.seekbar.core.a) this.a).getState();
        if (((C0086c5) this.c) == null) {
            Pa pa = new Pa(0.0f);
            C0253i5 c0253i6 = new C0253i5();
            c0253i6.a(0.3f);
            c0253i6.b(0.5f);
            C0086c5 c0086c5 = new C0086c5(pa);
            c0086c5.z = c0253i6;
            this.c = c0086c5;
            c0086c5.b(new Dm(this, 0));
        }
        C0086c5 c0086c6 = (C0086c5) this.c;
        if (c0086c6 != null && c0086c6.i) {
            c0086c6.c();
        }
        if (c0086c6 != null && (c0253i5 = c0086c6.z) != null) {
            c0253i5.a(z ? 0.3f : 0.0f);
            c0253i5.b(0.5f);
        }
        float f2 = state.t;
        float f3 = z ? state.u : state.s;
        C0086c5 c0086c7 = (C0086c5) this.c;
        if (c0086c7 != null) {
            c0086c7.d = f2;
            c0086c7.e = true;
        }
        if (c0086c7 != null) {
            c0086c7.k(f3);
        }
    }

    public R7(int i) {
        switch (i) {
            case 6:
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.FILL);
                this.a = paint;
                this.b = new RectF();
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                this.a = new C0668x2(0);
                this.b = new SparseArray();
                this.c = new C0179ff();
                this.d = new C0668x2(0);
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                break;
        }
    }

    public R7(Context context) {
        this.b = new ConcurrentHashMap();
        this.c = Collections.newSetFromMap(new ConcurrentHashMap());
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext != null ? applicationContext : context;
        HandlerThread handlerThread = new HandlerThread("DRS-CPPool-Evict");
        handlerThread.start();
        this.d = new Handler(handlerThread.getLooper());
    }

    public R7(Typeface typeface, Cg cg) {
        int i;
        int i2;
        int i3;
        int i4;
        this.d = typeface;
        this.a = cg;
        this.c = new Dg(1024);
        int iA = cg.a(6);
        if (iA != 0) {
            int i5 = iA + cg.b;
            i = ((ByteBuffer) cg.e).getInt(((ByteBuffer) cg.e).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.b = new char[i * 2];
        int iA2 = cg.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + cg.b;
            i2 = ((ByteBuffer) cg.e).getInt(((ByteBuffer) cg.e).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            G9 g9 = new G9(this, i7);
            Bg bgB = g9.b();
            int iA3 = bgB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) bgB.e).getInt(iA3 + bgB.b) : 0, (char[]) this.b, i7 * 2);
            Bg bgB2 = g9.b();
            int iA4 = bgB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + bgB2.b;
                i3 = ((ByteBuffer) bgB2.e).getInt(((ByteBuffer) bgB2.e).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            AbstractC0510rc.d("invalid metadata codepoint length", i3 > 0);
            Bg bgB3 = g9.b();
            int iA5 = bgB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + bgB3.b;
                i4 = ((ByteBuffer) bgB3.e).getInt(((ByteBuffer) bgB3.e).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            ((Dg) this.c).a(g9, 0, i4 - 1);
        }
    }
}
