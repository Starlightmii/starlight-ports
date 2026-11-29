package com.oplus.systemui.plugins.r8;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import com.oplus.systemui.plugins.R;
import com.oplus.vfxsdk.naive.coe.api.ICOEEngineListener;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import com.oplus.vfxsdk.naive.coe.engine.RenderPass;
import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;
import com.oplus.vfxsdk.naive.coe.engine.Texture;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractTextureViewSurfaceTextureListenerC0084c3 extends TextureView implements TextureView.SurfaceTextureListener, Application.ActivityLifecycleCallbacks {
    public static final C0056b3 Companion = new C0056b3();
    public static final String TAG = "VFX:BaseTextureView";
    private boolean _autoGC;
    private boolean _autoStopWhenLock;
    private int _caps;
    private BaseRenderer _renderer;
    private ICOEEngineListener coeEngineListener;
    private NativeEngine engine;
    private boolean isPlaying;
    private CopyOnWriteArrayList<BaseRenderer> layers;
    private final Handler mainHandler;
    private PowerManager powerManager;
    private BroadcastReceiver screenStateReceiver;
    private Surface surface;
    private int surfaceHeight;
    private int surfaceHeightLimit;
    private double surfaceSizeRadio;
    private SurfaceTexture surfaceTex;
    private int surfaceWidth;
    private int surfaceWidthLimit;
    private long textureViewInitTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTextureViewSurfaceTextureListenerC0084c3(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        a(context);
    }

    public static /* synthetic */ RenderPass createRenderPass$default(AbstractTextureViewSurfaceTextureListenerC0084c3 abstractTextureViewSurfaceTextureListenerC0084c3, String str, String str2, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRenderPass");
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return abstractTextureViewSurfaceTextureListenerC0084c3.createRenderPass(str, str2, i, z);
    }

    public static /* synthetic */ Texture createTexture$default(AbstractTextureViewSurfaceTextureListenerC0084c3 abstractTextureViewSurfaceTextureListenerC0084c3, String str, boolean z, TexCreateInfo.WrapMode wrapMode, TexCreateInfo.FilterMode filterMode, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTexture");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            wrapMode = TexCreateInfo.WrapMode.REPEAT;
        }
        if ((i & 8) != 0) {
            filterMode = TexCreateInfo.FilterMode.NEAREST;
        }
        return abstractTextureViewSurfaceTextureListenerC0084c3.createTexture(str, z, wrapMode, filterMode);
    }

    private final void setAttrsValues(AttributeSet attributeSet) {
        if (attributeSet == null) {
            Log.d(TAG, "Don't set custom attribute");
            return;
        }
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (attributeSet.getAttributeNameResource(i) == R.attr.caps) {
                setCaps(attributeSet.getAttributeIntValue(i, 0));
            }
        }
        Log.d(TAG, "config: caps: " + getCaps());
    }

    public final void a(Context context) {
        R9 r9;
        this.textureViewInitTime = System.currentTimeMillis();
        Trace.beginSection("init");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>init");
        setSurfaceTextureListener(this);
        setOpaque(false);
        initEngine();
        this.powerManager = (PowerManager) context.getSystemService("power");
        this.screenStateReceiver = new com.oplus.systemui.livealert.seedling.origin.q(3, this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        context.registerReceiver(this.screenStateReceiver, intentFilter);
        if (context instanceof Activity) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>registerActivityLifecycleCallbacks");
            ((Activity) context).registerActivityLifecycleCallbacks(this);
        }
        Trace.endSection();
        NativeEngine nativeEngine = this.engine;
        Intrinsics.checkNotNull(nativeEngine);
        long nativeHandle = nativeEngine.getNativeHandle();
        com.heytap.log.collect.auto.d dVar = Im.a;
        Object obj = ((HashMap) dVar.d).get(Long.valueOf(nativeHandle));
        HashMap map = (HashMap) dVar.d;
        if (obj != null) {
            Object obj2 = map.get(Long.valueOf(nativeHandle));
            Intrinsics.checkNotNull(obj2);
            r9 = (R9) obj2;
        } else {
            R9 r10 = new R9();
            map.put(Long.valueOf(nativeHandle), r10);
            r9 = r10;
        }
        if (r9 != null) {
            System.currentTimeMillis();
        }
    }

    public final RenderPass createRenderPass(String vertexFilePath, String fragmentFilePath, int i, boolean z) {
        Intrinsics.checkNotNullParameter(vertexFilePath, "vertexFilePath");
        Intrinsics.checkNotNullParameter(fragmentFilePath, "fragmentFilePath");
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            return new RenderPass(nativeEngine.getNativeHandle(), vertexFilePath, fragmentFilePath, i, z);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Texture createTexture(String assetFileName, boolean z, TexCreateInfo.WrapMode wrapMode, TexCreateInfo.FilterMode filterMode) throws IOException {
        ByteBuffer byteBufferAllocateDirect;
        Context context;
        Intrinsics.checkNotNullParameter(assetFileName, "fileName");
        Intrinsics.checkNotNullParameter(wrapMode, "wrapMode");
        Intrinsics.checkNotNullParameter(filterMode, "filterMode");
        TexCreateInfo texCreateInfo = new TexCreateInfo();
        texCreateInfo.setTexturePath(assetFileName);
        texCreateInfo.setFlipY(z);
        texCreateInfo.setWrapMode(wrapMode);
        texCreateInfo.setFilterMode(filterMode);
        String strSubstring = assetFileName.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) assetFileName, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        try {
            switch (strSubstring.hashCode()) {
                case 1475827:
                    if (strSubstring.equals(".jpg")) {
                    }
                    return createTexture(texCreateInfo);
                case 1481531:
                    if (strSubstring.equals(".png")) {
                    }
                    return createTexture(texCreateInfo);
                case 45485903:
                    if (strSubstring.equals(".astc")) {
                        texCreateInfo.setPixelFormat(TexCreateInfo.PixelFormat.ASTC_6x6_LDR);
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(assetFileName, "assetFileName");
                        try {
                            InputStream inputStreamOpen = context2.getAssets().open(assetFileName);
                            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpen);
                            byteBufferAllocateDirect = ByteBuffer.allocateDirect(inputStreamOpen.available());
                            readableByteChannelNewChannel.read(byteBufferAllocateDirect);
                            byteBufferAllocateDirect.flip();
                            readableByteChannelNewChannel.close();
                            inputStreamOpen.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                            byteBufferAllocateDirect = null;
                        }
                        texCreateInfo.setRawBuffer(byteBufferAllocateDirect);
                        break;
                    }
                    return createTexture(texCreateInfo);
                case 46127306:
                    if (strSubstring.equals(".webp")) {
                    }
                    return createTexture(texCreateInfo);
                default:
                    return createTexture(texCreateInfo);
            }
            InputStream inputStreamOpen2 = context.getAssets().open(assetFileName);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen2);
            inputStreamOpen2.close();
            texCreateInfo.setBitmap(bitmapDecodeStream);
            return createTexture(texCreateInfo);
        } catch (IOException e2) {
            throw new IOException(e2);
        }
        context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetFileName, "fileName");
    }

    public final boolean getAutoGC() {
        return this._autoGC;
    }

    public final boolean getAutoStopWhenLock() {
        return this._autoStopWhenLock;
    }

    public final int getCaps() {
        return this._caps;
    }

    public final ICOEEngineListener getCoeEngineListener() {
        return null;
    }

    public final NativeEngine getEngine() {
        return this.engine;
    }

    public String[] getFeatures() {
        return null;
    }

    public final CopyOnWriteArrayList<BaseRenderer> getLayers() {
        return this.layers;
    }

    public final Handler getMainHandler() {
        return this.mainHandler;
    }

    public final BaseRenderer getRenderer() {
        return this._renderer;
    }

    public final int getSurfaceHeight() {
        return this.surfaceHeight;
    }

    public final int getSurfaceHeightLimit() {
        return this.surfaceHeightLimit;
    }

    public final double getSurfaceSizeRadio() {
        return this.surfaceSizeRadio;
    }

    public final int getSurfaceWidth() {
        return this.surfaceWidth;
    }

    public final int getSurfaceWidthLimit() {
        return this.surfaceWidthLimit;
    }

    public void initEngine() {
        R9 r9;
        synchronized (this) {
            try {
                if (this.engine == null) {
                    Trace.beginSection("initEngine");
                    System.currentTimeMillis();
                    NativeEngine nativeEngine = new NativeEngine(getCaps());
                    this.engine = nativeEngine;
                    nativeEngine.attachAssetManager(getContext().getAssets());
                    NativeEngine nativeEngine2 = this.engine;
                    if (nativeEngine2 != null) {
                        nativeEngine2.attachClassLoader(getContext().getClassLoader());
                    }
                    String[] features = getFeatures();
                    if (features != null) {
                        NativeEngine nativeEngine3 = this.engine;
                        if (nativeEngine3 != null) {
                            nativeEngine3.initEngine(features);
                        }
                    } else {
                        NativeEngine nativeEngine4 = this.engine;
                        if (nativeEngine4 != null) {
                            nativeEngine4.initEngine();
                        }
                    }
                    initRenderer();
                    Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>engine init");
                    if (this.surface != null) {
                        NativeEngine nativeEngine5 = this.engine;
                        if (nativeEngine5 != null) {
                            nativeEngine5.setViewport(this.surfaceWidth, this.surfaceHeight);
                        }
                        NativeEngine nativeEngine6 = this.engine;
                        if (nativeEngine6 != null) {
                            nativeEngine6.setSurface(this.surface);
                        }
                        Iterator<T> it = this.layers.iterator();
                        while (it.hasNext()) {
                            ((BaseRenderer) it.next()).onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
                        }
                    }
                    System.currentTimeMillis();
                    NativeEngine nativeEngine7 = this.engine;
                    Intrinsics.checkNotNull(nativeEngine7);
                    long nativeHandle = nativeEngine7.getNativeHandle();
                    com.heytap.log.collect.auto.d dVar = Im.a;
                    com.heytap.log.collect.auto.d dVar2 = Im.a;
                    Object obj = ((HashMap) dVar2.d).get(Long.valueOf(nativeHandle));
                    HashMap map = (HashMap) dVar2.d;
                    if (obj != null) {
                        Object obj2 = map.get(Long.valueOf(nativeHandle));
                        Intrinsics.checkNotNull(obj2);
                        r9 = (R9) obj2;
                    } else {
                        R9 r10 = new R9();
                        map.put(Long.valueOf(nativeHandle), r10);
                        r9 = r10;
                    }
                    if (r9 != null) {
                        NativeEngine nativeEngine8 = this.engine;
                        Intrinsics.checkNotNull(nativeEngine8);
                        nativeEngine8.getNativeHandle();
                    }
                    Trace.endSection();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void initRenderer();

    public final boolean isPlaying() {
        return this.engine != null && this.isPlaying;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mainHandler.postDelayed(new com.oplus.systemui.livealert.seedling.origin.x(3, this), 16L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void onDestroy() {
        releaseEngine();
        try {
            getContext().unregisterReceiver(this.screenStateReceiver);
        } catch (Exception e) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>unregisterReceiver error: " + e);
        }
        try {
            if (getContext() instanceof Activity) {
                Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>unregisterActivityLifecycleCallbacks");
                Context context = getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.unregisterActivityLifecycleCallbacks(this);
                }
            }
        } catch (Exception e2) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>unregisterActivityLifecycleCallbacks error: " + e2);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onDetachedFromWindow");
        super.onDetachedFromWindow();
        if (getAutoGC()) {
            Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onDetachedFromWindow, do auto destroy");
            onDestroy();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        R9 r9;
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onSurfaceTextureAvailable");
        this.surfaceWidthLimit = i;
        this.surfaceHeightLimit = i2;
        this.surfaceTex = surfaceTexture;
        double d = this.surfaceSizeRadio;
        int i3 = (int) (((double) i) * d);
        this.surfaceWidth = i3;
        int i4 = (int) (((double) i2) * d);
        this.surfaceHeight = i4;
        surfaceTexture.setDefaultBufferSize(i3, i4);
        this.surface = new Surface(surfaceTexture);
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            nativeEngine.setViewport(this.surfaceWidth, this.surfaceHeight);
        }
        NativeEngine nativeEngine2 = this.engine;
        if (nativeEngine2 != null) {
            nativeEngine2.setSurface(this.surface);
        }
        NativeEngine nativeEngine3 = this.engine;
        if (nativeEngine3 != null) {
            nativeEngine3.setScreenSize(i, i2);
        }
        NativeEngine nativeEngine4 = this.engine;
        if (nativeEngine4 != null) {
            Intrinsics.checkNotNull(nativeEngine4);
            long nativeHandle = nativeEngine4.getNativeHandle();
            com.heytap.log.collect.auto.d dVar = Im.a;
            com.heytap.log.collect.auto.d dVar2 = Im.a;
            Object obj = ((HashMap) dVar2.d).get(Long.valueOf(nativeHandle));
            HashMap map = (HashMap) dVar2.d;
            if (obj != null) {
                Object obj2 = map.get(Long.valueOf(nativeHandle));
                Intrinsics.checkNotNull(obj2);
                r9 = (R9) obj2;
            } else {
                R9 r10 = new R9();
                map.put(Long.valueOf(nativeHandle), r10);
                r9 = r10;
            }
            if (r9 != null) {
                System.currentTimeMillis();
            }
        }
        Iterator<T> it = this.layers.iterator();
        while (it.hasNext()) {
            ((BaseRenderer) it.next()).onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onSurfaceTextureDestroyed");
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            nativeEngine.setSurface(null);
        }
        Surface surface2 = this.surface;
        if (surface2 != null) {
            surface2.release();
        }
        this.surface = null;
        SurfaceTexture surfaceTexture = this.surfaceTex;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.surfaceTex = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>onSurfaceTextureSizeChanged");
        if (this.surfaceWidthLimit == i && this.surfaceHeightLimit == i2) {
            return;
        }
        this.surfaceWidthLimit = i;
        this.surfaceHeightLimit = i2;
        double d = this.surfaceSizeRadio;
        int i3 = (int) (((double) i) * d);
        this.surfaceWidth = i3;
        int i4 = (int) (((double) i2) * d);
        this.surfaceHeight = i4;
        surfaceTexture.setDefaultBufferSize(i3, i4);
        this.surface = new Surface(surfaceTexture);
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            nativeEngine.setViewport(this.surfaceWidth, this.surfaceHeight);
        }
        NativeEngine nativeEngine2 = this.engine;
        if (nativeEngine2 != null) {
            nativeEngine2.setSurface(this.surface);
        }
        NativeEngine nativeEngine3 = this.engine;
        if (nativeEngine3 != null) {
            nativeEngine3.setScreenSize(i, i2);
        }
        Iterator<T> it = this.layers.iterator();
        while (it.hasNext()) {
            ((BaseRenderer) it.next()).onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    public final void refreshSurface() {
        SurfaceTexture surfaceTexture = this.surfaceTex;
        if (surfaceTexture == null || surfaceTexture == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(this.surfaceWidth, this.surfaceHeight);
    }

    public Integer releaseEngine() {
        Integer numValueOf;
        R9 r9;
        synchronized (this) {
            try {
                numValueOf = null;
                if (this.engine != null) {
                    System.currentTimeMillis();
                    Iterator<T> it = this.layers.iterator();
                    while (it.hasNext()) {
                        ((BaseRenderer) it.next()).onDestroy();
                    }
                    this.layers.clear();
                    NativeEngine nativeEngine = this.engine;
                    if (nativeEngine != null) {
                        nativeEngine.destroyEngine();
                    }
                    NativeEngine nativeEngine2 = this.engine;
                    Intrinsics.checkNotNull(nativeEngine2);
                    long nativeHandle = nativeEngine2.getNativeHandle();
                    com.heytap.log.collect.auto.d dVar = Im.a;
                    com.heytap.log.collect.auto.d dVar2 = Im.a;
                    Object obj = ((HashMap) dVar2.d).get(Long.valueOf(nativeHandle));
                    HashMap map = (HashMap) dVar2.d;
                    if (obj != null) {
                        Object obj2 = map.get(Long.valueOf(nativeHandle));
                        Intrinsics.checkNotNull(obj2);
                        r9 = (R9) obj2;
                    } else {
                        R9 r10 = new R9();
                        map.put(Long.valueOf(nativeHandle), r10);
                        r9 = r10;
                    }
                    if (r9 != null) {
                        System.currentTimeMillis();
                    }
                    this.engine = null;
                    numValueOf = Integer.valueOf(Log.d("VFX:COE_LOGGER", "VFX:BaseTextureView=>engine destroyed"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return numValueOf;
    }

    public final void setAutoGC(boolean z) {
        this._autoGC = z;
    }

    public final void setAutoStopWhenLock(boolean z) {
        this._autoStopWhenLock = z;
    }

    public final void setCaps(int i) {
        this._caps = i;
    }

    public final void setCoeEngineListener(ICOEEngineListener iCOEEngineListener) {
    }

    public final void setEngine(NativeEngine nativeEngine) {
        this.engine = nativeEngine;
    }

    public final void setEngineListener(ICOEEngineListener iCOEEngineListener) {
    }

    public final Unit setFPS(int i) {
        Unit unit;
        synchronized (this) {
            NativeEngine nativeEngine = this.engine;
            if (nativeEngine != null) {
                nativeEngine.setFPS(i);
                unit = Unit.a;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    public final void setLayers(CopyOnWriteArrayList<BaseRenderer> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.layers = copyOnWriteArrayList;
    }

    public final void setRenderer(BaseRenderer baseRenderer) {
        NativeEngine nativeEngine;
        this._renderer = baseRenderer;
        if (baseRenderer == null || (nativeEngine = this.engine) == null) {
            return;
        }
        nativeEngine.addCallback(baseRenderer);
    }

    public final void setSurfaceHeight(int i) {
        this.surfaceHeight = i;
    }

    public final void setSurfaceHeightLimit(int i) {
        this.surfaceHeightLimit = i;
    }

    public final void setSurfaceRatio(double d) {
        this.surfaceSizeRadio = d;
        SurfaceTexture surfaceTexture = this.surfaceTex;
        if (surfaceTexture != null) {
            int i = (int) (((double) this.surfaceWidthLimit) * d);
            this.surfaceWidth = i;
            int i2 = (int) (((double) this.surfaceHeightLimit) * d);
            this.surfaceHeight = i2;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(i, i2);
            }
            this.surface = new Surface(this.surfaceTex);
            NativeEngine nativeEngine = this.engine;
            if (nativeEngine != null) {
                nativeEngine.setViewport(this.surfaceWidth, this.surfaceHeight);
            }
            NativeEngine nativeEngine2 = this.engine;
            if (nativeEngine2 != null) {
                nativeEngine2.setSurface(this.surface);
            }
            Iterator<T> it = this.layers.iterator();
            while (it.hasNext()) {
                ((BaseRenderer) it.next()).onSizeChanged(this.surfaceWidth, this.surfaceHeight, getWidth(), getHeight());
            }
        }
    }

    public final void setSurfaceSizeRadio(double d) {
        this.surfaceSizeRadio = d;
    }

    public final void setSurfaceWidth(int i) {
        this.surfaceWidth = i;
    }

    public final void setSurfaceWidthLimit(int i) {
        this.surfaceWidthLimit = i;
    }

    public final Unit start() {
        Unit unit;
        R9 r9;
        synchronized (this) {
            System.currentTimeMillis();
            NativeEngine nativeEngine = this.engine;
            unit = null;
            if (nativeEngine != null) {
                nativeEngine.startEngine();
                this.isPlaying = true;
                long nativeHandle = nativeEngine.getNativeHandle();
                com.heytap.log.collect.auto.d dVar = Im.a;
                com.heytap.log.collect.auto.d dVar2 = Im.a;
                Object obj = ((HashMap) dVar2.d).get(Long.valueOf(nativeHandle));
                HashMap map = (HashMap) dVar2.d;
                if (obj != null) {
                    Object obj2 = map.get(Long.valueOf(nativeHandle));
                    Intrinsics.checkNotNull(obj2);
                    r9 = (R9) obj2;
                } else {
                    R9 r10 = new R9();
                    map.put(Long.valueOf(nativeHandle), r10);
                    r9 = r10;
                }
                if (r9 != null) {
                    System.currentTimeMillis();
                    unit = Unit.a;
                }
            }
        }
        return unit;
    }

    public final Unit stop() {
        Unit unit;
        R9 r9;
        synchronized (this) {
            System.currentTimeMillis();
            NativeEngine nativeEngine = this.engine;
            unit = null;
            if (nativeEngine != null) {
                nativeEngine.stopEngine();
                this.isPlaying = false;
                long nativeHandle = nativeEngine.getNativeHandle();
                com.heytap.log.collect.auto.d dVar = Im.a;
                com.heytap.log.collect.auto.d dVar2 = Im.a;
                Object obj = ((HashMap) dVar2.d).get(Long.valueOf(nativeHandle));
                HashMap map = (HashMap) dVar2.d;
                if (obj != null) {
                    Object obj2 = map.get(Long.valueOf(nativeHandle));
                    Intrinsics.checkNotNull(obj2);
                    r9 = (R9) obj2;
                } else {
                    R9 r10 = new R9();
                    map.put(Long.valueOf(nativeHandle), r10);
                    r9 = r10;
                }
                if (r9 != null) {
                    System.currentTimeMillis();
                    unit = Unit.a;
                }
            }
        }
        return unit;
    }

    public static /* synthetic */ RenderPass createRenderPass$default(AbstractTextureViewSurfaceTextureListenerC0084c3 abstractTextureViewSurfaceTextureListenerC0084c3, String str, String str2, ByteBuffer byteBuffer, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createRenderPass");
        }
        if ((i2 & 16) != 0) {
            z = false;
        }
        return abstractTextureViewSurfaceTextureListenerC0084c3.createRenderPass(str, str2, byteBuffer, i, z);
    }

    public final RenderPass createRenderPass(String vertexFilePath, String fragmentFilePath, ByteBuffer mesh, int i, boolean z) {
        Intrinsics.checkNotNullParameter(vertexFilePath, "vertexFilePath");
        Intrinsics.checkNotNullParameter(fragmentFilePath, "fragmentFilePath");
        Intrinsics.checkNotNullParameter(mesh, "mesh");
        NativeEngine nativeEngine = this.engine;
        if (nativeEngine != null) {
            return new RenderPass(nativeEngine.getNativeHandle(), vertexFilePath, fragmentFilePath, i, z, mesh);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTextureViewSurfaceTextureListenerC0084c3(Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        setCaps(i);
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTextureViewSurfaceTextureListenerC0084c3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        setAttrsValues(attributeSet);
        a(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractTextureViewSurfaceTextureListenerC0084c3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.layers = new CopyOnWriteArrayList<>();
        this.surfaceSizeRadio = 1.0d;
        this._autoGC = true;
        this._autoStopWhenLock = true;
        setAttrsValues(attributeSet);
        a(context);
    }

    public final Texture createTexture(TexCreateInfo createInfo) {
        Intrinsics.checkNotNullParameter(createInfo, "createInfo");
        synchronized (this) {
            NativeEngine nativeEngine = this.engine;
            if (nativeEngine == null) {
                return null;
            }
            return new Texture(nativeEngine, createInfo);
        }
    }
}
