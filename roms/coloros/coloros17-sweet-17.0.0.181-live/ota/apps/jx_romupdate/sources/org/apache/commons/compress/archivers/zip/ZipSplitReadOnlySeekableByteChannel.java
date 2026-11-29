package org.apache.commons.compress.archivers.zip;

import defpackage.j;
import defpackage.k3;
import defpackage.ld;
import defpackage.t6;
import defpackage.wa;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.commons.compress.utils.FileNameUtils;
import org.apache.commons.compress.utils.MultiReadOnlySeekableByteChannel;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ZipSplitReadOnlySeekableByteChannel extends MultiReadOnlySeekableByteChannel {
    private static final Path[] EMPTY_PATH_ARRAY = new Path[0];
    private static final int ZIP_SPLIT_SIGNATURE_LENGTH = 4;
    private final ByteBuffer zipSplitSignatureByteBuffer;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class a implements Comparator, Serializable {
        private static final long serialVersionUID = 20200123;

        private a() {
        }

        @Override // java.util.Comparator
        public int compare(Path path, Path path2) {
            String extension = FileNameUtils.getExtension(path);
            String extension2 = FileNameUtils.getExtension(path2);
            if (!extension.startsWith(CompressorStreamFactory.Z)) {
                return -1;
            }
            if (extension2.startsWith(CompressorStreamFactory.Z)) {
                return Integer.valueOf(Integer.parseInt(extension.substring(1))).compareTo(Integer.valueOf(Integer.parseInt(extension2.substring(1))));
            }
            return 1;
        }
    }

    public ZipSplitReadOnlySeekableByteChannel(List<SeekableByteChannel> list) throws IOException {
        super(list);
        this.zipSplitSignatureByteBuffer = ByteBuffer.allocate(4);
        assertSplitSignature(list);
    }

    private void assertSplitSignature(List<SeekableByteChannel> list) throws IOException {
        SeekableByteChannel seekableByteChannel = list.get(0);
        seekableByteChannel.position(0L);
        this.zipSplitSignatureByteBuffer.rewind();
        seekableByteChannel.read(this.zipSplitSignatureByteBuffer);
        if (new ZipLong(this.zipSplitSignatureByteBuffer.array()).equals(ZipLong.DD_SIG)) {
            seekableByteChannel.position(0L);
        } else {
            seekableByteChannel.position(0L);
            k3.y("The first ZIP split segment does not begin with split ZIP file signature");
        }
    }

    public static SeekableByteChannel buildFromLastSplitSegment(Path path) throws IOException {
        if (!FileNameUtils.getExtension(path).equalsIgnoreCase(ArchiveStreamFactory.ZIP)) {
            k3.w("The extension of last ZIP split segment should be .zip");
            return null;
        }
        Path parent = path.getParent() != null ? path.getParent() : path.getFileSystem().getPath(".", new String[0]);
        Pattern patternCompile = Pattern.compile(Pattern.quote(FileNameUtils.getBaseName(path)) + ".[zZ][0-9]+");
        Stream<Path> streamWalk = Files.walk(parent, 1, new FileVisitOption[0]);
        try {
            Stream<Path> streamFilter = streamWalk.filter(new wa(5));
            j jVar = new j(3);
            jVar.b = patternCompile;
            VarHandle.storeStoreFence();
            ArrayList arrayList = (ArrayList) streamFilter.filter(jVar).sorted(new a()).collect(Collectors.toCollection(new t6(17)));
            streamWalk.close();
            return forPaths(path, arrayList);
        } catch (Throwable th) {
            if (streamWalk != null) {
                try {
                    streamWalk.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static SeekableByteChannel forFiles(File... fileArr) {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(fileArr, "files must not be null");
        for (File file : fileArr) {
            arrayList.add(file.toPath());
        }
        return forPaths((Path[]) arrayList.toArray(EMPTY_PATH_ARRAY));
    }

    public static SeekableByteChannel forOrderedSeekableByteChannels(SeekableByteChannel seekableByteChannel, Iterable<SeekableByteChannel> iterable) {
        Objects.requireNonNull(iterable, "channels");
        Objects.requireNonNull(seekableByteChannel, "lastSegmentChannel");
        ArrayList arrayList = new ArrayList();
        ld ldVar = new ld(3);
        ldVar.b = arrayList;
        VarHandle.storeStoreFence();
        iterable.forEach(ldVar);
        arrayList.add(seekableByteChannel);
        return forOrderedSeekableByteChannels((SeekableByteChannel[]) arrayList.toArray(new SeekableByteChannel[0]));
    }

    public static SeekableByteChannel forPaths(List<Path> list, OpenOption[] openOptionArr) {
        ArrayList arrayList = new ArrayList();
        Objects.requireNonNull(list, "paths must not be null");
        Iterator<Path> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Files.newByteChannel(it.next(), openOptionArr));
        }
        return arrayList.size() == 1 ? (SeekableByteChannel) arrayList.get(0) : new ZipSplitReadOnlySeekableByteChannel(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$buildFromLastSplitSegment$0(Path path) {
        return Files.isRegularFile(path, new LinkOption[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$buildFromLastSplitSegment$1(Pattern pattern, Path path) {
        return pattern.matcher(path.getFileName().toString()).matches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$forFiles$2(List list, File file) {
        list.add(file.toPath());
    }

    public static SeekableByteChannel forFiles(File file, Iterable<File> iterable) {
        Objects.requireNonNull(iterable, "files");
        Objects.requireNonNull(file, "lastSegmentFile");
        ArrayList arrayList = new ArrayList();
        ld ldVar = new ld(2);
        ldVar.b = arrayList;
        VarHandle.storeStoreFence();
        iterable.forEach(ldVar);
        return forPaths(file.toPath(), arrayList);
    }

    public static SeekableByteChannel forOrderedSeekableByteChannels(SeekableByteChannel... seekableByteChannelArr) {
        Objects.requireNonNull(seekableByteChannelArr, "channels must not be null");
        if (seekableByteChannelArr.length == 1) {
            return seekableByteChannelArr[0];
        }
        return new ZipSplitReadOnlySeekableByteChannel(Arrays.asList(seekableByteChannelArr));
    }

    public static SeekableByteChannel forPaths(Path... pathArr) {
        return forPaths((List<Path>) Arrays.asList(pathArr), new OpenOption[]{StandardOpenOption.READ});
    }

    public static SeekableByteChannel forPaths(Path path, Iterable<Path> iterable) {
        Objects.requireNonNull(iterable, "paths");
        Objects.requireNonNull(path, "lastSegmentPath");
        ArrayList arrayList = new ArrayList();
        ld ldVar = new ld(1);
        ldVar.b = arrayList;
        VarHandle.storeStoreFence();
        iterable.forEach(ldVar);
        arrayList.add(path);
        return forPaths((Path[]) arrayList.toArray(EMPTY_PATH_ARRAY));
    }

    public static SeekableByteChannel buildFromLastSplitSegment(File file) {
        return buildFromLastSplitSegment(file.toPath());
    }
}
