package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f7814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f7815c;

    public /* synthetic */ j(File file, long j, int i7) {
        this.f7813a = i7;
        this.f7814b = file;
        this.f7815c = j;
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public final Object get() {
        switch (this.f7813a) {
            case 0:
                return FileUtils.lambda$isFileOlder$6(this.f7814b, this.f7815c);
            default:
                return FileUtils.lambda$isFileNewer$3(this.f7814b, this.f7815c);
        }
    }
}
