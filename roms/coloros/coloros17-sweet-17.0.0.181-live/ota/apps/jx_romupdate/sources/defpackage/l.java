package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import okhttp3.Call;
import okhttp3.EventListener;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.examples.Expander;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarFile;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.apache.commons.compress.compressors.lz4.BlockLZ4CompressorOutputStream;
import org.apache.commons.compress.compressors.lz4.FramedLZ4CompressorInputStream;
import org.apache.commons.compress.compressors.lz77support.AbstractLZ77CompressorInputStream;
import org.apache.commons.compress.compressors.lz77support.LZ77Compressor;
import org.apache.commons.compress.compressors.snappy.FramedSnappyCompressorInputStream;
import org.apache.commons.compress.compressors.snappy.SnappyCompressorOutputStream;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements ByteUtils.ByteSupplier, LZ77Compressor.Callback, EventListener.Factory, r6, q6, a8 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;

    public /* synthetic */ l(int i) {
        this.a = i;
    }

    @Override // defpackage.a8
    public Object a(ve veVar) {
        return (ag) this.b;
    }

    @Override // defpackage.q6
    public void accept(ArchiveEntry archiveEntry, OutputStream outputStream) throws IOException {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 4:
                Expander.lambda$expand$4((TarFile) obj, (TarArchiveEntry) archiveEntry, outputStream);
                break;
            default:
                Expander.lambda$expand$6((ZipFile) obj, (ZipArchiveEntry) archiveEntry, outputStream);
                break;
        }
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return EventListener.lambda$factory$0((EventListener) this.b, call);
    }

    @Override // defpackage.r6
    public ArchiveEntry get() {
        return Expander.lambda$expand$3((Iterator) this.b);
    }

    @Override // org.apache.commons.compress.utils.ByteUtils.ByteSupplier
    public int getAsByte() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((AbstractLZ77CompressorInputStream) obj).readOneByte();
            case 6:
                return ((FramedLZ4CompressorInputStream) obj).readOneByte();
            default:
                return ((FramedSnappyCompressorInputStream) obj).readOneByte();
        }
    }

    @Override // org.apache.commons.compress.compressors.lz77support.LZ77Compressor.Callback
    public void accept(LZ77Compressor.Block block) throws IOException {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                ((BlockLZ4CompressorOutputStream) obj).lambda$new$0(block);
                break;
            default:
                ((SnappyCompressorOutputStream) obj).lambda$new$0(block);
                break;
        }
    }
}
