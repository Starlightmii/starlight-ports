package defpackage;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;
import org.apache.commons.compress.archivers.Lister;
import org.apache.commons.compress.archivers.dump.DumpArchiveEntry;
import org.apache.commons.compress.archivers.dump.DumpArchiveInputStream;
import org.apache.commons.compress.archivers.sevenz.SevenZMethodConfiguration;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.compressors.lz4.BlockLZ4CompressorOutputStream;
import org.apache.commons.compress.harmony.pack200.CPMethodOrField;
import org.apache.commons.compress.harmony.pack200.CPSignature;
import org.apache.commons.compress.harmony.pack200.CpBands;
import org.apache.commons.compress.harmony.unpack200.bytecode.ExceptionTableEntry;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j4 implements Consumer {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ j4(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((Deque) obj2).remove((BlockLZ4CompressorOutputStream.a) obj);
                break;
            case 1:
                ((ExceptionTableEntry) obj).renumber((List) obj2);
                break;
            case 2:
                ((CpBands) obj2).lambda$removeSignaturesFromCpUTF8$2((CPSignature) obj);
                break;
            case 3:
                CpBands.lambda$addIndices$0((HashMap) obj2, (CPMethodOrField) obj);
                break;
            case 4:
                ((DumpArchiveInputStream) obj2).lambda$readDirectoryEntry$1((DumpArchiveEntry) obj);
                break;
            case 5:
                ((Lister) obj2).println((TarArchiveEntry) obj);
                break;
            case 6:
                ((LinkedList) obj2).addLast((SevenZMethodConfiguration) obj);
                break;
            default:
                ((ZipFile) obj2).lambda$fillNameMap$2((ZipArchiveEntry) obj);
                break;
        }
    }
}
