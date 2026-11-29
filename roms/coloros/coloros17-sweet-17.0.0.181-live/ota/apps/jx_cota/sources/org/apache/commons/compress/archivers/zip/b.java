package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.util.function.Supplier;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f7628c;

    public /* synthetic */ b(Object obj, Serializable serializable, int i7) {
        this.f7626a = i7;
        this.f7627b = obj;
        this.f7628c = serializable;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f7626a) {
            case 0:
                return ExtraFieldUtils.lambda$register$0((Constructor) this.f7627b, (Class) this.f7628c);
            default:
                return Validate.getMessage((String) this.f7627b, (Object[]) this.f7628c);
        }
    }
}
