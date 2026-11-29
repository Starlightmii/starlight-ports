package okio.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import ka.f;
import ka.i;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Sink;
import okio.Source;
import okio.a;
import org.apache.commons.io.IOUtils;
import sa.e;
import sa.m;
import w9.c;
import x1.j;
import x9.l;
import x9.n;
import x9.r;

/* JADX INFO: loaded from: classes.dex */
public final class ResourceFileSystem extends FileSystem {
    private static final Companion Companion = new Companion(null);
    private static final Path ROOT = Path.Companion.get$default(Path.Companion, "/", false, 1, (Object) null);
    private final ClassLoader classLoader;
    private final c roots$delegate;
    private final FileSystem systemFileSystem;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean keepPath(Path path) {
            return !m.C(path.name(), ".class", true);
        }

        public final Path getROOT() {
            return ResourceFileSystem.ROOT;
        }

        public final Path removeBase(Path path, Path path2) {
            i.e(path, "<this>");
            i.e(path2, "base");
            return getROOT().resolve(m.G(e.V(path.toString(), path2.toString()), IOUtils.DIR_SEPARATOR_WINDOWS, IOUtils.DIR_SEPARATOR_UNIX));
        }

        private Companion() {
        }
    }

    public /* synthetic */ ResourceFileSystem(ClassLoader classLoader, boolean z10, FileSystem fileSystem, int i7, f fVar) {
        this(classLoader, z10, (i7 & 4) != 0 ? FileSystem.SYSTEM : fileSystem);
    }

    private final Path canonicalizeInternal(Path path) {
        return ROOT.resolve(path, true);
    }

    private final List<w9.f> getRoots() {
        return (List) this.roots$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<w9.f> toClasspathRoots(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        i.d(resources, "getResources(...)");
        ArrayList list = Collections.list(resources);
        i.d(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = list.get(i10);
            i10++;
            URL url = (URL) obj;
            i.b(url);
            w9.f fileRoot = toFileRoot(url);
            if (fileRoot != null) {
                arrayList.add(fileRoot);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        i.d(resources2, "getResources(...)");
        ArrayList list2 = Collections.list(resources2);
        i.d(list2, "list(this)");
        ArrayList arrayList2 = new ArrayList();
        int size2 = list2.size();
        while (i7 < size2) {
            Object obj2 = list2.get(i7);
            i7++;
            URL url2 = (URL) obj2;
            i.b(url2);
            w9.f jarRoot = toJarRoot(url2);
            if (jarRoot != null) {
                arrayList2.add(jarRoot);
            }
        }
        return l.E(arrayList, arrayList2);
    }

    private final w9.f toFileRoot(URL url) {
        if (i.a(url.getProtocol(), "file")) {
            return new w9.f(this.systemFileSystem, Path.Companion.get$default(Path.Companion, new File(url.toURI()), false, 1, (Object) null));
        }
        return null;
    }

    private final w9.f toJarRoot(URL url) {
        String string = url.toString();
        i.d(string, "toString(...)");
        if (m.J(string, "jar:file:", false)) {
            int iM = (6 & 2) != 0 ? e.M(string) : 0;
            i.e(string, "<this>");
            i.e("!", "string");
            int iLastIndexOf = string.lastIndexOf("!", iM);
            if (iLastIndexOf != -1) {
                Path.Companion companion = Path.Companion;
                String strSubstring = string.substring(4, iLastIndexOf);
                i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return new w9.f(ZipFilesKt.openZip(Path.Companion.get$default(companion, new File(URI.create(strSubstring)), false, 1, (Object) null), this.systemFileSystem, ResourceFileSystem$toJarRoot$zip$1.INSTANCE), ROOT);
            }
        }
        return null;
    }

    private final String toRelativePath(Path path) {
        return canonicalizeInternal(path).relativeTo(ROOT).toString();
    }

    @Override // okio.FileSystem
    public Sink appendingSink(Path path, boolean z10) throws IOException {
        i.e(path, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void atomicMove(Path path, Path path2) throws IOException {
        i.e(path, "source");
        i.e(path2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public Path canonicalize(Path path) {
        i.e(path, "path");
        return canonicalizeInternal(path);
    }

    @Override // okio.FileSystem
    public void createDirectory(Path path, boolean z10) throws IOException {
        i.e(path, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void createSymlink(Path path, Path path2) throws IOException {
        i.e(path, "source");
        i.e(path2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public void delete(Path path, boolean z10) throws IOException {
        i.e(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public List<Path> list(Path path) throws FileNotFoundException {
        i.e(path, "dir");
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (w9.f fVar : getRoots()) {
            FileSystem fileSystem = (FileSystem) fVar.f10207a;
            Path path2 = (Path) fVar.f10208b;
            try {
                List<Path> list = fileSystem.list(path2.resolve(relativePath));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (Companion.keepPath((Path) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(n.y(arrayList));
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    arrayList2.add(Companion.removeBase((Path) obj2, path2));
                }
                r.A(linkedHashSet, arrayList2);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return l.G(linkedHashSet);
        }
        throw new FileNotFoundException(a.m(path, "file not found: "));
    }

    @Override // okio.FileSystem
    public List<Path> listOrNull(Path path) {
        i.e(path, "dir");
        String relativePath = toRelativePath(path);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<w9.f> it = getRoots().iterator();
        boolean z10 = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            w9.f next = it.next();
            FileSystem fileSystem = (FileSystem) next.f10207a;
            Path path2 = (Path) next.f10208b;
            List<Path> listListOrNull = fileSystem.listOrNull(path2.resolve(relativePath));
            if (listListOrNull != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOrNull) {
                    if (Companion.keepPath((Path) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(n.y(arrayList2));
                int size = arrayList2.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList2.get(i7);
                    i7++;
                    arrayList3.add(Companion.removeBase((Path) obj2, path2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                r.A(linkedHashSet, arrayList);
                z10 = true;
            }
        }
        if (z10) {
            return l.G(linkedHashSet);
        }
        return null;
    }

    @Override // okio.FileSystem
    public FileMetadata metadataOrNull(Path path) {
        i.e(path, "path");
        if (!Companion.keepPath(path)) {
            return null;
        }
        String relativePath = toRelativePath(path);
        for (w9.f fVar : getRoots()) {
            FileMetadata fileMetadataMetadataOrNull = ((FileSystem) fVar.f10207a).metadataOrNull(((Path) fVar.f10208b).resolve(relativePath));
            if (fileMetadataMetadataOrNull != null) {
                return fileMetadataMetadataOrNull;
            }
        }
        return null;
    }

    @Override // okio.FileSystem
    public FileHandle openReadOnly(Path path) throws FileNotFoundException {
        i.e(path, "file");
        if (!Companion.keepPath(path)) {
            throw new FileNotFoundException(a.m(path, "file not found: "));
        }
        String relativePath = toRelativePath(path);
        Iterator<w9.f> it = getRoots().iterator();
        while (it.hasNext()) {
            w9.f next = it.next();
            try {
                return ((FileSystem) next.f10207a).openReadOnly(((Path) next.f10208b).resolve(relativePath));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException(a.m(path, "file not found: "));
    }

    @Override // okio.FileSystem
    public FileHandle openReadWrite(Path path, boolean z10, boolean z11) throws IOException {
        i.e(path, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.FileSystem
    public Sink sink(Path path, boolean z10) throws IOException {
        i.e(path, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.FileSystem
    public Source source(Path path) throws FileNotFoundException {
        Source source;
        i.e(path, "file");
        if (!Companion.keepPath(path)) {
            throw new FileNotFoundException(a.m(path, "file not found: "));
        }
        Path path2 = ROOT;
        InputStream resourceAsStream = this.classLoader.getResourceAsStream(Path.resolve$default(path2, path, false, 2, (Object) null).relativeTo(path2).toString());
        if (resourceAsStream == null || (source = Okio.source(resourceAsStream)) == null) {
            throw new FileNotFoundException(a.m(path, "file not found: "));
        }
        return source;
    }

    public ResourceFileSystem(ClassLoader classLoader, boolean z10, FileSystem fileSystem) {
        i.e(classLoader, "classLoader");
        i.e(fileSystem, "systemFileSystem");
        this.classLoader = classLoader;
        this.systemFileSystem = fileSystem;
        this.roots$delegate = j.l(new ResourceFileSystem$roots$2(this));
        if (z10) {
            getRoots().size();
        }
    }
}
