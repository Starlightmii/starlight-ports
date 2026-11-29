package com.oplus.systemui.plugins.r8;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Aa extends AbstractC0732za {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ Da f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Aa(Da da, File rootDir) {
        super(rootDir);
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.f = da;
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
    }

    @Override // com.oplus.systemui.plugins.r8.Ea
    public final File a() {
        boolean z = this.e;
        File file = this.a;
        Da da = this.f;
        if (!z && this.c == null) {
            ((Fa) da.f).getClass();
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null) {
                ((Fa) da.f).getClass();
                this.e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr != null) {
            int i = this.d;
            Intrinsics.checkNotNull(fileArr);
            if (i < fileArr.length) {
                File[] fileArr2 = this.c;
                Intrinsics.checkNotNull(fileArr2);
                int i2 = this.d;
                this.d = i2 + 1;
                return fileArr2[i2];
            }
        }
        if (this.b) {
            ((Fa) da.f).getClass();
            return null;
        }
        this.b = true;
        return file;
    }
}
