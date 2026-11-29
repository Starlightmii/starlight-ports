package okio;

import ja.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka.i;
import ka.j;
import ka.p;
import ra.d;
import x9.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class ForwardingFileSystem extends FileSystem {
    private final FileSystem delegate;

    /* JADX INFO: renamed from: okio.ForwardingFileSystem$listRecursively$1, reason: invalid class name */
    public static final class AnonymousClass1 extends j implements l {
        public AnonymousClass1() {
            super(1);
        }

        @Override // ja.l
        public final Path invoke(Path path) {
            i.e(path, "it");
            return ForwardingFileSystem.this.onPathResult(path, "listRecursively");
        }
    }

    public ForwardingFileSystem(FileSystem fileSystem) {
        i.e(fileSystem, "delegate");
        this.delegate = fileSystem;
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z10) {
        i.e(path, "file");
        return this.delegate.appendingSink(onPathParameter(path, "appendingSink", "file"), z10);
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) {
        i.e(path, "source");
        i.e(path2, "target");
        this.delegate.atomicMove(onPathParameter(path, "atomicMove", "source"), onPathParameter(path2, "atomicMove", "target"));
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) {
        i.e(path, "path");
        return onPathResult(this.delegate.canonicalize(onPathParameter(path, "canonicalize", "path")), "canonicalize");
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z10) {
        i.e(path, "dir");
        this.delegate.createDirectory(onPathParameter(path, "createDirectory", "dir"), z10);
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) {
        i.e(path, "source");
        i.e(path2, "target");
        this.delegate.createSymlink(onPathParameter(path, "createSymlink", "source"), onPathParameter(path2, "createSymlink", "target"));
    }

    public final FileSystem delegate() {
        return this.delegate;
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z10) {
        i.e(path, "path");
        this.delegate.delete(onPathParameter(path, "delete", "path"), z10);
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) {
        i.e(path, "dir");
        List<Path> list = this.delegate.list(onPathParameter(path, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "list"));
        }
        q.z(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        i.e(path, "dir");
        List<Path> listListOrNull = this.delegate.listOrNull(onPathParameter(path, "listOrNull", "dir"));
        if (listListOrNull == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listListOrNull.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((Path) it.next(), "listOrNull"));
        }
        q.z(arrayList);
        return arrayList;
    }

    @Override // okio.FileSystem
    public d listRecursively(Path path, boolean z10) {
        i.e(path, "dir");
        d dVarListRecursively = this.delegate.listRecursively(onPathParameter(path, "listRecursively", "dir"), z10);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        i.e(dVarListRecursively, "<this>");
        return new ra.l(dVarListRecursively, anonymousClass1);
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        i.e(path, "path");
        FileMetadata fileMetadataMetadataOrNull = this.delegate.metadataOrNull(onPathParameter(path, "metadataOrNull", "path"));
        if (fileMetadataMetadataOrNull == null) {
            return null;
        }
        return fileMetadataMetadataOrNull.getSymlinkTarget() == null ? fileMetadataMetadataOrNull : FileMetadata.copy$default(fileMetadataMetadataOrNull, false, false, onPathResult(fileMetadataMetadataOrNull.getSymlinkTarget(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    public Path onPathParameter(Path path, String str, String str2) {
        i.e(path, "path");
        i.e(str, "functionName");
        i.e(str2, "parameterName");
        return path;
    }

    public Path onPathResult(Path path, String str) {
        i.e(path, "path");
        i.e(str, "functionName");
        return path;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) {
        i.e(path, "file");
        return this.delegate.openReadOnly(onPathParameter(path, "openReadOnly", "file"));
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z10, boolean z11) {
        i.e(path, "file");
        return this.delegate.openReadWrite(onPathParameter(path, "openReadWrite", "file"), z10, z11);
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z10) {
        i.e(path, "file");
        return this.delegate.sink(onPathParameter(path, "sink", "file"), z10);
    }

    @Override // okio.FileSystem
    public Source source(Path path) {
        i.e(path, "file");
        return this.delegate.source(onPathParameter(path, "source", "file"));
    }

    public String toString() {
        return p.a(getClass()).b() + '(' + this.delegate + ')';
    }
}
