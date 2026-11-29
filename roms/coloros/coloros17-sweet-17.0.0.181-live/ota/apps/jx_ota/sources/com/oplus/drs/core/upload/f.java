package com.oplus.drs.core.upload;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7560a;

    public f() {
        final int i9 = 16;
        final float f3 = 0.75f;
        final boolean z10 = true;
        this.f7560a = new LinkedHashMap<String, e>(i9, f3, z10) { // from class: com.oplus.drs.core.upload.UploadManager$BatchRetryTracker$1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, e> entry) {
                return size() > 2000;
            }
        };
    }
}
