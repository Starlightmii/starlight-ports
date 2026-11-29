package com.oplus.anim;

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
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.g0;
import java.io.ByteArrayInputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public class EffectiveAnimationView extends AppCompatImageView {
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f5112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f5113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f5114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f5115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5116i;
    public final i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashSet f5122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashSet f5123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m f5124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f5125s;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f5128c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f5129e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f5130f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5131g;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f5126a);
            parcel.writeFloat(this.f5128c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.f5129e);
            parcel.writeInt(this.f5130f);
            parcel.writeInt(this.f5131g);
        }
    }

    public EffectiveAnimationView(Context context) {
        super(context);
        this.d = "";
        final int i7 = 0;
        this.f5112e = new j(this) { // from class: com.oplus.anim.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f5216b;

            {
                this.f5216b = this;
            }

            @Override // com.oplus.anim.j
            public final void a(Object obj) {
                int i10 = i7;
                EffectiveAnimationView effectiveAnimationView = this.f5216b;
                switch (i10) {
                    case 0:
                        EffectiveAnimationView.a(effectiveAnimationView, (Throwable) obj);
                        break;
                    default:
                        effectiveAnimationView.setComposition((a) obj);
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f5113f = new j(this) { // from class: com.oplus.anim.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f5216b;

            {
                this.f5216b = this;
            }

            @Override // com.oplus.anim.j
            public final void a(Object obj) {
                int i11 = i10;
                EffectiveAnimationView effectiveAnimationView = this.f5216b;
                switch (i11) {
                    case 0:
                        EffectiveAnimationView.a(effectiveAnimationView, (Throwable) obj);
                        break;
                    default:
                        effectiveAnimationView.setComposition((a) obj);
                        break;
                }
            }
        };
        this.f5114g = new o(this);
        this.f5116i = 0;
        this.j = new i();
        this.f5119m = false;
        this.f5120n = false;
        this.f5121o = true;
        this.f5122p = new HashSet();
        this.f5123q = new HashSet();
        d(null, R$attr.effectiveAnimationViewStyle);
    }

    public static void a(EffectiveAnimationView effectiveAnimationView, Throwable th) {
        na.b bVar = u7.f.f9683a;
        if ((th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException)) {
            u7.c.c("Unable to load composition.", th);
            return;
        }
        Log.d("EffectiveAnimationView", "Unable to parse composition callers:" + effectiveAnimationView.d);
        throw new IllegalStateException("Unable to parse composition", th);
    }

    private void setCompositionTask(m mVar) {
        this.f5122p.add(q.f5218a);
        this.f5125s = null;
        this.j.d();
        c();
        mVar.b(this.f5113f);
        mVar.a(this.f5114g);
        this.f5124r = mVar;
    }

    public final void b() {
        this.f5122p.add(q.f5222f);
        i iVar = this.j;
        iVar.f5165f.clear();
        iVar.f5162b.cancel();
        if (iVar.isVisible()) {
            return;
        }
        iVar.I = 1;
    }

    public final void c() {
        m mVar = this.f5124r;
        if (mVar != null) {
            j jVar = this.f5113f;
            synchronized (mVar) {
                mVar.f5212a.remove(jVar);
            }
            m mVar2 = this.f5124r;
            o oVar = this.f5114g;
            synchronized (mVar2) {
                mVar2.f5213b.remove(oVar);
            }
        }
    }

    public final void d(AttributeSet attributeSet, int i7) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.EffectiveAnimationView, i7, 0);
        this.f5121o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_cacheComposition, true);
        int i10 = R$styleable.EffectiveAnimationView_anim_rawRes;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
        int i11 = R$styleable.EffectiveAnimationView_anim_fileName;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i11);
        int i12 = R$styleable.EffectiveAnimationView_anim_url;
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i12);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("anim_rawRes and anim_fileName cannot be used at the same time. Please use only one at once.");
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
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.EffectiveAnimationView_anim_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_autoPlay, false)) {
            this.f5120n = true;
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_loop, false);
        i iVar = this.j;
        if (z10) {
            iVar.f5162b.setRepeatCount(-1);
        }
        int i13 = R$styleable.EffectiveAnimationView_anim_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i13, 1));
        }
        int i14 = R$styleable.EffectiveAnimationView_anim_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, -1));
        }
        int i15 = R$styleable.EffectiveAnimationView_anim_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i15, 1.0f));
        }
        int i16 = R$styleable.EffectiveAnimationView_anim_clipToCompositionBounds;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(i16, true));
        }
        int i17 = R$styleable.EffectiveAnimationView_anim_defaultFontFileExtension;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(i17));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.EffectiveAnimationView_anim_imageAssetsFolder));
        int i18 = R$styleable.EffectiveAnimationView_anim_progress;
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(i18);
        float f2 = typedArrayObtainStyledAttributes.getFloat(i18, 0.0f);
        if (zHasValue4) {
            this.f5122p.add(q.f5219b);
        }
        iVar.t(f2);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_enableMergePathsForKitKatAndAbove, false);
        if (iVar.f5170l != z11) {
            iVar.f5170l = z11;
            if (iVar.f5161a != null) {
                iVar.c();
            }
        }
        int i19 = R$styleable.EffectiveAnimationView_anim_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            iVar.a(new n7.f("**"), k.F, new q8.b(new g0(x1.d.q(getContext(), typedArrayObtainStyledAttributes.getResourceId(i19, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP), (byte) 0));
        }
        int i20 = R$styleable.EffectiveAnimationView_anim_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i20)) {
            int i21 = typedArrayObtainStyledAttributes.getInt(i20, 0);
            if (i21 >= z.values().length) {
                i21 = 0;
            }
            setRenderMode(z.values()[i21]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_ignoreDisabledSystemAnimations, false));
        int i22 = R$styleable.EffectiveAnimationView_anim_useCompositionFrameRate;
        if (typedArrayObtainStyledAttributes.hasValue(i22)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(i22, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        na.b bVar = u7.f.f9683a;
        iVar.f5163c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
        this.d = u7.f.d();
    }

    public final void e() {
        this.f5122p.add(q.f5222f);
        this.j.k();
    }

    public boolean getClipToCompositionBounds() {
        return this.j.f5172n;
    }

    public a getComposition() {
        return this.f5125s;
    }

    public long getDuration() {
        a aVar = this.f5125s;
        if (aVar != null) {
            return (long) aVar.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.j.f5162b.f9673i;
    }

    public String getImageAssetsFolder() {
        return this.j.f5167h;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.j.f5171m;
    }

    public float getMaxFrame() {
        return this.j.f5162b.b();
    }

    public float getMinFrame() {
        return this.j.f5162b.c();
    }

    public y getPerformanceTracker() {
        a aVar = this.j.f5161a;
        if (aVar != null) {
            return aVar.f5132a;
        }
        return null;
    }

    public float getProgress() {
        return this.j.f5162b.a();
    }

    public z getRenderMode() {
        return this.j.f5179u ? z.f5242c : z.f5241b;
    }

    public int getRepeatCount() {
        return this.j.f5162b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.j.f5162b.getRepeatMode();
    }

    public float getSpeed() {
        return this.j.f5162b.f9669e;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof i) {
            boolean z10 = ((i) drawable).f5179u;
            z zVar = z.f5242c;
            if ((z10 ? zVar : z.f5241b) == zVar) {
                this.j.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        i iVar = this.j;
        if (drawable2 == iVar) {
            super.invalidateDrawable(iVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f5120n) {
            return;
        }
        this.j.k();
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
        this.f5117k = savedState.f5126a;
        q qVar = q.f5218a;
        HashSet hashSet = this.f5122p;
        if (!hashSet.contains(qVar) && !TextUtils.isEmpty(this.f5117k)) {
            setAnimation(this.f5117k);
        }
        this.f5118l = savedState.f5127b;
        if (!hashSet.contains(qVar) && (i7 = this.f5118l) != 0) {
            setAnimation(i7);
        }
        if (!hashSet.contains(q.f5219b)) {
            this.j.t(savedState.f5128c);
        }
        if (!hashSet.contains(q.f5222f) && savedState.d) {
            e();
        }
        if (!hashSet.contains(q.f5221e)) {
            setImageAssetsFolder(savedState.f5129e);
        }
        if (!hashSet.contains(q.f5220c)) {
            setRepeatMode(savedState.f5130f);
        }
        if (hashSet.contains(q.d)) {
            return;
        }
        setRepeatCount(savedState.f5131g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z10;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5126a = this.f5117k;
        savedState.f5127b = this.f5118l;
        i iVar = this.j;
        savedState.f5128c = iVar.f5162b.a();
        boolean zIsVisible = iVar.isVisible();
        u7.a aVar = iVar.f5162b;
        if (zIsVisible) {
            z10 = aVar.f9677n;
        } else {
            int i7 = iVar.I;
            z10 = i7 == 2 || i7 == 3;
        }
        savedState.d = z10;
        savedState.f5129e = iVar.f5167h;
        savedState.f5130f = aVar.getRepeatMode();
        savedState.f5131g = aVar.getRepeatCount();
        return savedState;
    }

    public void setAnimation(int i7) {
        m mVarA;
        int i10 = 1;
        this.f5118l = i7;
        String str = null;
        this.f5117k = null;
        if (isInEditMode()) {
            mVarA = new m(new com.airbnb.lottie.f(this, i7, i10), true);
        } else if (this.f5121o) {
            Context context = getContext();
            String strI = t.i(context, i7);
            mVarA = t.a(strI, new com.airbnb.lottie.n(new WeakReference(context), context.getApplicationContext(), i7, strI, 1));
        } else {
            Context context2 = getContext();
            HashMap map = t.f5229a;
            mVarA = t.a(null, new com.airbnb.lottie.n(new WeakReference(context2), context2.getApplicationContext(), i7, str, 1));
        }
        setCompositionTask(mVarA);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(t.a(null, new com.airbnb.lottie.l(new ByteArrayInputStream(str.getBytes()), 1)));
    }

    public void setAnimationFromUrl(String str) {
        m mVarA;
        int i7 = 2;
        if (this.f5121o) {
            Context context = getContext();
            HashMap map = t.f5229a;
            String strK = okio.a.k("url_", str);
            mVarA = t.a(strK, new com.airbnb.lottie.k(context, str, strK, i7));
        } else {
            mVarA = t.a(null, new com.airbnb.lottie.k(getContext(), str, null, i7));
        }
        setCompositionTask(mVarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.j.f5177s = z10;
    }

    public void setCacheComposition(boolean z10) {
        this.f5121o = z10;
    }

    public void setClipToCompositionBounds(boolean z10) {
        i iVar = this.j;
        if (z10 != iVar.f5172n) {
            iVar.f5172n = z10;
            q7.c cVar = iVar.f5173o;
            if (cVar != null) {
                cVar.H = z10;
            }
            iVar.invalidateSelf();
        }
    }

    public void setComposition(a aVar) {
        i iVar = this.j;
        iVar.setCallback(this);
        this.f5125s = aVar;
        boolean z10 = true;
        this.f5119m = true;
        if (iVar.f5161a == aVar) {
            z10 = false;
        } else {
            iVar.H = true;
            iVar.d();
            iVar.f5161a = aVar;
            iVar.c();
            u7.a aVar2 = iVar.f5162b;
            boolean z11 = aVar2.f9676m == null;
            aVar2.f9676m = aVar;
            if (z11) {
                aVar2.k(Math.max(aVar2.f9674k, aVar.f5140k), Math.min(aVar2.f9675l, aVar.f5141l));
            } else {
                aVar2.k((int) aVar.f5140k, (int) aVar.f5141l);
            }
            float f2 = aVar2.f9673i;
            aVar2.f9673i = 0.0f;
            aVar2.f9672h = 0.0f;
            aVar2.j((int) f2);
            aVar2.h();
            iVar.t(aVar2.getAnimatedFraction());
            ArrayList arrayList = iVar.f5165f;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar != null) {
                    hVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            aVar.f5132a.f5237a = iVar.f5175q;
            iVar.e();
            Drawable.Callback callback = iVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(iVar);
            }
        }
        this.f5119m = false;
        if (getDrawable() != iVar || z10) {
            if (!z10) {
                boolean zI = iVar.i();
                setImageDrawable(null);
                setImageDrawable(iVar);
                if (zI) {
                    iVar.m();
                }
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it2 = this.f5123q.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        i iVar = this.j;
        iVar.f5169k = str;
        f0.c cVarH = iVar.h();
        if (cVarH != null) {
            cVarH.f5638b = str;
        }
    }

    public void setFailureListener(j jVar) {
        this.f5115h = jVar;
    }

    public void setFallbackResource(int i7) {
        this.f5116i = i7;
    }

    public void setFontAssetDelegate(v vVar) {
        f0.c cVar = this.j.f5168i;
    }

    public void setFontMap(Map<String, Typeface> map) {
        i iVar = this.j;
        if (map == iVar.j) {
            return;
        }
        iVar.j = map;
        iVar.invalidateSelf();
    }

    public void setFrame(int i7) {
        this.j.n(i7);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.j.d = z10;
    }

    public void setImageAssetDelegate(w wVar) {
        m7.a aVar = this.j.f5166g;
    }

    public void setImageAssetsFolder(String str) {
        this.j.f5167h = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        c();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        c();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i7) {
        c();
        super.setImageResource(i7);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.j.f5171m = z10;
    }

    public void setMaxFrame(int i7) {
        this.j.o(i7);
    }

    public void setMaxProgress(float f2) {
        i iVar = this.j;
        a aVar = iVar.f5161a;
        if (aVar == null) {
            iVar.f5165f.add(new c(iVar, f2, 2));
            return;
        }
        float fD = u7.e.d(aVar.f5140k, aVar.f5141l, f2);
        u7.a aVar2 = iVar.f5162b;
        aVar2.k(aVar2.f9674k, fD);
    }

    public void setMinAndMaxFrame(String str) {
        this.j.q(str);
    }

    public void setMinFrame(int i7) {
        this.j.r(i7);
    }

    public void setMinProgress(float f2) {
        i iVar = this.j;
        a aVar = iVar.f5161a;
        if (aVar == null) {
            iVar.f5165f.add(new c(iVar, f2, 0));
        } else {
            iVar.r((int) u7.e.d(aVar.f5140k, aVar.f5141l, f2));
        }
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        i iVar = this.j;
        if (iVar.f5176r == z10) {
            return;
        }
        iVar.f5176r = z10;
        q7.c cVar = iVar.f5173o;
        if (cVar != null) {
            cVar.r(z10);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        i iVar = this.j;
        iVar.f5175q = z10;
        a aVar = iVar.f5161a;
        if (aVar != null) {
            aVar.f5132a.f5237a = z10;
        }
    }

    public void setProgress(float f2) {
        this.f5122p.add(q.f5219b);
        this.j.t(f2);
    }

    public void setRenderMode(z zVar) {
        i iVar = this.j;
        iVar.f5178t = zVar;
        iVar.e();
    }

    public void setRepeatCount(int i7) {
        this.f5122p.add(q.d);
        this.j.f5162b.setRepeatCount(i7);
    }

    public void setRepeatMode(int i7) {
        this.f5122p.add(q.f5220c);
        this.j.f5162b.setRepeatMode(i7);
    }

    public void setSafeMode(boolean z10) {
        this.j.f5164e = z10;
    }

    public void setSpeed(float f2) {
        this.j.f5162b.f9669e = f2;
    }

    public void setTextDelegate(a0 a0Var) {
        this.j.getClass();
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.j.f5162b.f9678o = z10;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        i iVar;
        if (!this.f5119m && drawable == (iVar = this.j) && iVar.i()) {
            this.f5120n = false;
            iVar.j();
        } else if (!this.f5119m && (drawable instanceof i)) {
            i iVar2 = (i) drawable;
            if (iVar2.i()) {
                iVar2.j();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.j.p(str);
    }

    public void setMinFrame(String str) {
        this.j.s(str);
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = "";
        final int i7 = 0;
        this.f5112e = new j(this) { // from class: com.oplus.anim.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f5216b;

            {
                this.f5216b = this;
            }

            @Override // com.oplus.anim.j
            public final void a(Object obj) {
                int i11 = i7;
                EffectiveAnimationView effectiveAnimationView = this.f5216b;
                switch (i11) {
                    case 0:
                        EffectiveAnimationView.a(effectiveAnimationView, (Throwable) obj);
                        break;
                    default:
                        effectiveAnimationView.setComposition((a) obj);
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f5113f = new j(this) { // from class: com.oplus.anim.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f5216b;

            {
                this.f5216b = this;
            }

            @Override // com.oplus.anim.j
            public final void a(Object obj) {
                int i11 = i10;
                EffectiveAnimationView effectiveAnimationView = this.f5216b;
                switch (i11) {
                    case 0:
                        EffectiveAnimationView.a(effectiveAnimationView, (Throwable) obj);
                        break;
                    default:
                        effectiveAnimationView.setComposition((a) obj);
                        break;
                }
            }
        };
        this.f5114g = new o(this);
        this.f5116i = 0;
        this.j = new i();
        this.f5119m = false;
        this.f5120n = false;
        this.f5121o = true;
        this.f5122p = new HashSet();
        this.f5123q = new HashSet();
        d(attributeSet, R$attr.effectiveAnimationViewStyle);
    }

    public void setAnimation(String str) {
        m mVarA;
        int i7 = 3;
        int i10 = 1;
        this.f5117k = str;
        this.f5118l = 0;
        if (isInEditMode()) {
            mVarA = new m(new com.airbnb.lottie.d(i10, this, str), true);
        } else if (this.f5121o) {
            Context context = getContext();
            HashMap map = t.f5229a;
            String strK = okio.a.k("asset_", str);
            mVarA = t.a(strK, new com.airbnb.lottie.k(context.getApplicationContext(), str, strK, i7));
        } else {
            Context context2 = getContext();
            HashMap map2 = t.f5229a;
            mVarA = t.a(null, new com.airbnb.lottie.k(context2.getApplicationContext(), str, null, i7));
        }
        setCompositionTask(mVarA);
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.d = "";
        final int i10 = 0;
        this.f5112e = new j(this) { // from class: com.oplus.anim.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f5216b;

            {
                this.f5216b = this;
            }

            @Override // com.oplus.anim.j
            public final void a(Object obj) {
                int i11 = i10;
                EffectiveAnimationView effectiveAnimationView = this.f5216b;
                switch (i11) {
                    case 0:
                        EffectiveAnimationView.a(effectiveAnimationView, (Throwable) obj);
                        break;
                    default:
                        effectiveAnimationView.setComposition((a) obj);
                        break;
                }
            }
        };
        final int i11 = 1;
        this.f5113f = new j(this) { // from class: com.oplus.anim.n

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f5216b;

            {
                this.f5216b = this;
            }

            @Override // com.oplus.anim.j
            public final void a(Object obj) {
                int i12 = i11;
                EffectiveAnimationView effectiveAnimationView = this.f5216b;
                switch (i12) {
                    case 0:
                        EffectiveAnimationView.a(effectiveAnimationView, (Throwable) obj);
                        break;
                    default:
                        effectiveAnimationView.setComposition((a) obj);
                        break;
                }
            }
        };
        this.f5114g = new o(this);
        this.f5116i = 0;
        this.j = new i();
        this.f5119m = false;
        this.f5120n = false;
        this.f5121o = true;
        this.f5122p = new HashSet();
        this.f5123q = new HashSet();
        d(attributeSet, i7);
    }
}
