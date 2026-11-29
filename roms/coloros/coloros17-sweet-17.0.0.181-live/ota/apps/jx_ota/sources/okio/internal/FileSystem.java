package okio.internal;

import com.heytap.backup.sdk.common.utils.Constants;
import dc.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.j;
import kotlin.collections.u;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlin.sequences.k;
import kotlin.sequences.l;
import nf.c;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.Okio;
import okio.Path;
import okio.Source;

/* JADX INFO: renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0010\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\r\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aK\u0010\u001e\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010 \u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lokio/FileSystem;", "Lokio/Path;", Constants.MessagerConstants.PATH_KEY, "Lokio/FileMetadata;", "commonMetadata", "(Lokio/FileSystem;Lokio/Path;)Lokio/FileMetadata;", "", "commonExists", "(Lokio/FileSystem;Lokio/Path;)Z", "dir", "mustCreate", "Lkotlin/n;", "commonCreateDirectories", "(Lokio/FileSystem;Lokio/Path;Z)V", "source", "target", "commonCopy", "(Lokio/FileSystem;Lokio/Path;Lokio/Path;)V", "fileOrDirectory", "mustExist", "commonDeleteRecursively", "followSymlinks", "Lkotlin/sequences/j;", "commonListRecursively", "(Lokio/FileSystem;Lokio/Path;Z)Lkotlin/sequences/j;", "Lkotlin/sequences/l;", "fileSystem", "Lkotlin/collections/j;", "stack", "postorder", "collectRecursively", "(Lkotlin/sequences/l;Lokio/FileSystem;Lkotlin/collections/j;Lokio/Path;ZZLkotlin/coroutines/c;)Ljava/lang/Object;", "symlinkTarget", "(Lokio/FileSystem;Lokio/Path;)Lokio/Path;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FileSystem {

    /* JADX INFO: renamed from: okio.internal.-FileSystem$collectRecursively$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @c(c = "okio.internal.-FileSystem", f = "FileSystem.kt", l = {116, 135, 145}, m = "collectRecursively")
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileSystem.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "Lokio/Path;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 9, 0})
    @c(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", l = {96}, m = "invokeSuspend")
    public static final class C00461 extends RestrictedSuspendLambda implements sf.c {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ okio.FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00461(Path path, okio.FileSystem fileSystem, boolean z10, kotlin.coroutines.c<? super C00461> cVar) {
            super(2, cVar);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<n> create(Object obj, kotlin.coroutines.c<?> cVar) {
            C00461 c00461 = new C00461(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, cVar);
            c00461.L$0 = obj;
            return c00461;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            l lVar;
            j jVar;
            Iterator<Path> it;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i9 = this.label;
            if (i9 == 0) {
                d.b(obj);
                l lVar2 = (l) this.L$0;
                j jVar2 = new j();
                jVar2.addLast(this.$dir);
                lVar = lVar2;
                jVar = jVar2;
                it = this.$this_commonListRecursively.list(this.$dir).iterator();
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                j jVar3 = (j) this.L$1;
                l lVar3 = (l) this.L$0;
                d.b(obj);
                jVar = jVar3;
                lVar = lVar3;
            }
            while (it.hasNext()) {
                Path next = it.next();
                okio.FileSystem fileSystem = this.$this_commonListRecursively;
                boolean z10 = this.$followSymlinks;
                this.L$0 = lVar;
                this.L$1 = jVar;
                this.L$2 = it;
                this.label = 1;
                if (FileSystem.collectRecursively(lVar, fileSystem, jVar, next, z10, false, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return n.f10928a;
        }

        @Override // sf.c
        public final Object invoke(l lVar, kotlin.coroutines.c<? super n> cVar) {
            return ((C00461) create(lVar, cVar)).invokeSuspend(n.f10928a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ed A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #0 {all -> 0x005d, blocks: (B:17:0x0058, B:48:0x00e7, B:50:0x00ed), top: B:64:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:0: B:48:0x00e7->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object collectRecursively(l lVar, okio.FileSystem fileSystem, j jVar, Path path, boolean z10, boolean z11, kotlin.coroutines.c<? super n> cVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        okio.FileSystem fileSystem2;
        j jVar2;
        boolean z12;
        l lVar2;
        boolean z13;
        j jVar3;
        l lVar3;
        okio.FileSystem fileSystem3;
        boolean z14;
        boolean z15;
        Iterator<Path> it;
        Path path2;
        Path next;
        Path path3 = path;
        boolean z16 = z11;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i9 = anonymousClass1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i9 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        n nVar = n.f10928a;
        if (i10 == 0) {
            d.b(obj);
            if (z16) {
                fileSystem2 = fileSystem;
                jVar2 = jVar;
                z12 = z10;
            } else {
                anonymousClass1.L$0 = lVar;
                fileSystem2 = fileSystem;
                anonymousClass1.L$1 = fileSystem2;
                jVar2 = jVar;
                anonymousClass1.L$2 = jVar2;
                anonymousClass1.L$3 = path3;
                z12 = z10;
                anonymousClass1.Z$0 = z12;
                anonymousClass1.Z$1 = z16;
                anonymousClass1.label = 1;
                if (lVar.c(path3, anonymousClass1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            boolean z17 = z12;
            lVar2 = lVar;
            z13 = z17;
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    z15 = anonymousClass1.Z$1;
                    z14 = anonymousClass1.Z$0;
                    it = (Iterator) anonymousClass1.L$4;
                    path2 = (Path) anonymousClass1.L$3;
                    jVar3 = (j) anonymousClass1.L$2;
                    fileSystem3 = (okio.FileSystem) anonymousClass1.L$1;
                    lVar3 = (l) anonymousClass1.L$0;
                    try {
                        d.b(obj);
                        while (it.hasNext()) {
                            next = it.next();
                            anonymousClass1.L$0 = lVar3;
                            anonymousClass1.L$1 = fileSystem3;
                            anonymousClass1.L$2 = jVar3;
                            anonymousClass1.L$3 = path2;
                            anonymousClass1.L$4 = it;
                            anonymousClass1.Z$0 = z14;
                            anonymousClass1.Z$1 = z15;
                            anonymousClass1.label = 2;
                            if (collectRecursively(lVar3, fileSystem3, jVar3, next, z14, z15, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        jVar3.removeLast();
                        z16 = z15;
                        path3 = path2;
                        lVar2 = lVar3;
                        if (z16) {
                            anonymousClass1.L$0 = null;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 3;
                            if (lVar2.c(path3, anonymousClass1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        jVar3.removeLast();
                        throw th;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.b(obj);
                }
                return nVar;
            }
            boolean z18 = anonymousClass1.Z$1;
            boolean z19 = anonymousClass1.Z$0;
            Path path4 = (Path) anonymousClass1.L$3;
            jVar2 = (j) anonymousClass1.L$2;
            okio.FileSystem fileSystem4 = (okio.FileSystem) anonymousClass1.L$1;
            lVar2 = (l) anonymousClass1.L$0;
            d.b(obj);
            fileSystem2 = fileSystem4;
            z16 = z18;
            z13 = z19;
            path3 = path4;
        }
        List<Path> listListOrNull = fileSystem2.listOrNull(path3);
        if (listListOrNull == null) {
            listListOrNull = EmptyList.INSTANCE;
        }
        if (!listListOrNull.isEmpty()) {
            int i11 = 0;
            Path path5 = path3;
            while (true) {
                if (z13 && jVar2.contains(path5)) {
                    throw new IOException(a.j(path3, "symlink cycle at "));
                }
                Path pathSymlinkTarget = symlinkTarget(fileSystem2, path5);
                if (pathSymlinkTarget == null) {
                    if (z13 || i11 == 0) {
                        jVar2.addLast(path5);
                        try {
                            lVar3 = lVar2;
                            fileSystem3 = fileSystem2;
                            Path path6 = path3;
                            z14 = z13;
                            z15 = z16;
                            it = listListOrNull.iterator();
                            jVar3 = jVar2;
                            path2 = path6;
                            while (it.hasNext()) {
                                next = it.next();
                                anonymousClass1.L$0 = lVar3;
                                anonymousClass1.L$1 = fileSystem3;
                                anonymousClass1.L$2 = jVar3;
                                anonymousClass1.L$3 = path2;
                                anonymousClass1.L$4 = it;
                                anonymousClass1.Z$0 = z14;
                                anonymousClass1.Z$1 = z15;
                                anonymousClass1.label = 2;
                                if (collectRecursively(lVar3, fileSystem3, jVar3, next, z14, z15, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                            jVar3.removeLast();
                            z16 = z15;
                            path3 = path2;
                            lVar2 = lVar3;
                        } catch (Throwable th2) {
                            th = th2;
                            jVar3 = jVar2;
                            jVar3.removeLast();
                            throw th;
                        }
                    }
                    return nVar;
                }
                i11++;
                path5 = pathSymlinkTarget;
            }
        }
        if (z16) {
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            if (lVar2.c(path3, anonymousClass1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return nVar;
    }

    public static final void commonCopy(okio.FileSystem fileSystem, Path source, Path target) throws IOException {
        Long lValueOf;
        Throwable th;
        Long lValueOf2;
        kotlin.jvm.internal.j.g(fileSystem, "<this>");
        kotlin.jvm.internal.j.g(source, "source");
        kotlin.jvm.internal.j.g(target, "target");
        Source source2 = fileSystem.source(source);
        Throwable th2 = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(target));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source2));
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                th = null;
            } catch (Throwable th4) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th5) {
                        hg.c.a(th4, th5);
                    }
                }
                th = th4;
                lValueOf2 = null;
            }
            if (th != null) {
                throw th;
            }
            kotlin.jvm.internal.j.d(lValueOf2);
            lValueOf = Long.valueOf(lValueOf2.longValue());
            if (source2 != null) {
                try {
                    source2.close();
                } catch (Throwable th6) {
                    th2 = th6;
                }
            }
            if (th2 != null) {
                throw th2;
            }
            kotlin.jvm.internal.j.d(lValueOf);
        } catch (Throwable th7) {
            if (source2 != null) {
                try {
                    source2.close();
                } catch (Throwable th8) {
                    hg.c.a(th7, th8);
                }
            }
            th2 = th7;
            lValueOf = null;
        }
    }

    public static final void commonCreateDirectories(okio.FileSystem fileSystem, Path dir, boolean z10) throws IOException {
        kotlin.jvm.internal.j.g(fileSystem, "<this>");
        kotlin.jvm.internal.j.g(dir, "dir");
        j jVar = new j();
        for (Path pathParent = dir; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            jVar.addFirst(pathParent);
        }
        if (z10 && jVar.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = jVar.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(okio.FileSystem fileSystem, Path fileOrDirectory, boolean z10) throws IOException {
        kotlin.jvm.internal.j.g(fileSystem, "<this>");
        kotlin.jvm.internal.j.g(fileOrDirectory, "fileOrDirectory");
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(fileSystem, fileOrDirectory, null);
        k kVar = new k();
        kVar.d = v6.a.n(fileSystem$commonDeleteRecursively$sequence$1, kVar, kVar);
        while (kVar.hasNext()) {
            fileSystem.delete((Path) kVar.next(), z10 && !kVar.hasNext());
        }
    }

    public static final boolean commonExists(okio.FileSystem fileSystem, Path path) throws IOException {
        kotlin.jvm.internal.j.g(fileSystem, "<this>");
        kotlin.jvm.internal.j.g(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final kotlin.sequences.j commonListRecursively(okio.FileSystem fileSystem, Path dir, boolean z10) throws IOException {
        kotlin.jvm.internal.j.g(fileSystem, "<this>");
        kotlin.jvm.internal.j.g(dir, "dir");
        return new u(new C00461(dir, fileSystem, z10, null));
    }

    public static final FileMetadata commonMetadata(okio.FileSystem fileSystem, Path path) throws IOException {
        kotlin.jvm.internal.j.g(fileSystem, "<this>");
        kotlin.jvm.internal.j.g(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException(a.j(path, "no such file: "));
    }

    public static final Path symlinkTarget(okio.FileSystem fileSystem, Path path) throws IOException {
        kotlin.jvm.internal.j.g(fileSystem, "<this>");
        kotlin.jvm.internal.j.g(path, "path");
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        kotlin.jvm.internal.j.d(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
