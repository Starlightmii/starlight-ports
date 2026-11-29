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
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public class EffectiveAnimationView extends AppCompatImageView {
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f7216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f7217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f7218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f7219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f7221j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f7222p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7223r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7224s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7225t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7226u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HashSet f7227v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final HashSet f7228w;
    public n x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public a f7229y;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new s();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f7230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7231b;
        public float c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f7232e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f7233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f7234g;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f7230a);
            parcel.writeFloat(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.f7232e);
            parcel.writeInt(this.f7233f);
            parcel.writeInt(this.f7234g);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UserActionTaken {
        public static final UserActionTaken PLAY_OPTION;
        public static final UserActionTaken SET_ANIMATION;
        public static final UserActionTaken SET_IMAGE_ASSETS;
        public static final UserActionTaken SET_PROGRESS;
        public static final UserActionTaken SET_REPEAT_COUNT;
        public static final UserActionTaken SET_REPEAT_MODE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ UserActionTaken[] f7235a;

        static {
            UserActionTaken userActionTaken = new UserActionTaken("SET_ANIMATION", 0);
            SET_ANIMATION = userActionTaken;
            UserActionTaken userActionTaken2 = new UserActionTaken("SET_PROGRESS", 1);
            SET_PROGRESS = userActionTaken2;
            UserActionTaken userActionTaken3 = new UserActionTaken("SET_REPEAT_MODE", 2);
            SET_REPEAT_MODE = userActionTaken3;
            UserActionTaken userActionTaken4 = new UserActionTaken("SET_REPEAT_COUNT", 3);
            SET_REPEAT_COUNT = userActionTaken4;
            UserActionTaken userActionTaken5 = new UserActionTaken("SET_IMAGE_ASSETS", 4);
            SET_IMAGE_ASSETS = userActionTaken5;
            UserActionTaken userActionTaken6 = new UserActionTaken("PLAY_OPTION", 5);
            PLAY_OPTION = userActionTaken6;
            f7235a = new UserActionTaken[]{userActionTaken, userActionTaken2, userActionTaken3, userActionTaken4, userActionTaken5, userActionTaken6};
        }

        public static UserActionTaken valueOf(String str) {
            return (UserActionTaken) Enum.valueOf(UserActionTaken.class, str);
        }

        public static UserActionTaken[] values() {
            return (UserActionTaken[]) f7235a.clone();
        }
    }

    public EffectiveAnimationView(Context context) {
        super(context);
        this.d = "";
        final int i9 = 0;
        this.f7216e = new j(this) { // from class: com.oplus.anim.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f7323b;

            {
                this.f7323b = this;
            }

            @Override // com.oplus.anim.j
            public final void onResult(Object obj) {
                int i10 = i9;
                EffectiveAnimationView effectiveAnimationView = this.f7323b;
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
        this.f7217f = new j(this) { // from class: com.oplus.anim.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f7323b;

            {
                this.f7323b = this;
            }

            @Override // com.oplus.anim.j
            public final void onResult(Object obj) {
                int i11 = i10;
                EffectiveAnimationView effectiveAnimationView = this.f7323b;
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
        this.f7218g = new r(this);
        this.f7220i = 0;
        this.f7221j = new i();
        this.f7224s = false;
        this.f7225t = false;
        this.f7226u = true;
        this.f7227v = new HashSet();
        this.f7228w = new HashSet();
        c(null, R$attr.effectiveAnimationViewStyle);
    }

    public static void a(EffectiveAnimationView effectiveAnimationView, Throwable th) {
        effectiveAnimationView.getClass();
        a8.b bVar = l8.f.f11410a;
        if ((th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException)) {
            l8.c.c("Unable to load composition.", th);
            return;
        }
        Log.d("EffectiveAnimationView", "Unable to parse composition callers:" + effectiveAnimationView.d);
        throw new IllegalStateException("Unable to parse composition", th);
    }

    private void setCompositionTask(n nVar) {
        this.f7227v.add(UserActionTaken.SET_ANIMATION);
        this.f7229y = null;
        this.f7221j.d();
        b();
        nVar.b(this.f7217f);
        nVar.a(this.f7218g);
        this.x = nVar;
    }

    public final void b() {
        n nVar = this.x;
        if (nVar != null) {
            j jVar = this.f7217f;
            synchronized (nVar) {
                nVar.f7319a.remove(jVar);
            }
            n nVar2 = this.x;
            r rVar = this.f7218g;
            synchronized (nVar2) {
                nVar2.f7320b.remove(rVar);
            }
        }
    }

    public final void c(AttributeSet attributeSet, int i9) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.EffectiveAnimationView, i9, 0);
        this.f7226u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_cacheComposition, true);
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
            this.f7225t = true;
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_loop, false);
        i iVar = this.f7221j;
        if (z10) {
            iVar.f7266b.setRepeatCount(-1);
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
        float f3 = typedArrayObtainStyledAttributes.getFloat(i18, 0.0f);
        if (zHasValue4) {
            this.f7227v.add(UserActionTaken.SET_PROGRESS);
        }
        iVar.t(f3);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_enableMergePathsForKitKatAndAbove, false);
        if (iVar.f7275s != z11) {
            iVar.f7275s = z11;
            if (iVar.f7265a != null) {
                iVar.c();
            }
        }
        int i19 = R$styleable.EffectiveAnimationView_anim_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            iVar.a(new f8.f("**"), k.F, new com.oplus.drs.core.rt.c(new d0(r.g.c(typedArrayObtainStyledAttributes.getResourceId(i19, -1), getContext()).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)));
        }
        int i20 = R$styleable.EffectiveAnimationView_anim_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i20)) {
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i20, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.EffectiveAnimationView_anim_ignoreDisabledSystemAnimations, false));
        int i21 = R$styleable.EffectiveAnimationView_anim_useCompositionFrameRate;
        if (typedArrayObtainStyledAttributes.hasValue(i21)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(i21, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        Context context = getContext();
        a8.b bVar = l8.f.f11410a;
        iVar.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
        this.d = l8.f.d();
    }

    public final void d() {
        this.f7227v.add(UserActionTaken.PLAY_OPTION);
        this.f7221j.k();
    }

    public final void e() {
        this.f7227v.add(UserActionTaken.PLAY_OPTION);
        this.f7221j.m();
    }

    public boolean getClipToCompositionBounds() {
        return this.f7221j.f7277u;
    }

    public a getComposition() {
        return this.f7229y;
    }

    public long getDuration() {
        a aVar = this.f7229y;
        if (aVar != null) {
            return (long) aVar.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.f7221j.f7266b.f11399i;
    }

    public String getImageAssetsFolder() {
        return this.f7221j.f7271i;
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f7221j.f7276t;
    }

    public float getMaxFrame() {
        return this.f7221j.f7266b.c();
    }

    public float getMinFrame() {
        return this.f7221j.f7266b.d();
    }

    public b0 getPerformanceTracker() {
        a aVar = this.f7221j.f7265a;
        if (aVar != null) {
            return aVar.f7237a;
        }
        return null;
    }

    public float getProgress() {
        return this.f7221j.f7266b.b();
    }

    public RenderMode getRenderMode() {
        return this.f7221j.B ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public int getRepeatCount() {
        return this.f7221j.f7266b.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.f7221j.f7266b.getRepeatMode();
    }

    public float getSpeed() {
        return this.f7221j.f7266b.f11395e;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof i) {
            if ((((i) drawable).B ? RenderMode.SOFTWARE : RenderMode.HARDWARE) == RenderMode.SOFTWARE) {
                this.f7221j.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        i iVar = this.f7221j;
        if (drawable2 == iVar) {
            super.invalidateDrawable(iVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f7225t) {
            return;
        }
        this.f7221j.k();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i9;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f7222p = savedState.f7230a;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        HashSet hashSet = this.f7227v;
        if (!hashSet.contains(userActionTaken) && !TextUtils.isEmpty(this.f7222p)) {
            setAnimation(this.f7222p);
        }
        this.f7223r = savedState.f7231b;
        if (!hashSet.contains(userActionTaken) && (i9 = this.f7223r) != 0) {
            setAnimation(i9);
        }
        if (!hashSet.contains(UserActionTaken.SET_PROGRESS)) {
            this.f7221j.t(savedState.c);
        }
        if (!hashSet.contains(UserActionTaken.PLAY_OPTION) && savedState.d) {
            d();
        }
        if (!hashSet.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f7232e);
        }
        if (!hashSet.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f7233f);
        }
        if (hashSet.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f7234g);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z10;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f7230a = this.f7222p;
        savedState.f7231b = this.f7223r;
        i iVar = this.f7221j;
        savedState.c = iVar.f7266b.b();
        boolean zIsVisible = iVar.isVisible();
        l8.a aVar = iVar.f7266b;
        if (zIsVisible) {
            z10 = aVar.f11404t;
        } else {
            EffectiveAnimationDrawable$OnVisibleAction effectiveAnimationDrawable$OnVisibleAction = iVar.f7268f;
            z10 = effectiveAnimationDrawable$OnVisibleAction == EffectiveAnimationDrawable$OnVisibleAction.PLAY || effectiveAnimationDrawable$OnVisibleAction == EffectiveAnimationDrawable$OnVisibleAction.RESUME;
        }
        savedState.d = z10;
        savedState.f7232e = iVar.f7271i;
        savedState.f7233f = aVar.getRepeatMode();
        savedState.f7234g = aVar.getRepeatCount();
        return savedState;
    }

    public void setAnimation(final int i9) {
        n nVarA;
        n nVar;
        this.f7223r = i9;
        final String str = null;
        this.f7222p = null;
        if (isInEditMode()) {
            nVar = new n(new Callable() { // from class: com.oplus.anim.q
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EffectiveAnimationView effectiveAnimationView = this.f7354a;
                    boolean z10 = effectiveAnimationView.f7226u;
                    int i10 = i9;
                    if (!z10) {
                        return x.e(effectiveAnimationView.getContext(), i10, null);
                    }
                    Context context = effectiveAnimationView.getContext();
                    return x.e(context, i10, x.i(i10, context));
                }
            }, true);
        } else {
            if (this.f7226u) {
                Context context = getContext();
                final String strI = x.i(i9, context);
                final WeakReference weakReference = new WeakReference(context);
                final Context applicationContext = context.getApplicationContext();
                nVarA = x.a(strI, new Callable() { // from class: com.oplus.anim.v
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Context context2 = (Context) weakReference.get();
                        if (context2 == null) {
                            context2 = applicationContext;
                        }
                        return x.e(context2, i9, strI);
                    }
                });
            } else {
                Context context2 = getContext();
                HashMap map = x.f7365a;
                final WeakReference weakReference2 = new WeakReference(context2);
                final Context applicationContext2 = context2.getApplicationContext();
                nVarA = x.a(null, new Callable() { // from class: com.oplus.anim.v
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Context context3 = (Context) weakReference2.get();
                        if (context3 == null) {
                            context3 = applicationContext2;
                        }
                        return x.e(context3, i9, str);
                    }
                });
            }
            nVar = nVarA;
        }
        setCompositionTask(nVar);
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setCompositionTask(x.a(null, new t(new ByteArrayInputStream(str.getBytes()), 0)));
    }

    public void setAnimationFromUrl(String str) {
        n nVarA;
        if (this.f7226u) {
            Context context = getContext();
            HashMap map = x.f7365a;
            String strD = androidx.view.e.D("url_", str);
            nVarA = x.a(strD, new u(context, 0, str, strD));
        } else {
            nVarA = x.a(null, new u(getContext(), 0, str, null));
        }
        setCompositionTask(nVarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f7221j.f7281z = z10;
    }

    public void setCacheComposition(boolean z10) {
        this.f7226u = z10;
    }

    public void setClipToCompositionBounds(boolean z10) {
        i iVar = this.f7221j;
        if (z10 != iVar.f7277u) {
            iVar.f7277u = z10;
            i8.e eVar = iVar.f7278v;
            if (eVar != null) {
                eVar.H = z10;
            }
            iVar.invalidateSelf();
        }
    }

    public void setComposition(a aVar) {
        i iVar = this.f7221j;
        iVar.setCallback(this);
        this.f7229y = aVar;
        boolean z10 = true;
        this.f7224s = true;
        if (iVar.f7265a == aVar) {
            z10 = false;
        } else {
            iVar.O = true;
            iVar.d();
            iVar.f7265a = aVar;
            iVar.c();
            l8.a aVar2 = iVar.f7266b;
            boolean z11 = aVar2.f11403s == null;
            aVar2.f11403s = aVar;
            if (z11) {
                aVar2.n(Math.max(aVar2.f11401p, aVar.f7245k), Math.min(aVar2.f11402r, aVar.f7246l));
            } else {
                aVar2.n((int) aVar.f7245k, (int) aVar.f7246l);
            }
            float f3 = aVar2.f11399i;
            aVar2.f11399i = 0.0f;
            aVar2.f11398h = 0.0f;
            aVar2.l((int) f3);
            aVar2.i();
            iVar.t(aVar2.getAnimatedFraction());
            ArrayList arrayList = iVar.f7269g;
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar != null) {
                    hVar.run();
                }
                it.remove();
            }
            arrayList.clear();
            aVar.f7237a.f7252a = iVar.x;
            iVar.e();
            Drawable.Callback callback = iVar.getCallback();
            if (callback instanceof ImageView) {
                ImageView imageView = (ImageView) callback;
                imageView.setImageDrawable(null);
                imageView.setImageDrawable(iVar);
            }
        }
        this.f7224s = false;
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
            Iterator it2 = this.f7228w.iterator();
            if (it2.hasNext()) {
                throw androidx.view.e.e(it2);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        i iVar = this.f7221j;
        iVar.f7274r = str;
        com.oplus.ota.enterprise.download.b bVarH = iVar.h();
        if (bVarH != null) {
            bVarH.f8020f = str;
        }
    }

    public void setFailureListener(j jVar) {
        this.f7219h = jVar;
    }

    public void setFallbackResource(int i9) {
        this.f7220i = i9;
    }

    public void setFontAssetDelegate(z zVar) {
        com.oplus.ota.enterprise.download.b bVar = this.f7221j.f7272j;
    }

    public void setFontMap(Map<String, Typeface> map) {
        i iVar = this.f7221j;
        if (map == iVar.f7273p) {
            return;
        }
        iVar.f7273p = map;
        iVar.invalidateSelf();
    }

    public void setFrame(int i9) {
        this.f7221j.n(i9);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f7221j.d = z10;
    }

    public void setImageAssetDelegate(a0 a0Var) {
        e8.a aVar = this.f7221j.f7270h;
    }

    public void setImageAssetsFolder(String str) {
        this.f7221j.f7271i = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        b();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        b();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i9) {
        b();
        super.setImageResource(i9);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f7221j.f7276t = z10;
    }

    public void setMaxFrame(int i9) {
        this.f7221j.o(i9);
    }

    public void setMaxProgress(float f3) {
        i iVar = this.f7221j;
        a aVar = iVar.f7265a;
        if (aVar == null) {
            iVar.f7269g.add(new c(iVar, f3, 2));
            return;
        }
        float fD = l8.e.d(aVar.f7245k, aVar.f7246l, f3);
        l8.a aVar2 = iVar.f7266b;
        aVar2.n(aVar2.f11401p, fD);
    }

    public void setMinAndMaxFrame(String str) {
        this.f7221j.q(str);
    }

    public void setMinFrame(int i9) {
        this.f7221j.r(i9);
    }

    public void setMinProgress(float f3) {
        i iVar = this.f7221j;
        a aVar = iVar.f7265a;
        if (aVar == null) {
            iVar.f7269g.add(new c(iVar, f3, 0));
        } else {
            iVar.r((int) l8.e.d(aVar.f7245k, aVar.f7246l, f3));
        }
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        i iVar = this.f7221j;
        if (iVar.f7280y == z10) {
            return;
        }
        iVar.f7280y = z10;
        i8.e eVar = iVar.f7278v;
        if (eVar != null) {
            eVar.r(z10);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        i iVar = this.f7221j;
        iVar.x = z10;
        a aVar = iVar.f7265a;
        if (aVar != null) {
            aVar.f7237a.f7252a = z10;
        }
    }

    public void setProgress(float f3) {
        this.f7227v.add(UserActionTaken.SET_PROGRESS);
        this.f7221j.t(f3);
    }

    public void setRenderMode(RenderMode renderMode) {
        i iVar = this.f7221j;
        iVar.A = renderMode;
        iVar.e();
    }

    public void setRepeatCount(int i9) {
        this.f7227v.add(UserActionTaken.SET_REPEAT_COUNT);
        this.f7221j.f7266b.setRepeatCount(i9);
    }

    public void setRepeatMode(int i9) {
        this.f7227v.add(UserActionTaken.SET_REPEAT_MODE);
        this.f7221j.f7266b.setRepeatMode(i9);
    }

    public void setSafeMode(boolean z10) {
        this.f7221j.f7267e = z10;
    }

    public void setSpeed(float f3) {
        this.f7221j.f7266b.f11395e = f3;
    }

    public void setTextDelegate(e0 e0Var) {
        this.f7221j.getClass();
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f7221j.f7266b.f11405u = z10;
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        i iVar;
        if (!this.f7224s && drawable == (iVar = this.f7221j) && iVar.i()) {
            this.f7225t = false;
            iVar.j();
        } else if (!this.f7224s && (drawable instanceof i)) {
            i iVar2 = (i) drawable;
            if (iVar2.i()) {
                iVar2.j();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void setMaxFrame(String str) {
        this.f7221j.p(str);
    }

    public void setMinFrame(String str) {
        this.f7221j.s(str);
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = "";
        final int i9 = 0;
        this.f7216e = new j(this) { // from class: com.oplus.anim.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f7323b;

            {
                this.f7323b = this;
            }

            @Override // com.oplus.anim.j
            public final void onResult(Object obj) {
                int i11 = i9;
                EffectiveAnimationView effectiveAnimationView = this.f7323b;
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
        this.f7217f = new j(this) { // from class: com.oplus.anim.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f7323b;

            {
                this.f7323b = this;
            }

            @Override // com.oplus.anim.j
            public final void onResult(Object obj) {
                int i11 = i10;
                EffectiveAnimationView effectiveAnimationView = this.f7323b;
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
        this.f7218g = new r(this);
        this.f7220i = 0;
        this.f7221j = new i();
        this.f7224s = false;
        this.f7225t = false;
        this.f7226u = true;
        this.f7227v = new HashSet();
        this.f7228w = new HashSet();
        c(attributeSet, R$attr.effectiveAnimationViewStyle);
    }

    public void setAnimation(final String str) {
        n nVarA;
        n nVar;
        this.f7222p = str;
        this.f7223r = 0;
        if (isInEditMode()) {
            nVar = new n(new Callable() { // from class: com.oplus.anim.p
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EffectiveAnimationView effectiveAnimationView = this.f7324a;
                    boolean z10 = effectiveAnimationView.f7226u;
                    String str2 = str;
                    if (!z10) {
                        return x.b(effectiveAnimationView.getContext(), str2, null);
                    }
                    Context context = effectiveAnimationView.getContext();
                    HashMap map = x.f7365a;
                    return x.b(context, str2, "asset_" + str2);
                }
            }, true);
        } else {
            if (this.f7226u) {
                Context context = getContext();
                HashMap map = x.f7365a;
                String strD = androidx.view.e.D("asset_", str);
                nVarA = x.a(strD, new u(context.getApplicationContext(), 1, str, strD));
            } else {
                Context context2 = getContext();
                HashMap map2 = x.f7365a;
                nVarA = x.a(null, new u(context2.getApplicationContext(), 1, str, null));
            }
            nVar = nVarA;
        }
        setCompositionTask(nVar);
    }

    public EffectiveAnimationView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.d = "";
        final int i10 = 0;
        this.f7216e = new j(this) { // from class: com.oplus.anim.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f7323b;

            {
                this.f7323b = this;
            }

            @Override // com.oplus.anim.j
            public final void onResult(Object obj) {
                int i11 = i10;
                EffectiveAnimationView effectiveAnimationView = this.f7323b;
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
        this.f7217f = new j(this) { // from class: com.oplus.anim.o

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EffectiveAnimationView f7323b;

            {
                this.f7323b = this;
            }

            @Override // com.oplus.anim.j
            public final void onResult(Object obj) {
                int i12 = i11;
                EffectiveAnimationView effectiveAnimationView = this.f7323b;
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
        this.f7218g = new r(this);
        this.f7220i = 0;
        this.f7221j = new i();
        this.f7224s = false;
        this.f7225t = false;
        this.f7226u = true;
        this.f7227v = new HashSet();
        this.f7228w = new HashSet();
        c(attributeSet, i9);
    }
}
