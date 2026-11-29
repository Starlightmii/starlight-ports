package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f2740r = new e();
    public final i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f2741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z f2742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f2744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2745i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2748m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashSet f2749n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashSet f2750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d0 f2751p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f2752q;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2755c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f2756e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2757f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2758g;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f2753a);
            parcel.writeFloat(this.f2755c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.f2756e);
            parcel.writeInt(this.f2757f);
            parcel.writeInt(this.f2758g);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.d = new i(this, 1);
        this.f2741e = new i(this, 0);
        this.f2743g = 0;
        this.f2744h = new x();
        this.f2746k = false;
        this.f2747l = false;
        this.f2748m = true;
        this.f2749n = new HashSet();
        this.f2750o = new HashSet();
        b(null, R$attr.lottieAnimationViewStyle);
    }

    private void setCompositionTask(d0 d0Var) {
        b0 b0Var = d0Var.d;
        if (b0Var == null || b0Var.f2786a != this.f2752q) {
            this.f2749n.add(h.f2806a);
            this.f2752q = null;
            this.f2744h.d();
            a();
            d0Var.b(this.d);
            d0Var.a(this.f2741e);
            this.f2751p = d0Var;
        }
    }

    public final void a() {
        d0 d0Var = this.f2751p;
        if (d0Var != null) {
            i iVar = this.d;
            synchronized (d0Var) {
                d0Var.f2794a.remove(iVar);
            }
            d0 d0Var2 = this.f2751p;
            i iVar2 = this.f2741e;
            synchronized (d0Var2) {
                d0Var2.f2795b.remove(iVar2);
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i7) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i7, 0);
        this.f2748m = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        int i10 = R$styleable.LottieAnimationView_lottie_rawRes;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
        int i11 = R$styleable.LottieAnimationView_lottie_fileName;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i11);
        int i12 = R$styleable.LottieAnimationView_lottie_url;
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i12);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(i11);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(i12)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f2747l = true;
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false);
        x xVar = this.f2744h;
        if (z10) {
            xVar.f2862b.setRepeatCount(-1);
        }
        int i13 = R$styleable.LottieAnimationView_lottie_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i13, 1));
        }
        int i14 = R$styleable.LottieAnimationView_lottie_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, -1));
        }
        int i15 = R$styleable.LottieAnimationView_lottie_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i15, 1.0f));
        }
        int i16 = R$styleable.LottieAnimationView_lottie_clipToCompositionBounds;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(i16, true));
        }
        int i17 = R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(i17, false));
        }
        int i18 = R$styleable.LottieAnimationView_lottie_defaultFontFileExtension;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(i18));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        int i19 = R$styleable.LottieAnimationView_lottie_progress;
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(i19);
        float f2 = typedArrayObtainStyledAttributes.getFloat(i19, 0.0f);
        if (zHasValue4) {
            this.f2749n.add(h.f2807b);
        }
        xVar.s(f2);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false);
        if (xVar.f2870l != z11) {
            xVar.f2870l = z11;
            if (xVar.f2861a != null) {
                xVar.c();
            }
        }
        int i20 = R$styleable.LottieAnimationView_lottie_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i20)) {
            xVar.a(new j1.e("**"), a0.F, new q8.b(new g0(x1.d.q(getContext(), typedArrayObtainStyledAttributes.getResourceId(i20, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
        }
        int i21 = R$styleable.LottieAnimationView_lottie_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i21)) {
            int i22 = typedArrayObtainStyledAttributes.getInt(i21, 0);
            if (i22 >= f0.values().length) {
                i22 = 0;
            }
            setRenderMode(f0.values()[i22]);
        }
        int i23 = R$styleable.LottieAnimationView_lottie_asyncUpdates;
        if (typedArrayObtainStyledAttributes.hasValue(i23)) {
            int i24 = typedArrayObtainStyledAttributes.getInt(i23, 0);
            if (i24 >= f0.values().length) {
                i24 = 0;
            }
            setAsyncUpdates(a.values()[i24]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        int i25 = R$styleable.LottieAnimationView_lottie_useCompositionFrameRate;
        if (typedArrayObtainStyledAttributes.hasValue(i25)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(i25, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        na.b bVar = q1.g.f8410a;
        xVar.f2863c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public a getAsyncUpdates() {
        a aVar = this.f2744h.J;
        return aVar != null ? aVar : a.f2759a;
    }

    public boolean getAsyncUpdatesEnabled() {
        a aVar = this.f2744h.J;
        if (aVar == null) {
            aVar = a.f2759a;
        }
        return aVar == a.f2760b;
    }

    public boolean getClipTextToBoundingBox() {
        return this.f2744h.f2878t;
    }

    public boolean getClipToCompositionBounds() {
        return this.f2744h.f2872n;
    }

    public j getComposition() {
        return this.f2752q;
    }

    public long getDuration() {
        j jVar = this.f2752q;
        if (jVar != null) {
            return (long) jVar.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f2744h.f2862b.f8402h;
    }

    public String getImageAssetsFolder() {
        return this.f2744h.f2867h;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f2744h.f2871m;
    }

    public float getMaxFrame() {
        return this.f2744h.f2862b.b();
    }

    public float getMinFrame() {
        return this.f2744h.f2862b.c();
    }

    public e0 getPerformanceTracker() {
        j jVar = this.f2744h.f2861a;
        if (jVar != null) {
            return jVar.f2814a;
        }
        return null;
    }

    public float getProgress() {
        return this.f2744h.f2862b.a();
    }

    public f0 getRenderMode() {
        return this.f2744h.f2880v ? f0.f2805c : f0.f2804b;
    }

    public int getRepeatCount() {
        return this.f2744h.f2862b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f2744h.f2862b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f2744h.f2862b.d;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof x) {
            boolean z10 = ((x) drawable).f2880v;
            f0 f0Var = f0.f2805c;
            if ((z10 ? f0Var : f0.f2804b) == f0Var) {
                this.f2744h.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        x xVar = this.f2744h;
        if (drawable2 == xVar) {
            super.invalidateDrawable(xVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f2747l) {
            return;
        }
        this.f2744h.j();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i7;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2745i = savedState.f2753a;
        h hVar = h.f2806a;
        HashSet hashSet = this.f2749n;
        if (!hashSet.contains(hVar) && !TextUtils.isEmpty(this.f2745i)) {
            setAnimation(this.f2745i);
        }
        this.j = savedState.f2754b;
        if (!hashSet.contains(hVar) && (i7 = this.j) != 0) {
            setAnimation(i7);
        }
        boolean zContains = hashSet.contains(h.f2807b);
        x xVar = this.f2744h;
        if (!zContains) {
            xVar.s(savedState.f2755c);
        }
        h hVar2 = h.f2810f;
        if (!hashSet.contains(hVar2) && savedState.d) {
            hashSet.add(hVar2);
            xVar.j();
        }
        if (!hashSet.contains(h.f2809e)) {
            setImageAssetsFolder(savedState.f2756e);
        }
        if (!hashSet.contains(h.f2808c)) {
            setRepeatMode(savedState.f2757f);
        }
        if (hashSet.contains(h.d)) {
            return;
        }
        setRepeatCount(savedState.f2758g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z10;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2753a = this.f2745i;
        savedState.f2754b = this.j;
        x xVar = this.f2744h;
        savedState.f2755c = xVar.f2862b.a();
        boolean zIsVisible = xVar.isVisible();
        q1.d dVar = xVar.f2862b;
        if (zIsVisible) {
            z10 = dVar.f8406m;
        } else {
            int i7 = xVar.N;
            z10 = i7 == 2 || i7 == 3;
        }
        savedState.d = z10;
        savedState.f2756e = xVar.f2867h;
        savedState.f2757f = dVar.getRepeatMode();
        savedState.f2758g = dVar.getRepeatCount();
        return savedState;
    }

    public void setAnimation(int i7) {
        d0 d0VarA;
        this.j = i7;
        this.f2745i = null;
        if (isInEditMode()) {
            d0VarA = new d0(new f(this, i7, 0), true);
        } else if (this.f2748m) {
            Context context = getContext();
            String strJ = o.j(context, i7);
            d0VarA = o.a(strJ, new n(new WeakReference(context), context.getApplicationContext(), i7, strJ, 0), null);
        } else {
            Context context2 = getContext();
            HashMap map = o.f2839a;
            d0VarA = o.a(null, new n(new WeakReference(context2), context2.getApplicationContext(), i7, null, 0), null);
        }
        setCompositionTask(d0VarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
        setCompositionTask(o.a(null, new l(byteArrayInputStream, 0), new androidx.activity.b(7, byteArrayInputStream)));
    }

    public void setAnimationFromUrl(String str) {
        d0 d0VarA;
        int i7 = 0;
        String str2 = null;
        if (this.f2748m) {
            Context context = getContext();
            HashMap map = o.f2839a;
            String strK = okio.a.k("url_", str);
            d0VarA = o.a(strK, new k(context, str, strK, i7), null);
        } else {
            d0VarA = o.a(null, new k(getContext(), str, str2, i7), null);
        }
        setCompositionTask(d0VarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f2744h.f2877s = z10;
    }

    public void setAsyncUpdates(a aVar) {
        this.f2744h.J = aVar;
    }

    public void setCacheComposition(boolean z10) {
        this.f2748m = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        x xVar = this.f2744h;
        if (z10 != xVar.f2878t) {
            xVar.f2878t = z10;
            xVar.invalidateSelf();
        }
    }

    public void setClipToCompositionBounds(boolean z10) {
        x xVar = this.f2744h;
        if (z10 != xVar.f2872n) {
            xVar.f2872n = z10;
            m1.c cVar = xVar.f2873o;
            if (cVar != null) {
                cVar.I = z10;
            }
            xVar.invalidateSelf();
        }
    }

    public void setComposition(j jVar) {
        x xVar = this.f2744h;
        xVar.setCallback(this);
        this.f2752q = jVar;
        boolean z10 = true;
        this.f2746k = true;
        j jVar2 = xVar.f2861a;
        q1.d dVar = xVar.f2862b;
        if (jVar2 == jVar) {
            z10 = false;
        } else {
            xVar.I = true;
            xVar.d();
            xVar.f2861a = jVar;
            xVar.c();
            boolean z11 = dVar.f8405l == null;
            dVar.f8405l = jVar;
            if (z11) {
                dVar.i(Math.max(dVar.j, jVar.f2823l), Math.min(dVar.f8404k, jVar.f2824m));
            } else {
                dVar.i((int) jVar.f2823l, (int) jVar.f2824m);
            }
            float f2 = dVar.f8402h;
            dVar.f8402h = 0.0f;
            dVar.f8401g = 0.0f;
            dVar.h((int) f2);
            dVar.f();
            xVar.s(dVar.getAnimatedFraction());
            ArrayList arrayList = xVar.f2865f;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                w wVar = (w) it.next();
                if (wVar != null) {
                    wVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            jVar.f2814a.f2797a = xVar.f2875q;
            xVar.e();
            Drawable.Callback callback = xVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(xVar);
            }
        }
        this.f2746k = false;
        if (getDrawable() != xVar || z10) {
            if (!z10) {
                boolean z12 = dVar != null ? dVar.f8406m : false;
                setImageDrawable(null);
                setImageDrawable(xVar);
                if (z12) {
                    xVar.l();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f2750o.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        x xVar = this.f2744h;
        xVar.f2869k = str;
        f0.c cVarH = xVar.h();
        if (cVarH != null) {
            cVarH.f5638b = str;
        }
    }

    public void setFailureListener(z zVar) {
        this.f2742f = zVar;
    }

    public void setFallbackResource(int i7) {
        this.f2743g = i7;
    }

    public void setFontAssetDelegate(b bVar) {
        f0.c cVar = this.f2744h.f2868i;
    }

    public void setFontMap(Map<String, Typeface> map) {
        x xVar = this.f2744h;
        if (map == xVar.j) {
            return;
        }
        xVar.j = map;
        xVar.invalidateSelf();
    }

    public void setFrame(int i7) {
        this.f2744h.m(i7);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f2744h.d = z10;
    }

    public void setImageAssetDelegate(c cVar) {
        i1.a aVar = this.f2744h.f2866g;
    }

    public void setImageAssetsFolder(String str) {
        this.f2744h.f2867h = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        a();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        a();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i7) {
        a();
        super.setImageResource(i7);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f2744h.f2871m = z10;
    }

    public void setMaxFrame(int i7) {
        this.f2744h.n(i7);
    }

    public void setMaxProgress(float f2) {
        x xVar = this.f2744h;
        j jVar = xVar.f2861a;
        if (jVar == null) {
            xVar.f2865f.add(new s(xVar, f2, 0));
            return;
        }
        float fE = q1.f.e(jVar.f2823l, jVar.f2824m, f2);
        q1.d dVar = xVar.f2862b;
        dVar.i(dVar.j, fE);
    }

    public void setMinAndMaxFrame(String str) {
        this.f2744h.p(str);
    }

    public void setMinFrame(int i7) {
        this.f2744h.q(i7);
    }

    public void setMinProgress(float f2) {
        x xVar = this.f2744h;
        j jVar = xVar.f2861a;
        if (jVar == null) {
            xVar.f2865f.add(new s(xVar, f2, 1));
        } else {
            xVar.q((int) q1.f.e(jVar.f2823l, jVar.f2824m, f2));
        }
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        x xVar = this.f2744h;
        if (xVar.f2876r == z10) {
            return;
        }
        xVar.f2876r = z10;
        m1.c cVar = xVar.f2873o;
        if (cVar != null) {
            cVar.q(z10);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        x xVar = this.f2744h;
        xVar.f2875q = z10;
        j jVar = xVar.f2861a;
        if (jVar != null) {
            jVar.f2814a.f2797a = z10;
        }
    }

    public void setProgress(float f2) {
        this.f2749n.add(h.f2807b);
        this.f2744h.s(f2);
    }

    public void setRenderMode(f0 f0Var) {
        x xVar = this.f2744h;
        xVar.f2879u = f0Var;
        xVar.e();
    }

    public void setRepeatCount(int i7) {
        this.f2749n.add(h.d);
        this.f2744h.f2862b.setRepeatCount(i7);
    }

    public void setRepeatMode(int i7) {
        this.f2749n.add(h.f2808c);
        this.f2744h.f2862b.setRepeatMode(i7);
    }

    public void setSafeMode(boolean z10) {
        this.f2744h.f2864e = z10;
    }

    public void setSpeed(float f2) {
        this.f2744h.f2862b.d = f2;
    }

    public void setTextDelegate(h0 h0Var) {
        this.f2744h.getClass();
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f2744h.f2862b.f8407n = z10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019  */
    /* JADX WARN: Code duplicated, block: B:18:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        x xVar;
        q1.d dVar;
        x xVar2;
        boolean z10 = this.f2746k;
        if (!z10 && drawable == (xVar2 = this.f2744h)) {
            q1.d dVar2 = xVar2.f2862b;
            if (dVar2 == null ? false : dVar2.f8406m) {
                this.f2747l = false;
                xVar2.i();
            } else if (!z10) {
                xVar = (x) drawable;
                dVar = xVar.f2862b;
                if (dVar != null ? dVar.f8406m : false) {
                    xVar.i();
                }
            }
        } else if (!z10 && (drawable instanceof x)) {
            xVar = (x) drawable;
            dVar = xVar.f2862b;
            if (dVar != null ? dVar.f8406m : false) {
                xVar.i();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f2744h.o(str);
    }

    public void setMinFrame(String str) {
        this.f2744h.r(str);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new i(this, 1);
        this.f2741e = new i(this, 0);
        this.f2743g = 0;
        this.f2744h = new x();
        this.f2746k = false;
        this.f2747l = false;
        this.f2748m = true;
        this.f2749n = new HashSet();
        this.f2750o = new HashSet();
        b(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    public void setAnimation(String str) {
        d0 d0VarA;
        int i7 = 1;
        this.f2745i = str;
        int i10 = 0;
        this.j = 0;
        if (isInEditMode()) {
            d0VarA = new d0(new d(i10, this, str), true);
        } else {
            String str2 = null;
            if (this.f2748m) {
                Context context = getContext();
                HashMap map = o.f2839a;
                String strK = okio.a.k("asset_", str);
                d0VarA = o.a(strK, new k(context.getApplicationContext(), str, strK, i7), null);
            } else {
                Context context2 = getContext();
                HashMap map2 = o.f2839a;
                d0VarA = o.a(null, new k(context2.getApplicationContext(), str, str2, i7), null);
            }
        }
        setCompositionTask(d0VarA);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.d = new i(this, 1);
        this.f2741e = new i(this, 0);
        this.f2743g = 0;
        this.f2744h = new x();
        this.f2746k = false;
        this.f2747l = false;
        this.f2748m = true;
        this.f2749n = new HashSet();
        this.f2750o = new HashSet();
        b(attributeSet, i7);
    }
}
