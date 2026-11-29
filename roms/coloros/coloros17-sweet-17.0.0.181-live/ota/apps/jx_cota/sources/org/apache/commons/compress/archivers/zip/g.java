package org.apache.commons.compress.archivers.zip;

import java.io.File;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.function.Consumer;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import org.apache.commons.lang3.ClassUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7638b;

    public /* synthetic */ g(ArrayList arrayList, int i7) {
        this.f7637a = i7;
        this.f7638b = arrayList;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7637a;
        ArrayList arrayList = this.f7638b;
        switch (i7) {
            case 0:
                arrayList.add((Path) obj);
                break;
            case 1:
                ZipSplitReadOnlySeekableByteChannel.lambda$forFiles$2(arrayList, (File) obj);
                break;
            case 2:
                arrayList.add((SeekableByteChannel) obj);
                break;
            case 3:
                arrayList.remove((IcTuple) obj);
                break;
            default:
                ClassUtils.lambda$convertClassNamesToClasses$3(arrayList, (String) obj);
                break;
        }
    }
}
