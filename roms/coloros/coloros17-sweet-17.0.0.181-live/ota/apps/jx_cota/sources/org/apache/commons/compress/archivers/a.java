package org.apache.commons.compress.archivers;

import java.util.TreeMap;
import java.util.function.Consumer;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamProvider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TreeMap f7602b;

    public /* synthetic */ a(TreeMap treeMap, int i7) {
        this.f7601a = i7;
        this.f7602b = treeMap;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7601a;
        TreeMap treeMap = this.f7602b;
        switch (i7) {
            case 0:
                ArchiveStreamFactory.lambda$findAvailableArchiveInputStreamProviders$0(treeMap, (ArchiveStreamProvider) obj);
                break;
            case 1:
                ArchiveStreamFactory.lambda$findAvailableArchiveOutputStreamProviders$2(treeMap, (ArchiveStreamProvider) obj);
                break;
            case 2:
                CompressorStreamFactory.lambda$findAvailableCompressorInputStreamProviders$0(treeMap, (CompressorStreamProvider) obj);
                break;
            default:
                CompressorStreamFactory.lambda$findAvailableCompressorOutputStreamProviders$2(treeMap, (CompressorStreamProvider) obj);
                break;
        }
    }
}
