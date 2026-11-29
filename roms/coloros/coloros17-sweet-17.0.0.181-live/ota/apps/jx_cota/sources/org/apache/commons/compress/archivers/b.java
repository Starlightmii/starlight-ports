package org.apache.commons.compress.archivers;

import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.function.Consumer;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamProvider;
import org.apache.commons.compress.harmony.pack200.CPMethodOrField;
import org.apache.commons.compress.harmony.pack200.CpBands;
import org.apache.commons.io.monitor.FileAlterationListener;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.io.monitor.FileEntry;
import org.apache.commons.lang3.builder.Diff;
import org.apache.commons.lang3.builder.DiffBuilder;
import org.apache.commons.lang3.builder.DiffResult;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.reflect.MethodUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7605c;

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f7603a = i7;
        this.f7604b = obj;
        this.f7605c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f7603a) {
            case 0:
                ArchiveStreamFactory.lambda$putAll$4((TreeMap) this.f7604b, (ArchiveStreamProvider) this.f7605c, (String) obj);
                break;
            case 1:
                CompressorStreamFactory.lambda$putAll$4((TreeMap) this.f7604b, (CompressorStreamProvider) this.f7605c, (String) obj);
                break;
            case 2:
                CpBands.lambda$addIndices$1((HashMap) this.f7604b, (HashMap) this.f7605c, (CPMethodOrField) obj);
                break;
            case 3:
                FileAlterationObserver.lambda$doMatch$5((FileEntry) this.f7604b, (File) this.f7605c, (FileAlterationListener) obj);
                break;
            case 4:
                ((DiffBuilder) this.f7604b).lambda$append$0((String) this.f7605c, (Diff) obj);
                break;
            case 5:
                DiffResult.lambda$toString$0((ToStringBuilder) this.f7604b, (ToStringBuilder) this.f7605c, (Diff) obj);
                break;
            default:
                MethodUtils.lambda$getMatchingMethod$5((Class[]) this.f7605c, (TreeMap) this.f7604b, (Method) obj);
                break;
        }
    }

    public /* synthetic */ b(Class[] clsArr, TreeMap treeMap) {
        this.f7603a = 6;
        this.f7605c = clsArr;
        this.f7604b = treeMap;
    }
}
