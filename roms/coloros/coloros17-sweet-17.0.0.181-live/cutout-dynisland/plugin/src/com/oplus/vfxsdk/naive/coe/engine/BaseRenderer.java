package com.oplus.vfxsdk.naive.coe.engine;

import com.oplus.systemui.plugins.r8.C0142e6;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.Y2;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.Layer;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.a;
import com.oplus.vfxsdk.common.c;
import com.oplus.vfxsdk.common.d;
import com.oplus.vfxsdk.naive.coe.api.IUpdate;
import com.oplus.vfxsdk.naive.coe.engine.Event.Event;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public class BaseRenderer implements NativeCallback, d {
    public static final Y2 Companion = new Y2();
    public static final String TAG = "VFX:BaseRenderer";
    private a animator;
    private int blendDstFactor;
    private boolean blendEnable;
    private int blendSrcFactor;
    private boolean enable;
    private final NativeEngine engine;
    public Layer layer;
    private int layerOrder;
    private NativeRenderer nativeRenderer;
    private ArrayList<RenderPass> passList;
    private int sortingOrder;
    private final CopyOnWriteArrayList<IUpdate> updateListenerArray;

    public BaseRenderer(NativeEngine engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.engine = engine;
        this.sortingOrder = i;
        this.updateListenerArray = new CopyOnWriteArrayList<>();
        this.nativeRenderer = new NativeRenderer(engine, this.sortingOrder);
        this.passList = new ArrayList<>();
        this.enable = true;
        this.blendSrcFactor = 770;
        this.blendDstFactor = 771;
    }

    private final C0142e6 getChannelData(int i, String uniformName) {
        a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(uniformName, "uniformName");
            HashMap map = (HashMap) animator.f.get(Integer.valueOf(i));
            C0142e6 c0142e6 = map != null ? (C0142e6) map.get(uniformName) : null;
            if (c0142e6 != null) {
                return c0142e6;
            }
        }
        return null;
    }

    public static /* synthetic */ void getPassList$annotations() {
    }

    public final void addComponent(NativeObject component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.nativeRenderer.a(component);
    }

    public final int addPass(Pass pass) {
        Intrinsics.checkNotNullParameter(pass, "pass");
        Material material = this.nativeRenderer.a;
        if (material == null) {
            return 0;
        }
        Intrinsics.checkNotNullParameter(pass, "pass");
        Object mLock = material.mLock;
        Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
        synchronized (mLock) {
            long j = material.mNativeHandle;
            if (j != 0) {
                long j2 = pass.mNativeHandle;
                if (j2 != 0) {
                    Material.nativeAddPass(j, j2);
                    material.a.add(pass);
                    pass.b = new WeakReference(material);
                    return material.a.size() - 1;
                }
            }
            return -1;
        }
    }

    public final void addUpdateListener(IUpdate updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        if (this.updateListenerArray.contains(updateListener)) {
            return;
        }
        this.updateListenerArray.add(updateListener);
    }

    public final void flush() {
        Material material = this.nativeRenderer.a;
        if (material != null) {
            Object mLock = material.mLock;
            Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
            synchronized (mLock) {
                if (material.mNativeHandle != 0 && material.CheckEngine() && !material.b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(material.b);
                    material.b.clear();
                    Material.nativeSetPropertyBatch(material.mNativeHandle, arrayList, material.mEngine.mNativeHandle);
                    Unit unit = Unit.a;
                }
            }
        }
    }

    public List<String> getAllTrigerState() {
        return null;
    }

    public HashMap<String, PassParams[]> getAllTrigers() {
        Layer[] layers;
        Layer layer;
        a animator = getAnimator();
        if (animator == null || (layers = animator.b.getLayers()) == null || (layer = (Layer) F2.R(layers, animator.c)) == null) {
            return null;
        }
        return layer.getParams();
    }

    @Override // com.oplus.vfxsdk.common.d
    public a getAnimator() {
        return this.animator;
    }

    public HashMap<String, Animator> getAnimators() {
        a animator = getAnimator();
        if (animator != null) {
            return animator.e;
        }
        return null;
    }

    public final int getBlendDstFactor() {
        return this.blendDstFactor;
    }

    public final boolean getBlendEnable() {
        return this.blendEnable;
    }

    public final int getBlendSrcFactor() {
        return this.blendSrcFactor;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final NativeEngine getEngine() {
        return this.engine;
    }

    public final float getFloatParameter(int i, String paraName) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Material material = this.nativeRenderer.a;
        material.getClass();
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Object mLock = material.mLock;
        Intrinsics.checkNotNullExpressionValue(mLock, "mLock");
        synchronized (mLock) {
            if (material.mNativeHandle != 0 && material.CheckEngine()) {
                return Material.nativeGetFloatProperty(material.mNativeHandle, paraName, material.mEngine.mNativeHandle);
            }
            return 0.0f;
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public int getID() {
        return 0;
    }

    public final Layer getLayer() {
        Layer layer = this.layer;
        if (layer != null) {
            return layer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layer");
        return null;
    }

    public final int getLayerOrder() {
        return this.layerOrder;
    }

    public final Material getMaterial() {
        return this.nativeRenderer.a;
    }

    public final Mesh getMesh() {
        return this.nativeRenderer.b;
    }

    public final NativeRenderer getNativeRenderer() {
        return this.nativeRenderer;
    }

    public Pass getPass(int i) {
        Material material = this.nativeRenderer.a;
        if (material == null) {
            return null;
        }
        return material.d(i);
    }

    public final ArrayList<RenderPass> getPassList() {
        return this.passList;
    }

    public final PostProcessor getPostProcessor() {
        return this.nativeRenderer.d;
    }

    public final int getSortingOrder() {
        return this.sortingOrder;
    }

    public final Transform getTransform() {
        return this.nativeRenderer.c;
    }

    public PassParams[] getTriger(String stateKey) {
        Layer layer;
        HashMap<String, PassParams[]> params;
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        a animator = getAnimator();
        if (animator == null) {
            return null;
        }
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        Layer[] layers = animator.b.getLayers();
        if (layers == null || (layer = (Layer) F2.R(layers, animator.c)) == null || (params = layer.getParams()) == null) {
            return null;
        }
        return params.get(stateKey);
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimEnd(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimStart(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onAnimUpdate(String key, double d, float... values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
    }

    public void onDestroy() {
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onEvent(Event event) {
    }

    public void onLayoutChange() {
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onStart() {
    }

    public void onSurfaceChange(float f, float f2) {
    }

    public void onTriger(String stateKey, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        a animator = getAnimator();
        if (animator != null) {
            animator.f(stateKey, z, function0);
        }
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void onUpdate(double d) {
        Iterator<IUpdate> it = this.updateListenerArray.iterator();
        while (it.hasNext()) {
            it.next().onUpdate(d);
        }
        flush();
    }

    public void pauseAnim(String str) {
        c.a(this, str);
    }

    public void playAnim(String str) {
        c.b(this, str);
    }

    public void playAnimTo(String str, float f) {
        c.c(this, str, f);
    }

    @Override // com.oplus.vfxsdk.naive.coe.engine.NativeCallback
    public void postUpdate(double d) {
        Iterator<IUpdate> it = this.updateListenerArray.iterator();
        while (it.hasNext()) {
            it.next().postUpdate(d);
        }
    }

    public final void removeComponent(NativeObject component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.nativeRenderer.c(component);
    }

    public final void removeUpdateListener(IUpdate updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        if (this.updateListenerArray.contains(updateListener)) {
            this.updateListenerArray.remove(updateListener);
        }
    }

    public void restartAnim(String str) {
        c.d(this, str);
    }

    public void seekAnimNext(String str) {
        c.e(this, str);
    }

    public void seekAnimTo(String str, float f) {
        c.f(this, str, f);
    }

    public void seekAnimToEnd(String str) {
        c.g(this, str);
    }

    public void setAnimEndListener(String str, Function0<Unit> function0) {
        c.h(this, str, function0);
    }

    public void setAnimMode(String str, Animator.AnimMode animMode) {
        c.i(this, str, animMode);
    }

    public void setAnimUpdateListener(String str, Function1<? super Float, Unit> function1) {
        c.j(this, str, function1);
    }

    public void setAnimator(a aVar) {
        this.animator = aVar;
    }

    public void setAnimatorEndCb(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(cb, "cb");
            animator.k = cb;
        }
    }

    public void setAnimatorStartCb(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(cb, "cb");
            animator.j = cb;
        }
    }

    public final void setBlendDstFactor(int i) {
        this.blendDstFactor = i;
        NativeRenderer nativeRenderer = this.nativeRenderer;
        int size = nativeRenderer.a.a.size() - 1;
        synchronized (nativeRenderer.mLock) {
            try {
                Pass passD = nativeRenderer.a.d(size);
                if (passD != null) {
                    passD.setBlendDstFactor(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setBlendEnable(boolean z) {
        this.blendEnable = z;
        NativeRenderer nativeRenderer = this.nativeRenderer;
        int size = nativeRenderer.a.a.size() - 1;
        synchronized (nativeRenderer.mLock) {
            try {
                Pass passD = nativeRenderer.a.d(size);
                if (passD != null) {
                    passD.c(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setBlendSrcFactor(int i) {
        this.blendSrcFactor = i;
        NativeRenderer nativeRenderer = this.nativeRenderer;
        int size = nativeRenderer.a.a.size() - 1;
        synchronized (nativeRenderer.mLock) {
            try {
                Pass passD = nativeRenderer.a.d(size);
                if (passD != null) {
                    passD.setBlendSrcFactor(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setEnable(boolean z) {
        this.enable = z;
        this.nativeRenderer.d(z);
    }

    public final void setLayer(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "<set-?>");
        this.layer = layer;
    }

    public final void setLayerOrder(int i) {
        this.layerOrder = i;
        this.nativeRenderer.setSortingOrder(i);
    }

    public final void setMaterial(Material material) {
        Intrinsics.checkNotNullParameter(material, "material");
        this.nativeRenderer.e(material);
    }

    public final void setMesh(Mesh mesh) {
        Intrinsics.checkNotNullParameter(mesh, "mesh");
        this.nativeRenderer.f(mesh);
    }

    public final void setNativeRenderer(NativeRenderer nativeRenderer) {
        Intrinsics.checkNotNullParameter(nativeRenderer, "<set-?>");
        this.nativeRenderer = nativeRenderer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameter(int i, String paraName, boolean z, T... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        synchronized (this) {
            try {
                Material material = this.nativeRenderer.a;
                if (material == null) {
                    return;
                }
                material.f(paraName, Arrays.copyOf(values, values.length));
                C0142e6 channelData = getChannelData(i, paraName);
                if (channelData != null) {
                    int i2 = 0;
                    if (values.length == 1) {
                        Object[] objArr = values[0];
                        if (objArr instanceof Number) {
                            Intrinsics.checkNotNull(objArr, "null cannot be cast to non-null type kotlin.Any");
                            channelData.d(objArr);
                        }
                    } else {
                        Object[] objArr2 = values[0];
                        if (objArr2 instanceof Integer) {
                            int[] values2 = new int[values.length];
                            int length = values.length;
                            while (i2 < length) {
                                Object[] objArr3 = values[i2];
                                Intrinsics.checkNotNull(objArr3, "null cannot be cast to non-null type kotlin.Int");
                                values2[i2] = ((Integer) objArr3).intValue();
                                i2++;
                            }
                            Intrinsics.checkNotNullParameter(values2, "values");
                            channelData.c = values2;
                        } else if (objArr2 instanceof Float) {
                            float[] values3 = new float[values.length];
                            int length2 = values.length;
                            while (i2 < length2) {
                                Object[] objArr4 = values[i2];
                                Intrinsics.checkNotNull(objArr4, "null cannot be cast to non-null type kotlin.Float");
                                values3[i2] = ((Float) objArr4).floatValue();
                                i2++;
                            }
                            Intrinsics.checkNotNullParameter(values3, "values");
                            channelData.c = values3;
                        }
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <T> void setParameterCache(int i, String paraName, boolean z, T... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        synchronized (this) {
            this.nativeRenderer.a.h(i, paraName, Arrays.copyOf(values, values.length));
            Unit unit = Unit.a;
        }
    }

    public final void setPassList(ArrayList<RenderPass> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.passList = arrayList;
    }

    public final void setPostProcessor(PostProcessor postProcessor) {
        Intrinsics.checkNotNullParameter(postProcessor, "postProcessor");
        this.nativeRenderer.h(postProcessor);
    }

    public final void setSortingOrder(int i) {
        this.sortingOrder = i;
    }

    public final void setTransform(Transform transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.nativeRenderer.i(transform);
    }

    public void stopAnim(String str) {
        c.k(this, str);
    }

    public final void updateMesh(ByteBuffer obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        synchronized (this) {
            Mesh mesh = this.nativeRenderer.b;
            if (mesh == null) {
                return;
            }
            mesh.updateMesh(obj);
            Unit unit = Unit.a;
        }
    }

    public final <T> void setParameterCache(int i, String paraName, boolean z, int i2, T... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        synchronized (this) {
            this.nativeRenderer.a.g(i, paraName, z, i2, Arrays.copyOf(values, values.length));
            Unit unit = Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameter(int i, String paraName, boolean z, int i2, T... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        synchronized (this) {
            try {
                Material material = this.nativeRenderer.a;
                if (material == null) {
                    return;
                }
                material.e(i2, paraName, z, Arrays.copyOf(values, values.length));
                C0142e6 channelData = getChannelData(i, paraName);
                if (channelData != null) {
                    int i3 = 0;
                    if (values.length == 1) {
                        Object[] objArr = values[0];
                        if (objArr instanceof Number) {
                            Intrinsics.checkNotNull(objArr, "null cannot be cast to non-null type kotlin.Any");
                            channelData.d(objArr);
                        }
                    } else {
                        Object[] objArr2 = values[0];
                        if (objArr2 instanceof Integer) {
                            int[] values2 = new int[values.length];
                            int length = values.length;
                            while (i3 < length) {
                                Object[] objArr3 = values[i3];
                                Intrinsics.checkNotNull(objArr3, "null cannot be cast to non-null type kotlin.Int");
                                values2[i3] = ((Integer) objArr3).intValue();
                                i3++;
                            }
                            Intrinsics.checkNotNullParameter(values2, "values");
                            channelData.c = values2;
                        } else if (objArr2 instanceof Float) {
                            float[] values3 = new float[values.length];
                            int length2 = values.length;
                            while (i3 < length2) {
                                Object[] objArr4 = values[i3];
                                Intrinsics.checkNotNull(objArr4, "null cannot be cast to non-null type kotlin.Float");
                                values3[i3] = ((Float) objArr4).floatValue();
                                i3++;
                            }
                            Intrinsics.checkNotNullParameter(values3, "values");
                            channelData.c = values3;
                        }
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setParameter(int i, String paraName, T... values) {
        Intrinsics.checkNotNullParameter(paraName, "paraName");
        Intrinsics.checkNotNullParameter(values, "values");
        synchronized (this) {
            setParameter(i, paraName, false, Arrays.copyOf(values, values.length));
            Unit unit = Unit.a;
        }
    }
}
