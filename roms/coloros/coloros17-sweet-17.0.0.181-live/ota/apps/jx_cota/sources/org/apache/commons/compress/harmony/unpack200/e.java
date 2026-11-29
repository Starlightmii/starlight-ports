package org.apache.commons.compress.harmony.unpack200;

import java.io.File;
import java.io.Serializable;
import java.util.Iterator;
import java.util.function.IntFunction;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.io.monitor.FileEntry;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f7694c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(Object obj, Serializable serializable, Object obj2, int i7) {
        this.f7692a = i7;
        this.f7693b = obj;
        this.f7694c = serializable;
        this.d = obj2;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i7) {
        switch (this.f7692a) {
            case 0:
                return ((MetadataBandGroup) this.f7693b).lambda$getParameterAttribute$1((int[]) this.f7694c, (Iterator) this.d, i7);
            default:
                return ((FileAlterationObserver) this.f7693b).lambda$doListFiles$4((FileEntry) this.f7694c, (File[]) this.d, i7);
        }
    }
}
