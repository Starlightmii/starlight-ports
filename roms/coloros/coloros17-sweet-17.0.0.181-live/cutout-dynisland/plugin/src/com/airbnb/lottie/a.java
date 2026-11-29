package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0128dj;
import com.oplus.systemui.plugins.r8.AbstractC0486qf;
import com.oplus.systemui.plugins.r8.AbstractC0494qn;
import com.oplus.systemui.plugins.r8.AbstractC0579tp;
import com.oplus.systemui.plugins.r8.C0222h2;
import com.oplus.systemui.plugins.r8.C0235hf;
import com.oplus.systemui.plugins.r8.C0238hi;
import com.oplus.systemui.plugins.r8.C0290jf;
import com.oplus.systemui.plugins.r8.C0318kf;
import com.oplus.systemui.plugins.r8.C0346lf;
import com.oplus.systemui.plugins.r8.C0583u1;
import com.oplus.systemui.plugins.r8.C0625vf;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.CallableC0207gf;
import com.oplus.systemui.plugins.r8.CallableC0402nf;
import com.oplus.systemui.plugins.r8.Cf;
import com.oplus.systemui.plugins.r8.Df;
import com.oplus.systemui.plugins.r8.Ef;
import com.oplus.systemui.plugins.r8.Ff;
import com.oplus.systemui.plugins.r8.Fg;
import com.oplus.systemui.plugins.r8.Hf;
import com.oplus.systemui.plugins.r8.InterfaceC0678xc;
import com.oplus.systemui.plugins.r8.InterfaceC0737zf;
import com.oplus.systemui.plugins.r8.Jf;
import com.oplus.systemui.plugins.r8.N6;
import com.oplus.systemui.plugins.r8.Ud;
import com.oplus.systemui.plugins.r8.Va;
import com.oplus.systemui.plugins.r8.Yl;
import com.oplus.systemui.plugins.r8.Z6;
import com.oplus.systemui.plugins.r8.fr;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class a extends C0583u1 {
    public static final C0235hf r = new C0235hf();
    public final C0318kf e;
    public final C0318kf f;
    public Cf g;
    public int h;
    public final b i;
    public String j;
    public int k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final HashSet o;
    public final HashSet p;
    public Hf q;

    public a(Context context) {
        super(context);
        this.e = new C0318kf(this, 1);
        this.f = new C0318kf(this, 0);
        this.h = 0;
        this.i = new b();
        this.l = false;
        this.m = false;
        this.n = true;
        this.o = new HashSet();
        this.p = new HashSet();
        e(null, R.attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(Hf hf) {
        Ff ff = hf.d;
        b bVar = this.i;
        if (ff != null && bVar == getDrawable() && bVar.b == ff.a) {
            return;
        }
        this.o.add(LottieAnimationView$UserActionTaken.b);
        this.i.d();
        d();
        hf.b(this.e);
        hf.a(this.f);
        this.q = hf;
    }

    public final void a() {
        this.m = false;
        this.o.add(LottieAnimationView$UserActionTaken.g);
        b bVar = this.i;
        bVar.h.clear();
        bVar.c.cancel();
        if (bVar.isVisible()) {
            return;
        }
        bVar.g = LottieDrawable$OnVisibleAction.b;
    }

    public final void d() {
        Hf hf = this.q;
        if (hf != null) {
            C0318kf c0318kf = this.e;
            synchronized (hf) {
                hf.a.remove(c0318kf);
            }
            Hf hf2 = this.q;
            C0318kf c0318kf2 = this.f;
            synchronized (hf2) {
                hf2.b.remove(c0318kf2);
            }
        }
    }

    public final void e(AttributeSet attributeSet, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0128dj.a, i, 0);
        this.n = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(9);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(19);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(14, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(9);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(19)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(8, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.m = true;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(12, false);
        b bVar = this.i;
        if (z) {
            bVar.c.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(17, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(16, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(18, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(4, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(3, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(6));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(11));
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(13);
        float f = typedArrayObtainStyledAttributes.getFloat(13, 0.0f);
        if (zHasValue4) {
            this.o.add(LottieAnimationView$UserActionTaken.c);
        }
        bVar.t(f);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (bVar.n != z2) {
            bVar.n = z2;
            if (bVar.b != null) {
                bVar.c();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            bVar.a(new Ud("**"), Ef.F, new C0667x1(new Yl(fr.t(getContext(), typedArrayObtainStyledAttributes.getResourceId(5, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(15, 0);
            if (i2 >= RenderMode.values().length) {
                i2 = 0;
            }
            setRenderMode(RenderMode.values()[i2]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (i3 >= RenderMode.values().length) {
                i3 = 0;
            }
            setAsyncUpdates(AsyncUpdates.values()[i3]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(10, false));
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(20, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        com.heytap.log.core.a aVar = AbstractC0579tp.a;
        bVar.d = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public final void f() {
        this.o.add(LottieAnimationView$UserActionTaken.g);
        this.i.k();
    }

    public final void g(String str, String str2) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(AbstractC0486qf.a(str2, new CallableC0207gf(byteArrayInputStream, 1, str2), new x(9, byteArrayInputStream)));
    }

    public AsyncUpdates getAsyncUpdates() {
        AsyncUpdates asyncUpdates = this.i.L;
        return asyncUpdates != null ? asyncUpdates : AsyncUpdates.b;
    }

    public boolean getAsyncUpdatesEnabled() {
        AsyncUpdates asyncUpdates = this.i.L;
        if (asyncUpdates == null) {
            asyncUpdates = AsyncUpdates.b;
        }
        return asyncUpdates == AsyncUpdates.c;
    }

    public boolean getClipTextToBoundingBox() {
        return this.i.v;
    }

    public boolean getClipToCompositionBounds() {
        return this.i.p;
    }

    public C0346lf getComposition() {
        Drawable drawable = getDrawable();
        b bVar = this.i;
        if (drawable == bVar) {
            return bVar.b;
        }
        return null;
    }

    public long getDuration() {
        C0346lf composition = getComposition();
        if (composition != null) {
            return (long) composition.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.i.c.i;
    }

    public String getImageAssetsFolder() {
        return this.i.j;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.i.o;
    }

    public float getMaxFrame() {
        return this.i.c.b();
    }

    public float getMinFrame() {
        return this.i.c.c();
    }

    public C0238hi getPerformanceTracker() {
        C0346lf c0346lf = this.i.b;
        if (c0346lf != null) {
            return c0346lf.a;
        }
        return null;
    }

    public float getProgress() {
        return this.i.c.a();
    }

    public RenderMode getRenderMode() {
        return this.i.x ? RenderMode.d : RenderMode.c;
    }

    public int getRepeatCount() {
        return this.i.c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.i.c.getRepeatMode();
    }

    public float getSpeed() {
        return this.i.c.e;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof b) {
            boolean z = ((b) drawable).x;
            RenderMode renderMode = RenderMode.d;
            if ((z ? renderMode : RenderMode.c) == renderMode) {
                this.i.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        b bVar = this.i;
        if (drawable2 == bVar) {
            super.invalidateDrawable(bVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.m) {
            return;
        }
        this.i.k();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof C0290jf)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0290jf c0290jf = (C0290jf) parcelable;
        super.onRestoreInstanceState(c0290jf.getSuperState());
        this.j = c0290jf.a;
        LottieAnimationView$UserActionTaken lottieAnimationView$UserActionTaken = LottieAnimationView$UserActionTaken.b;
        HashSet hashSet = this.o;
        if (!hashSet.contains(lottieAnimationView$UserActionTaken) && !TextUtils.isEmpty(this.j)) {
            setAnimation(this.j);
        }
        this.k = c0290jf.b;
        if (!hashSet.contains(lottieAnimationView$UserActionTaken) && (i = this.k) != 0) {
            setAnimation(i);
        }
        if (!hashSet.contains(LottieAnimationView$UserActionTaken.c)) {
            this.i.t(c0290jf.c);
        }
        if (!hashSet.contains(LottieAnimationView$UserActionTaken.g) && c0290jf.d) {
            f();
        }
        if (!hashSet.contains(LottieAnimationView$UserActionTaken.f)) {
            setImageAssetsFolder(c0290jf.e);
        }
        if (!hashSet.contains(LottieAnimationView$UserActionTaken.d)) {
            setRepeatMode(c0290jf.f);
        }
        if (hashSet.contains(LottieAnimationView$UserActionTaken.e)) {
            return;
        }
        setRepeatCount(c0290jf.g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z;
        C0290jf c0290jf = new C0290jf(super.onSaveInstanceState());
        c0290jf.a = this.j;
        c0290jf.b = this.k;
        b bVar = this.i;
        c0290jf.c = bVar.c.a();
        boolean zIsVisible = bVar.isVisible();
        Jf jf = bVar.c;
        if (zIsVisible) {
            z = jf.n;
        } else {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = bVar.g;
            z = lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.c || lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.d;
        }
        c0290jf.d = z;
        c0290jf.e = bVar.j;
        c0290jf.f = jf.getRepeatMode();
        c0290jf.g = jf.getRepeatCount();
        return c0290jf;
    }

    public void setAnimation(final int i) {
        Hf hfA;
        this.k = i;
        final String str = null;
        this.j = null;
        if (isInEditMode()) {
            hfA = new Hf(new Callable() { // from class: com.oplus.systemui.plugins.r8.if
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    com.airbnb.lottie.a aVar = this.a;
                    boolean z = aVar.n;
                    int i2 = i;
                    if (!z) {
                        return AbstractC0486qf.e(aVar.getContext(), i2, null);
                    }
                    Context context = aVar.getContext();
                    return AbstractC0486qf.e(context, i2, AbstractC0486qf.j(context, i2));
                }
            }, true);
        } else if (this.n) {
            Context context = getContext();
            final String strJ = AbstractC0486qf.j(context, i);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            hfA = AbstractC0486qf.a(strJ, new Callable() { // from class: com.oplus.systemui.plugins.r8.pf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        context2 = applicationContext;
                    }
                    return AbstractC0486qf.e(context2, i, strJ);
                }
            }, null);
        } else {
            Context context2 = getContext();
            HashMap map = AbstractC0486qf.a;
            final WeakReference weakReference2 = new WeakReference(context2);
            final Context applicationContext2 = context2.getApplicationContext();
            hfA = AbstractC0486qf.a(null, new Callable() { // from class: com.oplus.systemui.plugins.r8.pf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Context context3 = (Context) weakReference2.get();
                    if (context3 == null) {
                        context3 = applicationContext2;
                    }
                    return AbstractC0486qf.e(context3, i, str);
                }
            }, null);
        }
        setCompositionTask(hfA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        g(str, null);
    }

    public void setAnimationFromUrl(String str) {
        Hf hfA;
        int i = 0;
        String str2 = null;
        if (this.n) {
            Context context = getContext();
            HashMap map = AbstractC0486qf.a;
            String strB = com.heytap.log.a.B("url_", str);
            hfA = AbstractC0486qf.a(strB, new CallableC0402nf(context, str, strB, i), null);
        } else {
            hfA = AbstractC0486qf.a(null, new CallableC0402nf(getContext(), str, str2, i), null);
        }
        setCompositionTask(hfA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.i.u = z;
    }

    public void setAsyncUpdates(AsyncUpdates asyncUpdates) {
        this.i.L = asyncUpdates;
    }

    public void setCacheComposition(boolean z) {
        this.n = z;
    }

    public void setClipTextToBoundingBox(boolean z) {
        b bVar = this.i;
        if (z != bVar.v) {
            bVar.v = z;
            bVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        b bVar = this.i;
        if (z != bVar.p) {
            bVar.p = z;
            Z6 z6 = bVar.q;
            if (z6 != null) {
                z6.I = z;
            }
            bVar.invalidateSelf();
        }
    }

    public void setComposition(C0346lf c0346lf) {
        b bVar = this.i;
        bVar.setCallback(this);
        boolean z = true;
        this.l = true;
        if (bVar.b == c0346lf) {
            z = false;
        } else {
            bVar.K = true;
            bVar.d();
            bVar.b = c0346lf;
            bVar.c();
            Jf jf = bVar.c;
            boolean z2 = jf.m == null;
            jf.m = c0346lf;
            if (z2) {
                jf.i(Math.max(jf.k, c0346lf.l), Math.min(jf.l, c0346lf.m));
            } else {
                jf.i((int) c0346lf.l, (int) c0346lf.m);
            }
            float f = jf.i;
            jf.i = 0.0f;
            jf.h = 0.0f;
            jf.h((int) f);
            jf.f();
            bVar.t(jf.getAnimatedFraction());
            ArrayList arrayList = bVar.h;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                InterfaceC0737zf interfaceC0737zf = (InterfaceC0737zf) it.next();
                if (interfaceC0737zf != null) {
                    interfaceC0737zf.run();
                }
                it.remove();
            }
            arrayList.clear();
            c0346lf.a.a = bVar.s;
            bVar.e();
            Drawable.Callback callback = bVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(bVar);
            }
        }
        if (this.m) {
            bVar.k();
        }
        this.l = false;
        if (getDrawable() != bVar || z) {
            if (!z) {
                boolean zI = bVar.i();
                setImageDrawable(null);
                setImageDrawable(bVar);
                if (zI) {
                    bVar.m();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.p.iterator();
            while (it2.hasNext()) {
                ((Df) it2.next()).onCompositionLoaded(c0346lf);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        b bVar = this.i;
        bVar.m = str;
        N6 n6H = bVar.h();
        if (n6H != null) {
            n6H.f = str;
        }
    }

    public void setFailureListener(Cf cf) {
        this.g = cf;
    }

    public void setFallbackResource(int i) {
        this.h = i;
    }

    public void setFontAssetDelegate(Va va) {
        N6 n6 = this.i.k;
    }

    public void setFontMap(Map<String, Typeface> map) {
        b bVar = this.i;
        if (map == bVar.l) {
            return;
        }
        bVar.l = map;
        bVar.invalidateSelf();
    }

    public void setFrame(int i) {
        this.i.n(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.i.e = z;
    }

    public void setImageAssetDelegate(InterfaceC0678xc interfaceC0678xc) {
        C0222h2 c0222h2 = this.i.i;
    }

    public void setImageAssetsFolder(String str) {
        this.i.j = str;
    }

    @Override // com.oplus.systemui.plugins.r8.C0583u1, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.k = 0;
        this.j = null;
        d();
        super.setImageBitmap(bitmap);
    }

    @Override // com.oplus.systemui.plugins.r8.C0583u1, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.k = 0;
        this.j = null;
        d();
        super.setImageDrawable(drawable);
    }

    @Override // com.oplus.systemui.plugins.r8.C0583u1, android.widget.ImageView
    public void setImageResource(int i) {
        this.k = 0;
        this.j = null;
        d();
        super.setImageResource(i);
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.i.o = z;
    }

    public void setMaxFrame(int i) {
        this.i.o(i);
    }

    public void setMaxProgress(float f) {
        b bVar = this.i;
        C0346lf c0346lf = bVar.b;
        if (c0346lf == null) {
            bVar.h.add(new C0625vf(bVar, f, 0));
            return;
        }
        float fE = Fg.e(c0346lf.l, c0346lf.m, f);
        Jf jf = bVar.c;
        jf.i(jf.k, fE);
    }

    public void setMinAndMaxFrame(String str) {
        this.i.q(str);
    }

    public void setMinFrame(int i) {
        this.i.r(i);
    }

    public void setMinProgress(float f) {
        b bVar = this.i;
        C0346lf c0346lf = bVar.b;
        if (c0346lf == null) {
            bVar.h.add(new C0625vf(bVar, f, 1));
        } else {
            bVar.r((int) Fg.e(c0346lf.l, c0346lf.m, f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        b bVar = this.i;
        if (bVar.t == z) {
            return;
        }
        bVar.t = z;
        Z6 z6 = bVar.q;
        if (z6 != null) {
            z6.q(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        b bVar = this.i;
        bVar.s = z;
        C0346lf c0346lf = bVar.b;
        if (c0346lf != null) {
            c0346lf.a.a = z;
        }
    }

    public void setProgress(float f) {
        this.o.add(LottieAnimationView$UserActionTaken.c);
        this.i.t(f);
    }

    public void setRenderMode(RenderMode renderMode) {
        b bVar = this.i;
        bVar.w = renderMode;
        bVar.e();
    }

    public void setRepeatCount(int i) {
        this.o.add(LottieAnimationView$UserActionTaken.e);
        this.i.c.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.o.add(LottieAnimationView$UserActionTaken.d);
        this.i.c.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.i.f = z;
    }

    public void setSpeed(float f) {
        this.i.c.e = f;
    }

    public void setTextDelegate(AbstractC0494qn abstractC0494qn) {
        this.i.getClass();
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.i.c.o = z;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        b bVar;
        if (!this.l && drawable == (bVar = this.i) && bVar.i()) {
            this.m = false;
            bVar.j();
        } else if (!this.l && (drawable instanceof b)) {
            b bVar2 = (b) drawable;
            if (bVar2.i()) {
                bVar2.j();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.i.p(str);
    }

    public void setMinFrame(String str) {
        this.i.s(str);
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = new C0318kf(this, 1);
        this.f = new C0318kf(this, 0);
        this.h = 0;
        this.i = new b();
        this.l = false;
        this.m = false;
        this.n = true;
        this.o = new HashSet();
        this.p = new HashSet();
        e(attributeSet, 0);
    }

    public void setAnimation(String str) {
        Hf hfA;
        int i = 1;
        this.j = str;
        int i2 = 0;
        this.k = 0;
        if (isInEditMode()) {
            hfA = new Hf(new CallableC0207gf(this, i2, str), true);
        } else {
            String str2 = null;
            if (this.n) {
                Context context = getContext();
                HashMap map = AbstractC0486qf.a;
                String strB = com.heytap.log.a.B("asset_", str);
                hfA = AbstractC0486qf.a(strB, new CallableC0402nf(context.getApplicationContext(), str, strB, i), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = AbstractC0486qf.a;
                hfA = AbstractC0486qf.a(null, new CallableC0402nf(context2.getApplicationContext(), str, str2, i), null);
            }
        }
        setCompositionTask(hfA);
    }
}
