package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.function.IOSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f7704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f7705c;
    public final /* synthetic */ String[] d;

    public /* synthetic */ c(File file, boolean z10, String[] strArr, int i7) {
        this.f7703a = i7;
        this.f7704b = file;
        this.f7705c = z10;
        this.d = strArr;
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public final Object get() {
        switch (this.f7703a) {
            case 0:
                return FileUtils.streamFiles(this.f7704b, this.f7705c, this.d);
            default:
                return FileUtils.streamFiles(this.f7704b, this.f7705c, this.d);
        }
    }
}
