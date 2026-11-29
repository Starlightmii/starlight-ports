package com.oplus.utrace.hlog;

import com.oplus.utrace.hlog.upload.HLogFileHelper;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements FilenameFilter {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.a) {
            case 0:
                return HLogReceiver.Companion.getLogFiles$lambda$4(file, str);
            default:
                return HLogFileHelper.getLogFiles$lambda$11(file, str);
        }
    }
}
