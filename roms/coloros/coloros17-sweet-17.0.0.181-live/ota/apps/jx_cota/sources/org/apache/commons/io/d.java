package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f7709b;

    public /* synthetic */ d(File file, int i7) {
        this.f7708a = i7;
        this.f7709b = file;
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public final Object get() {
        int i7 = this.f7708a;
        File file = this.f7709b;
        switch (i7) {
            case 0:
                return FileUtils.lambda$sizeOfDirectory$15(file);
            case 1:
                return FileUtils.lambda$readFileToString$12(file);
            case 2:
                return FileUtils.lambda$sizeOfAsBigInteger$14(file);
            case 3:
                return FileUtils.lambda$sizeOf$13(file);
            default:
                return FileUtils.lambda$sizeOfDirectoryAsBigInteger$16(file);
        }
    }
}
