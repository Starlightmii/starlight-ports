package com.oplus.nearx.cloudconfig.impl;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "configId", "Ljava/io/File;", "file", "Lkotlin/n;", "invoke", "(Ljava/lang/String;Ljava/io/File;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class FileServiceImpl$watch$2 extends Lambda implements sf.c {
    final /* synthetic */ a this$0;

    public FileServiceImpl$watch$2(a aVar) {
        super(2);
    }

    @Override // sf.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (File) obj2);
        return n.f10928a;
    }

    public final void invoke(String configId, File file) {
        j.h(configId, "configId");
        j.h(file, "file");
        throw null;
    }
}
