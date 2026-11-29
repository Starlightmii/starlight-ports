package com.oplus.utrace.hlog;

import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return HLogConfigHelper.visitLogFolder$lambda$26(file);
    }
}
