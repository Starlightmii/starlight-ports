package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.oplus.vfxsdk.common.COEParse;
import com.oplus.vfxsdk.rsview.COEShadowDrawable$StatusType;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G3 extends Drawable implements com.oplus.vfxsdk.common.d {
    public final com.oplus.vfxsdk.rsview.a b;
    public final Paint c;
    public final RectF d;
    public final RectF e;
    public final int f;
    public boolean g;
    public WeakReference h;
    public F3 i;
    public final C0551sp j;
    public COEShadowDrawable$StatusType k;
    public final C0426ob l;
    public final A0 m;

    public G3(Context context, C0156ek options) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("FlowColor/SampleScene_1776771611365.coz", "cozFile");
        Intrinsics.checkNotNullParameter(options, "options");
        Paint paint = new Paint();
        this.c = paint;
        this.d = new RectF();
        this.e = new RectF();
        this.f = -3;
        this.g = true;
        this.j = new C0551sp();
        this.k = COEShadowDrawable$StatusType.STOP;
        this.l = new C0426ob();
        Log.i("VFX:COE_LOGGER", "COE:ShadowDrawable=>construct shadowDrawable");
        InputStream inputStreamOpen = context.getAssets().open("FlowColor/SampleScene_1776771611365.coz");
        try {
            COEParse cOEParse = new COEParse();
            Intrinsics.checkNotNull(inputStreamOpen);
            com.oplus.vfxsdk.rsview.a aVar = new com.oplus.vfxsdk.rsview.a(cOEParse.parse(AbstractC0324kl.G(inputStreamOpen), true), options);
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            this.b = aVar;
            inputStreamOpen.close();
            Unit unit = Unit.a;
            inputStreamOpen.close();
            com.oplus.vfxsdk.common.a animator = getAnimator();
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
            paint.setShader(((com.oplus.vfxsdk.rsview.a) animator).o);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            com.oplus.vfxsdk.common.a animator2 = getAnimator();
            Intrinsics.checkNotNull(animator2, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.RuntimeShaderAnimator");
            paint.setXfermode(new PorterDuffXfermode(AbstractC0129dk.i((AbstractC0129dk) animator2)));
            this.j = new C0551sp();
            this.m = new A0(2, this);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0423o8.g(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    public final RuntimeShader a() {
        com.oplus.vfxsdk.common.a animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
        return ((com.oplus.vfxsdk.rsview.a) animator).o;
    }

    public final void b(String str, Object... value) {
        Intrinsics.checkNotNullParameter(value, "value");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
        Intrinsics.checkNotNull(str);
        ((com.oplus.vfxsdk.rsview.a) animator).j(str, Arrays.copyOf(value, value.length));
    }

    public final void c() {
        COEShadowDrawable$StatusType cOEShadowDrawable$StatusType = this.k;
        COEShadowDrawable$StatusType cOEShadowDrawable$StatusType2 = COEShadowDrawable$StatusType.STOP;
        if (cOEShadowDrawable$StatusType == cOEShadowDrawable$StatusType2) {
            return;
        }
        this.k = cOEShadowDrawable$StatusType2;
        WeakReference weakReference = this.h;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this.i);
        }
        this.h = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
        C0551sp c0551sp = this.j;
        int i2 = 5;
        if (c0551sp.a < 0.0d) {
            c0551sp.a = dCurrentTimeMillis;
            c0551sp.b = dCurrentTimeMillis;
            c0551sp.c = 0.0d;
        }
        double d = dCurrentTimeMillis - c0551sp.b;
        if (d > 0.5d) {
            c0551sp.c = d + c0551sp.c;
        }
        c0551sp.b = dCurrentTimeMillis;
        double d2 = (dCurrentTimeMillis - c0551sp.a) - c0551sp.c;
        RuntimeShader runtimeShaderA = a();
        if (runtimeShaderA != null) {
            runtimeShaderA.setFloatUniform("u_time", (float) d2);
        }
        RuntimeShader runtimeShaderA2 = a();
        RectF rectF = this.e;
        if (runtimeShaderA2 != null) {
            runtimeShaderA2.setFloatUniform("u_resolution", new float[]{rectF.width(), rectF.height()});
        }
        float f = 0 * (-1.0f);
        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, f, f, 1.0f};
        RuntimeShader runtimeShaderA3 = a();
        if (runtimeShaderA3 != null) {
            runtimeShaderA3.setFloatUniform("u_matResolution", fArr);
        }
        com.oplus.vfxsdk.common.a animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
        com.oplus.vfxsdk.rsview.a aVar = (com.oplus.vfxsdk.rsview.a) animator;
        RuntimeShader runtimeShader = aVar.o;
        HashMap uniformsMap = (HashMap) aVar.q.getValue();
        Intrinsics.checkNotNullParameter(uniformsMap, "uniformsMap");
        for (Map.Entry entry : uniformsMap.entrySet()) {
            if (((C0142e6) entry.getValue()).d) {
                int iOrdinal = ((C0142e6) entry.getValue()).b.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                    i = i2;
                    if (runtimeShader != null) {
                        String str = ((C0142e6) entry.getValue()).a;
                        Object obj = ((C0142e6) entry.getValue()).c;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.FloatArray");
                        runtimeShader.setFloatUniform(str, (float[]) obj);
                    }
                } else if (iOrdinal != 4) {
                    i = i2;
                    if ((iOrdinal == i || iOrdinal == 6) && runtimeShader != null) {
                        String str2 = ((C0142e6) entry.getValue()).a;
                        Object obj2 = ((C0142e6) entry.getValue()).c;
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                        runtimeShader.setFloatUniform(str2, ((Float) obj2).floatValue());
                    }
                } else {
                    i = i2;
                    if (runtimeShader != null) {
                        String str3 = ((C0142e6) entry.getValue()).a;
                        Object obj3 = ((C0142e6) entry.getValue()).c;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                        runtimeShader.setIntUniform(str3, ((Integer) obj3).intValue());
                    }
                }
                ((C0142e6) entry.getValue()).d = false;
                i2 = i;
            }
        }
        canvas.drawRect(rectF, this.c);
    }

    @Override // com.oplus.vfxsdk.common.d
    public final com.oplus.vfxsdk.common.a getAnimator() {
        com.oplus.vfxsdk.rsview.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        StringBuilder sb = new StringBuilder("COE:ShadowDrawable=>getOpacity: ");
        int i = this.f;
        sb.append(i);
        Log.i("VFX:COE_LOGGER", sb.toString());
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        Log.i("VFX:COE_LOGGER", "COE:ShadowDrawable=>bounds:" + bounds.width() + ", " + bounds.height());
        RectF rectF = this.d;
        rectF.set(bounds);
        RectF rectF2 = this.e;
        float f = (float) 0;
        rectF2.left = rectF.left + f;
        rectF2.top = rectF.top + f;
        rectF2.right = rectF.right - f;
        rectF2.bottom = rectF.bottom - f;
        RuntimeShader runtimeShaderA = a();
        if (runtimeShaderA != null) {
            runtimeShaderA.setFloatUniform("u_resolution", new float[]{rectF2.width(), rectF2.height()});
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Log.i("VFX:COE_LOGGER", "COE:ShadowDrawable=>setAlpha: " + i);
        this.c.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Log.i("VFX:COE_LOGGER", "COE:ShadowDrawable=>setColorFilter: " + colorFilter);
        this.c.setColorFilter(colorFilter);
    }
}
