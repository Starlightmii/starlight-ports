package org.apache.commons.compress.archivers;

import java.security.PrivilegedAction;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7606a;

    public /* synthetic */ c(int i7) {
        this.f7606a = i7;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f7606a) {
            case 0:
                return ArchiveStreamFactory.lambda$findAvailableArchiveOutputStreamProviders$3();
            case 1:
                return ArchiveStreamFactory.lambda$findAvailableArchiveInputStreamProviders$1();
            case 2:
                return CompressorStreamFactory.lambda$findAvailableCompressorOutputStreamProviders$3();
            default:
                return CompressorStreamFactory.lambda$findAvailableCompressorInputStreamProviders$1();
        }
    }
}
