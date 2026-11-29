package org.apache.commons.io;

import java.io.File;
import java.time.Instant;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f7712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Instant f7713c;

    public /* synthetic */ f(File file, Instant instant, int i7) {
        this.f7711a = i7;
        this.f7712b = file;
        this.f7713c = instant;
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public final Object get() {
        switch (this.f7711a) {
            case 0:
                return FileUtils.lambda$isFileOlder$5(this.f7712b, this.f7713c);
            default:
                return FileUtils.lambda$isFileNewer$2(this.f7712b, this.f7713c);
        }
    }
}
