package org.apache.commons.lang3.text;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ StrBuilder f12381i;

    public c(StrBuilder strBuilder) {
        this.f12381i = strBuilder;
    }

    @Override // org.apache.commons.lang3.text.i
    public final List g(int i9, char[] cArr) {
        if (cArr != null) {
            return super.g(i9, cArr);
        }
        StrBuilder strBuilder = this.f12381i;
        return super.g(strBuilder.size(), strBuilder.buffer);
    }
}
