package com.coui.appcompat.progressbar;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Path;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Response;
import d3.d0;
import d3.e0;
import d3.s;
import d3.t;
import d3.y;
import j0.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements r, t, d3.a, d0, com.bumptech.glide.load.data.g, n6.f, y0, Call$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3684b;

    public /* synthetic */ q(int i7, Object obj) {
        this.f3683a = i7;
        this.f3684b = obj;
    }

    @Override // com.bumptech.glide.load.data.g
    public Object a() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f3684b;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.g
    public void b() {
    }

    @Override // n6.f
    public int c() {
        return ((ExtendedFloatingActionButton) this.f3684b).getCollapsedSize();
    }

    @Override // n6.f
    public int d() {
        return ((ExtendedFloatingActionButton) this.f3684b).getCollapsedPadding();
    }

    @Override // d3.d0
    public com.bumptech.glide.load.data.e e(Uri uri) {
        return new com.bumptech.glide.load.data.a((ContentResolver) this.f3684b, uri, 0);
    }

    public void g(Path path) {
        ArrayList arrayList = (ArrayList) this.f3684b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k7.t tVar = (k7.t) arrayList.get(size);
            na.b bVar = u7.f.f9683a;
            if (tVar != null && !tVar.f6725a) {
                u7.f.a(path, tVar.d.l() / 100.0f, tVar.f6728e.l() / 100.0f, tVar.f6729f.l() / 360.0f);
            }
        }
    }

    @Override // n6.f
    public int h() {
        return ((ExtendedFloatingActionButton) this.f3684b).getCollapsedPadding();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a A[Catch: Exception -> 0x004f, TryCatch #0 {Exception -> 0x004f, blocks: (B:9:0x0018, B:12:0x002a, B:16:0x003a, B:18:0x004a, B:22:0x0051, B:13:0x002f), top: B:27:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0051 A[Catch: Exception -> 0x004f, TRY_LEAVE, TryCatch #0 {Exception -> 0x004f, blocks: (B:9:0x0018, B:12:0x002a, B:16:0x003a, B:18:0x004a, B:22:0x0051, B:13:0x002f), top: B:27:0x0018 }] */
    public String i(String str, int i7) {
        int identifier;
        String str2;
        Context context = (Context) this.f3684b;
        if (str == null) {
            if (g0.f8555a) {
                Log.d("CotaApplication", "operator null, use default");
            }
            return context.getString(i7);
        }
        try {
            String resourceEntryName = context.getResources().getResourceEntryName(i7);
            if (!"Vodafone".equals(str)) {
                str2 = "Vodacom".equals(str) ? "_vodacom" : "_vodafong";
                identifier = context.getResources().getIdentifier(resourceEntryName, "string", context.getPackageName());
                if (identifier != 0) {
                    return context.getString(identifier);
                }
                g0.a("q", "resId == 0, use default resource");
                return context.getString(i7);
            }
            resourceEntryName = a0.c.n(resourceEntryName, str2);
            identifier = context.getResources().getIdentifier(resourceEntryName, "string", context.getPackageName());
            if (identifier != 0) {
                return context.getString(identifier);
            }
            g0.a("q", "resId == 0, use default resource");
            return context.getString(i7);
        } catch (Exception e10) {
            g0.b("q", "getString error " + e10.toString());
        }
    }

    @Override // d3.a
    public com.bumptech.glide.load.data.e j(AssetManager assetManager, String str) {
        return new com.bumptech.glide.load.data.k(assetManager, str, 1);
    }

    @Override // n6.f
    public int k() {
        return ((ExtendedFloatingActionButton) this.f3684b).getCollapsedSize();
    }

    @Override // n6.f
    public ViewGroup.LayoutParams l() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f3684b;
        return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
    }

    public void m(float f2) {
        int i7 = (int) f2;
        COUISwitch cOUISwitch = (COUISwitch) this.f3684b;
        cOUISwitch.setCircleTranslation(i7);
        int i10 = cOUISwitch.f3155w0;
        if (i10 > 0) {
            float fMax = Math.max(0, Math.min(i10, i7));
            float f10 = cOUISwitch.i() ? 1.0f - (fMax / cOUISwitch.f3155w0) : fMax / cOUISwitch.f3155w0;
            cOUISwitch.setInnerCircleAlpha(1.0f - f10);
            cOUISwitch.setBarColor(a0.d.b(cOUISwitch.L0, cOUISwitch.K0, f10));
        }
    }

    @Override // d3.t
    public s n(y yVar) {
        switch (this.f3683a) {
            case 6:
                return new d3.b(0, (AssetManager) this.f3684b, this);
            default:
                return new e0(this);
        }
    }

    @Override // androidx.lifecycle.y0
    public v0 o(Class cls, w0.c cVar) {
        s0 s0Var = null;
        for (w0.d dVar : (w0.d[]) this.f3684b) {
            if (dVar.f9894a.equals(cls)) {
                s0Var = new s0();
            }
        }
        if (s0Var != null) {
            return s0Var;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }

    @Override // com.oplus.epona.Call$Callback
    public void onReceive(Response response) {
        this.f3684b = response;
    }

    @Override // j0.r
    public boolean perform(View view, j0.j jVar) {
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) ((androidx.emoji2.text.t) this.f3684b).f1415e;
        if (viewPager2.f2281r) {
            viewPager2.c(currentItem);
        }
        return true;
    }

    public /* synthetic */ q(int i7, boolean z10) {
        this.f3683a = i7;
    }

    public q(w0.d[] dVarArr) {
        this.f3683a = 15;
        ka.i.e(dVarArr, "initializers");
        this.f3684b = dVarArr;
    }

    public q(int i7) {
        this.f3683a = i7;
        switch (i7) {
            case 9:
                this.f3684b = new r8.y(5);
                break;
            case 10:
            default:
                this.f3684b = new HashMap();
                break;
            case 11:
                this.f3684b = new ArrayList();
                break;
        }
    }
}
