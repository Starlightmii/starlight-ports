package org.apache.commons.compress.harmony.unpack200.bytecode;

import java.util.function.ToIntFunction;
import org.apache.commons.lang3.concurrent.BackgroundInitializer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ToIntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7684a;

    public /* synthetic */ b(int i7) {
        this.f7684a = i7;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.f7684a) {
            case 0:
                return ClassConstantPool.lambda$initialSort$0((ClassFileEntry) obj);
            default:
                return ((BackgroundInitializer) obj).getTaskCount();
        }
    }
}
