package com.oplus.nearx.database;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
final class TapDatabase$Companion$sExecutor$2 extends Lambda implements a {
    public static final TapDatabase$Companion$sExecutor$2 INSTANCE = new TapDatabase$Companion$sExecutor$2();

    public TapDatabase$Companion$sExecutor$2() {
        super(0);
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final ExecutorService mo43invoke() {
        return Executors.newSingleThreadExecutor();
    }
}
