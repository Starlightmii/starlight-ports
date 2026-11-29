package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f7786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f7787c;

    public /* synthetic */ h(File file, File file2, int i7) {
        this.f7785a = i7;
        this.f7786b = file;
        this.f7787c = file2;
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public final Object get() {
        switch (this.f7785a) {
            case 0:
                return FileUtils.lambda$isFileOlder$4(this.f7786b, this.f7787c);
            default:
                return FileUtils.lambda$isFileNewer$1(this.f7786b, this.f7787c);
        }
    }
}
