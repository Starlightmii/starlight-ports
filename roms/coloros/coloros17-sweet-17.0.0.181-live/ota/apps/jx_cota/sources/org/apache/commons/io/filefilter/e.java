package org.apache.commons.io.filefilter;

import java.io.Serializable;
import java.nio.file.Path;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function, Serializable {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return RegexFileFilter.lambda$new$fc983b68$1((Path) obj);
    }
}
