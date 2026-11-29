package org.apache.commons.compress.harmony.pack200;

import defpackage.a9;
import defpackage.l3;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Archive {
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private long currentSegmentSize;
    private JarFile jarFile;
    private final JarInputStream jarInputStream;
    private final PackingOptions options;
    private final OutputStream outputStream;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class b {
        private int byteAmount;
        private final List<Pack200ClassReader> classList;
        private final List<a> fileList;
        private int packedByteAmount;

        public b(List<Pack200ClassReader> list, List<a> list2) {
            this.classList = list;
            this.fileList = list2;
            this.byteAmount = 0;
            int iSum = list.stream().mapToInt(new l3(0)).sum();
            this.byteAmount = iSum;
            this.byteAmount = list2.stream().mapToInt(new l3(1)).sum() + iSum;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$new$0(Pack200ClassReader pack200ClassReader) {
            return pack200ClassReader.b.length;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$new$1(a aVar) {
            return aVar.contents.length;
        }

        public void addPackedByteAmount(int i) {
            this.packedByteAmount += i;
        }

        public int classListSize() {
            return this.classList.size();
        }

        public int fileListSize() {
            return this.fileList.size();
        }

        public int getByteAmount() {
            return this.byteAmount;
        }

        public List<Pack200ClassReader> getClassList() {
            return this.classList;
        }

        public List<a> getFileList() {
            return this.fileList;
        }

        public int getPackedByteAmount() {
            return this.packedByteAmount;
        }
    }

    public Archive(JarFile jarFile, OutputStream outputStream, PackingOptions packingOptions) {
        packingOptions = packingOptions == null ? new PackingOptions() : packingOptions;
        this.options = packingOptions;
        this.outputStream = new BufferedOutputStream(packingOptions.isGzip() ? new GZIPOutputStream(outputStream) : outputStream);
        this.jarFile = jarFile;
        this.jarInputStream = null;
        PackingUtils.config(packingOptions);
    }

    private boolean addJarEntry(a aVar, List<Pack200ClassReader> list, List<a> list2) {
        long segmentLimit = this.options.getSegmentLimit();
        if (segmentLimit != -1 && segmentLimit != 0) {
            long jEstimateSize = estimateSize(aVar);
            long j = this.currentSegmentSize;
            if (jEstimateSize + j > segmentLimit && j > 0) {
                return false;
            }
            this.currentSegmentSize = j + jEstimateSize;
        }
        String name = aVar.getName();
        if (name.endsWith(".class") && !this.options.isPassFile(name)) {
            Pack200ClassReader pack200ClassReader = new Pack200ClassReader(aVar.contents);
            pack200ClassReader.setFileName(name);
            list.add(pack200ClassReader);
            aVar.contents = EMPTY_BYTE_ARRAY;
        }
        list2.add(aVar);
        return true;
    }

    private void doNormalPack() throws IOException {
        PackingUtils.log("Start to perform a normal packing");
        JarInputStream jarInputStream = this.jarInputStream;
        List<a> packingFileListFromJar = jarInputStream != null ? PackingUtils.getPackingFileListFromJar(jarInputStream, this.options.isKeepFileOrder()) : PackingUtils.getPackingFileListFromJar(this.jarFile, this.options.isKeepFileOrder());
        List<b> listSplitIntoSegments = splitIntoSegments(packingFileListFromJar);
        int size = listSplitIntoSegments.size();
        int byteAmount = 0;
        int packedByteAmount = 0;
        for (int i = 0; i < size; i++) {
            b bVar = listSplitIntoSegments.get(i);
            new Segment().pack(bVar, this.outputStream, this.options);
            byteAmount += bVar.getByteAmount();
            packedByteAmount += bVar.getPackedByteAmount();
        }
        StringBuilder sbH = a9.h("Total: Packed ", byteAmount, " input bytes of ");
        sbH.append(packingFileListFromJar.size());
        sbH.append(" files into ");
        sbH.append(packedByteAmount);
        sbH.append(" bytes in ");
        a9.i(sbH, size, " segments");
        this.outputStream.close();
    }

    private void doZeroEffortPack() throws IOException {
        PackingUtils.log("Start to perform a zero-effort packing");
        JarInputStream jarInputStream = this.jarInputStream;
        if (jarInputStream != null) {
            PackingUtils.copyThroughJar(jarInputStream, this.outputStream);
        } else {
            PackingUtils.copyThroughJar(this.jarFile, this.outputStream);
        }
    }

    private long estimateSize(a aVar) {
        String name = aVar.getName();
        if (name.startsWith("META-INF") || name.startsWith("/META-INF")) {
            return 0L;
        }
        long length = aVar.contents.length;
        return ((long) name.length()) + (length >= 0 ? length : 0L) + 5;
    }

    private List<b> splitIntoSegments(List<a> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long segmentLimit = this.options.getSegmentLimit();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a aVar = list.get(i);
            if (!addJarEntry(aVar, arrayList2, arrayList3)) {
                arrayList.add(new b(arrayList2, arrayList3));
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                this.currentSegmentSize = 0L;
                addJarEntry(aVar, arrayList2, arrayList3);
                this.currentSegmentSize = 0L;
            } else if (segmentLimit == 0 && estimateSize(aVar) > 0) {
                arrayList.add(new b(arrayList2, arrayList3));
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
            }
        }
        if (arrayList2.size() <= 0 && arrayList3.size() <= 0) {
            return arrayList;
        }
        arrayList.add(new b(arrayList2, arrayList3));
        return arrayList;
    }

    public void pack() throws IOException {
        if (this.options.getEffort() == 0) {
            doZeroEffortPack();
        } else {
            doNormalPack();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class a {
        private byte[] contents;
        private final boolean deflateHint;
        private final boolean isDirectory;
        private final long modtime;
        private final String name;

        public a(byte[] bArr, JarEntry jarEntry) {
            this.name = jarEntry.getName();
            this.contents = bArr;
            this.modtime = jarEntry.getTime();
            this.deflateHint = jarEntry.getMethod() == 8;
            this.isDirectory = jarEntry.isDirectory();
        }

        public byte[] getContents() {
            return this.contents;
        }

        public long getModtime() {
            return this.modtime;
        }

        public String getName() {
            return this.name;
        }

        public boolean isDefalteHint() {
            return this.deflateHint;
        }

        public boolean isDirectory() {
            return this.isDirectory;
        }

        public void setContents(byte[] bArr) {
            this.contents = bArr;
        }

        public String toString() {
            return this.name;
        }

        public a(String str, byte[] bArr, long j) {
            this.name = str;
            this.contents = bArr;
            this.modtime = j;
            this.deflateHint = false;
            this.isDirectory = false;
        }
    }

    public Archive(JarInputStream jarInputStream, OutputStream outputStream, PackingOptions packingOptions) {
        this.jarInputStream = jarInputStream;
        packingOptions = packingOptions == null ? new PackingOptions() : packingOptions;
        this.options = packingOptions;
        this.outputStream = new BufferedOutputStream(packingOptions.isGzip() ? new GZIPOutputStream(outputStream) : outputStream);
        PackingUtils.config(packingOptions);
    }
}
