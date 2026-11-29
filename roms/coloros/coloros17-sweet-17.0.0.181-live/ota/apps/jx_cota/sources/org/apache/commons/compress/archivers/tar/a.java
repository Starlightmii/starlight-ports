package org.apache.commons.compress.archivers.tar;

import java.io.StringWriter;
import java.util.StringJoiner;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableBiConsumer;
import org.apache.commons.lang3.stream.LangCollectors;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7624b;

    public /* synthetic */ a(int i7, Object obj) {
        this.f7623a = i7;
        this.f7624b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f7623a) {
            case 0:
                TarArchiveOutputStream.lambda$encodeExtendedPaxHeadersContents$0((StringWriter) this.f7624b, (String) obj, (String) obj2);
                break;
            case 1:
                Functions.accept((Functions.FailableBiConsumer) this.f7624b, obj, obj2);
                break;
            case 2:
                Failable.accept((FailableBiConsumer) this.f7624b, obj, obj2);
                break;
            default:
                LangCollectors.lambda$joining$1((Function) this.f7624b, (StringJoiner) obj, obj2);
                break;
        }
    }
}
