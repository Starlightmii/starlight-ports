package com.oplus.vfxsdk.naive.coe.engine;

/* JADX INFO: loaded from: classes2.dex */
public class NativeRenderer extends NativeObject {
    public Material a;
    public Mesh b;
    public Transform c;
    public PostProcessor d = null;
    public ParticleEmitter e;

    public NativeRenderer(NativeEngine nativeEngine, int i) {
        if (nativeEngine == null) {
            return;
        }
        synchronized (nativeEngine.mLock) {
            try {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, i);
                }
                this.mEngine.setNativeObjectLocked(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        d(true);
        f(new Mesh(this.mEngine, Mesh.a));
        i(new Transform(this.mEngine));
        e(new Material(this.mEngine));
    }

    private static native void nativeAddComponent(long j, long j2);

    private static native void nativeAddParticleEffect(long j, long j2);

    private static native void nativeEnable(long j, boolean z);

    private static native long nativeInit(long j, int i);

    private static native void nativeRemoveComponent(long j, long j2);

    private static native void nativeSetMaterial(long j, long j2);

    private static native void nativeSetMesh(long j, long j2);

    private static native void nativeSetParticleEmitter(long j, long j2);

    private static native void nativeSetPostProcessor(long j, long j2);

    private static native void nativeSetSortingOrder(long j, int i);

    private static native void nativeSetTransform(long j, long j2);

    public final void a(NativeObject nativeObject) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0 && nativeObject != null) {
                    long j2 = nativeObject.mNativeHandle;
                    if (j2 != 0) {
                        nativeAddComponent(j, j2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ParticleEffect particleEffect) {
        synchronized (this) {
            try {
                if (this.mEngine.mNativeHandle == 0) {
                    return;
                }
                nativeAddParticleEffect(this.mNativeHandle, particleEffect.mNativeHandle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(NativeObject nativeObject) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0 && nativeObject != null) {
                    long j2 = nativeObject.mNativeHandle;
                    if (j2 != 0) {
                        nativeRemoveComponent(j, j2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(boolean z) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeEnable(j, z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(Material material) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0 && material != null) {
                    long j2 = material.mNativeHandle;
                    if (j2 != 0) {
                        nativeSetMaterial(j, j2);
                        this.a = material;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(Mesh mesh) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0 && mesh != null) {
                    long j2 = mesh.mNativeHandle;
                    if (j2 != 0) {
                        nativeSetMesh(j, j2);
                        this.b = mesh;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(ParticleEmitter particleEmitter) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0) {
                    long j2 = particleEmitter.mNativeHandle;
                    if (j2 != 0) {
                        nativeSetParticleEmitter(j, j2);
                        this.e = particleEmitter;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(PostProcessor postProcessor) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0 && postProcessor != null) {
                    long j2 = postProcessor.mNativeHandle;
                    if (j2 != 0) {
                        nativeSetPostProcessor(j, j2);
                        this.d = postProcessor;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Transform transform) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j != 0 && transform != null) {
                    long j2 = transform.mNativeHandle;
                    if (j2 != 0) {
                        nativeSetTransform(j, j2);
                        this.c = transform;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setSortingOrder(int i) {
        synchronized (this.mLock) {
            try {
                long j = this.mNativeHandle;
                if (j == 0) {
                    return;
                }
                nativeSetSortingOrder(j, i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
