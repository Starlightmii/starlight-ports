package com.oplus.nearx.cloudconfig.datasource;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/io/File;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
final class DirConfig$configDir$2 extends Lambda implements sf.a {
    final /* synthetic */ String $configRootDir;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirConfig$configDir$2(c cVar, String str) {
        super(0);
        this.$configRootDir = str;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final File mo43invoke() {
        if (this.$configRootDir.length() <= 0) {
            int i9 = c.f7891a;
            throw null;
        }
        String str = File.separator;
        int i10 = c.f7891a;
        throw null;
    }
}
