package com.oplus.vfxsdk.naive.parse;

import android.content.Context;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import com.heytap.log.collect.auto.d;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.AbstractTextureViewSurfaceTextureListenerC0084c3;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.H3;
import com.oplus.systemui.plugins.r8.I3;
import com.oplus.systemui.plugins.r8.Im;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.vfxsdk.common.COEData;
import com.oplus.vfxsdk.common.COEParse;
import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import com.oplus.vfxsdk.naive.coe.engine.NativeEngine;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class COEView extends AbstractTextureViewSurfaceTextureListenerC0084c3 implements TextureView.SurfaceTextureListener {
    public static final I3 Companion = new I3();
    public static final String TAG = "COEView";
    private String fileName;
    private final Map<String, List<Function1<String, Unit>>> notifiers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    public static /* synthetic */ COEView load$default(COEView cOEView, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return cOEView.load(str, z);
    }

    public static /* synthetic */ COEView loadAsync$default(COEView cOEView, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAsync");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return cOEView.loadAsync(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadAsync$lambda$13$lambda$12(COEView this$0, String assetsFile, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(assetsFile, "$assetsFile");
        this$0.load(assetsFile, z);
    }

    public static /* synthetic */ COEView loadFromStorageAsync$default(COEView cOEView, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadFromStorageAsync");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return cOEView.loadFromStorageAsync(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadFromStorageAsync$lambda$11$lambda$10(String filePath, COEView this$0, boolean z) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(filePath, "$filePath");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        System.currentTimeMillis();
        File file = new File(filePath);
        System.currentTimeMillis();
        this$0.load(new FileInputStream(file), StringsKt__StringsJVMKt.endsWith$default(filePath, ".coz", false, 2, null), z);
        String str = this$0.fileName;
        if (str != null) {
            d dVar = Im.a;
            if (AbstractC0510rc.l(str) != null) {
                System.currentTimeMillis();
            }
        }
    }

    public final String getFileName() {
        return this.fileName;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractTextureViewSurfaceTextureListenerC0084c3
    public final COERenderer getRenderer() {
        CopyOnWriteArrayList<BaseRenderer> layers = getLayers();
        return (COERenderer) (layers != null ? (BaseRenderer) L6.d0(layers, 0) : null);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractTextureViewSurfaceTextureListenerC0084c3
    public void initRenderer() {
    }

    public final COEView load(String assetsFile, boolean z) {
        Intrinsics.checkNotNullParameter(assetsFile, "assetsFile");
        synchronized (this) {
            System.currentTimeMillis();
            InputStream inputStreamOpen = getContext().getAssets().open(assetsFile);
            try {
                System.currentTimeMillis();
                Log.i("VFX:COE_LOGGER", "COEView=>load assetFile:" + assetsFile);
                Intrinsics.checkNotNull(inputStreamOpen);
                load(inputStreamOpen, StringsKt__StringsJVMKt.endsWith$default(assetsFile, ".coz", false, 2, null), z);
                String str = this.fileName;
                if (str != null) {
                    d dVar = Im.a;
                    if (AbstractC0510rc.l(str) != null) {
                        System.currentTimeMillis();
                    }
                }
                AbstractC0423o8.g(inputStreamOpen, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0423o8.g(inputStreamOpen, th);
                    throw th2;
                }
            }
        }
        return this;
    }

    public final COEView loadAsync(String assetsFile, boolean z) {
        Intrinsics.checkNotNullParameter(assetsFile, "assetsFile");
        synchronized (this) {
            new Thread(new H3(this, assetsFile, z)).start();
        }
        return this;
    }

    public final COEView loadFromStorageAsync(String filePath, boolean z) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        synchronized (this) {
            new Thread(new H3(filePath, this, z)).start();
        }
        return this;
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        CopyOnWriteArrayList<BaseRenderer> layers = getLayers();
        if (layers != null) {
            Iterator<T> it = layers.iterator();
            while (it.hasNext()) {
                ((BaseRenderer) it.next()).onSizeChanged(i, i2, i3, i4);
            }
        }
    }

    public final void setFileName(String str) {
        this.fileName = str;
    }

    public static /* synthetic */ void load$default(COEView cOEView, InputStream inputStream, boolean z, boolean z2, int i, Object obj) throws JSONException, IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        cOEView.load(inputStream, z, z2);
    }

    public final COERenderer getRenderer(int i) {
        CopyOnWriteArrayList<BaseRenderer> layers = getLayers();
        return (COERenderer) (layers != null ? (BaseRenderer) L6.d0(layers, i) : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    public /* synthetic */ COEView(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COEView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.notifiers = new LinkedHashMap();
    }

    public final void load(InputStream ins, boolean z, boolean z2) throws JSONException, IOException {
        Intrinsics.checkNotNullParameter(ins, "ins");
        if (getEngine() != null) {
            Trace.beginSection("COERenderer");
            System.currentTimeMillis();
            NativeEngine engine = getEngine();
            if (engine != null) {
                engine.resetScene();
            }
            Iterator<T> it = getLayers().iterator();
            while (it.hasNext()) {
                ((BaseRenderer) it.next()).onDestroy();
            }
            getLayers().clear();
            System.currentTimeMillis();
            COEData cOEData = new COEParse().parse(AbstractC0324kl.G(ins), z);
            this.fileName = cOEData.getName();
            setLayers(new CopyOnWriteArrayList<>());
            int length = cOEData.getLayers().length;
            for (int i = 0; i < length; i++) {
                NativeEngine engine2 = getEngine();
                Intrinsics.checkNotNull(engine2);
                float width = getWidth();
                float height = getHeight();
                getCoeEngineListener();
                COERenderer cOERenderer = new COERenderer(engine2, width, height, null, cOEData, i, true, new C0667x1(getLayers(), new HashMap(), this.notifiers));
                getLayers().add(cOERenderer);
                NativeEngine engine3 = getEngine();
                if (engine3 != null) {
                    engine3.addCallback(cOERenderer);
                }
            }
            if (z2) {
                start();
            }
            getCoeEngineListener();
            d dVar = Im.a;
            String str = this.fileName;
            Intrinsics.checkNotNull(str);
            AbstractC0510rc.l(str);
            Trace.endSection();
        }
    }
}
