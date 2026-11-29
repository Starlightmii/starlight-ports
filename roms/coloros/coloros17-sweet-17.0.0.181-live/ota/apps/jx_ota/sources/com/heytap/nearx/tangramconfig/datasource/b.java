package com.heytap.nearx.tangramconfig.datasource;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7124b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f7123a = i9;
        this.f7124b = obj;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        int i9 = this.f7123a;
        Object obj = this.f7124b;
        switch (i9) {
            case 0:
                return DirConfig.clearConfig$lambda$5((String) obj, file, str);
            default:
                return DirConfig.clearOtherConditionsConfig$lambda$26((DirConfig) obj, file, str);
        }
    }
}
