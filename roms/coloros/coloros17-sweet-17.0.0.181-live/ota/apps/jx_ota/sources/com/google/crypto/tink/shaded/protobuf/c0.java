package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f6812b = new c0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6813a;

    public /* synthetic */ c0(int i9) {
        this.f6813a = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public final g1 a(Class cls) {
        switch (this.f6813a) {
            case 0:
                if (!f0.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (g1) f0.e(cls.asSubclass(f0.class)).d(GeneratedMessageLite$MethodToInvoke.BUILD_MESSAGE_INFO);
                } catch (Exception e3) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e3);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    public final boolean b(Class cls) {
        switch (this.f6813a) {
            case 0:
                return f0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
