package okio.internal;

import aa.f;
import ca.c;
import ca.e;
import ca.h;
import ja.p;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import ka.i;
import okio.BufferedSink;
import okio.FileMetadata;
import okio.Okio;
import okio.Path;
import okio.Source;
import okio.a;
import w9.k;
import x1.d;
import x1.j;

/* JADX INFO: renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class FileSystem {

    /* JADX INFO: renamed from: okio.internal.-FileSystem$collectRecursively$1, reason: invalid class name */
    @e(c = "okio.internal.-FileSystem", f = "FileSystem.kt", l = {116, 135, 145}, m = "collectRecursively")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(f fVar) {
            super(fVar);
        }

        @Override // ca.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileSystem.collectRecursively(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: okio.internal.-FileSystem$commonListRecursively$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", l = {96}, m = "invokeSuspend")
    public static final class C00071 extends h implements p {
        final /* synthetic */ Path $dir;
        final /* synthetic */ boolean $followSymlinks;
        final /* synthetic */ okio.FileSystem $this_commonListRecursively;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00071(Path path, okio.FileSystem fileSystem, boolean z10, f fVar) {
            super(fVar);
            this.$dir = path;
            this.$this_commonListRecursively = fileSystem;
            this.$followSymlinks = z10;
        }

        @Override // ca.a
        public final f create(Object obj, f fVar) {
            C00071 c00071 = new C00071(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, fVar);
            c00071.L$0 = obj;
            return c00071;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0049  */
        /* JADX WARN: Code duplicated, block: B:13:0x0064 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0062 -> B:14:0x0065). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // ca.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                ba.a r0 = ba.a.f2642a
                int r1 = r11.label
                r2 = 1
                if (r1 == 0) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r11.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r11.L$1
                x9.i r3 = (x9.i) r3
                java.lang.Object r4 = r11.L$0
                ra.f r4 = (ra.f) r4
                ra.i.n(r12)
                r10 = r11
                r6 = r3
                goto L65
            L1b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L23:
                ra.i.n(r12)
                java.lang.Object r12 = r11.L$0
                ra.f r12 = (ra.f) r12
                x9.i r1 = new x9.i
                r1.<init>()
                okio.Path r3 = r11.$dir
                r1.addLast(r3)
                okio.FileSystem r3 = r11.$this_commonListRecursively
                okio.Path r4 = r11.$dir
                java.util.List r3 = r3.list(r4)
                java.util.Iterator r3 = r3.iterator()
                r4 = r12
                r6 = r1
                r1 = r3
            L43:
                boolean r12 = r1.hasNext()
                if (r12 == 0) goto L67
                java.lang.Object r12 = r1.next()
                r7 = r12
                okio.Path r7 = (okio.Path) r7
                okio.FileSystem r5 = r11.$this_commonListRecursively
                boolean r8 = r11.$followSymlinks
                r11.L$0 = r4
                r11.L$1 = r6
                r11.L$2 = r1
                r11.label = r2
                r9 = 0
                r10 = r11
                java.lang.Object r11 = okio.internal.FileSystem.collectRecursively(r4, r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L65
                return r0
            L65:
                r11 = r10
                goto L43
            L67:
                w9.k r11 = w9.k.f10214a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.internal.FileSystem.C00071.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // ja.p
        public final Object invoke(ra.f fVar, f fVar2) {
            return ((C00071) create(fVar, fVar2)).invokeSuspend(k.f10214a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ef A[Catch: all -> 0x012e, TRY_LEAVE, TryCatch #2 {all -> 0x012e, blocks: (B:47:0x00e9, B:49:0x00ef, B:46:0x00e1), top: B:73:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0126 -> B:20:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object collectRecursively(ra.f r16, okio.FileSystem r17, x9.i r18, okio.Path r19, boolean r20, boolean r21, aa.f r22) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.FileSystem.collectRecursively(ra.f, okio.FileSystem, x9.i, okio.Path, boolean, boolean, aa.f):java.lang.Object");
    }

    public static final void commonCopy(okio.FileSystem fileSystem, Path path, Path path2) {
        Long lValueOf;
        Throwable th;
        Long lValueOf2;
        i.e(fileSystem, "<this>");
        i.e(path, "source");
        i.e(path2, "target");
        Source source = fileSystem.source(path);
        Throwable th2 = null;
        try {
            BufferedSink bufferedSinkBuffer = Okio.buffer(fileSystem.sink(path2));
            try {
                lValueOf2 = Long.valueOf(bufferedSinkBuffer.writeAll(source));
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
                        d.a(th4, th5);
                    }
                }
                th = th4;
                lValueOf2 = null;
            }
            if (th != null) {
                throw th;
            }
            i.b(lValueOf2);
            lValueOf = Long.valueOf(lValueOf2.longValue());
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th6) {
                    th2 = th6;
                }
            }
            if (th2 != null) {
                throw th2;
            }
            i.b(lValueOf);
        } catch (Throwable th7) {
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th8) {
                    d.a(th7, th8);
                }
            }
            th2 = th7;
            lValueOf = null;
        }
    }

    public static final void commonCreateDirectories(okio.FileSystem fileSystem, Path path, boolean z10) {
        i.e(fileSystem, "<this>");
        i.e(path, "dir");
        x9.i iVar = new x9.i();
        for (Path pathParent = path; pathParent != null && !fileSystem.exists(pathParent); pathParent = pathParent.parent()) {
            iVar.addFirst(pathParent);
        }
        if (z10 && iVar.isEmpty()) {
            throw new IOException(path + " already exists.");
        }
        Iterator<E> it = iVar.iterator();
        while (it.hasNext()) {
            fileSystem.createDirectory((Path) it.next());
        }
    }

    public static final void commonDeleteRecursively(okio.FileSystem fileSystem, Path path, boolean z10) {
        i.e(fileSystem, "<this>");
        i.e(path, "fileOrDirectory");
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(fileSystem, path, null);
        ra.e eVar = new ra.e();
        eVar.f8710c = j.c(eVar, eVar, fileSystem$commonDeleteRecursively$sequence$1);
        while (eVar.hasNext()) {
            fileSystem.delete((Path) eVar.next(), z10 && !eVar.hasNext());
        }
    }

    public static final boolean commonExists(okio.FileSystem fileSystem, Path path) {
        i.e(fileSystem, "<this>");
        i.e(path, "path");
        return fileSystem.metadataOrNull(path) != null;
    }

    public static final ra.d commonListRecursively(okio.FileSystem fileSystem, Path path, boolean z10) {
        i.e(fileSystem, "<this>");
        i.e(path, "dir");
        return new ra.h(new C00071(path, fileSystem, z10, null));
    }

    public static final FileMetadata commonMetadata(okio.FileSystem fileSystem, Path path) throws FileNotFoundException {
        i.e(fileSystem, "<this>");
        i.e(path, "path");
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null) {
            return fileMetadataMetadataOrNull;
        }
        throw new FileNotFoundException(a.m(path, "no such file: "));
    }

    public static final Path symlinkTarget(okio.FileSystem fileSystem, Path path) {
        i.e(fileSystem, "<this>");
        i.e(path, "path");
        Path symlinkTarget = fileSystem.metadata(path).getSymlinkTarget();
        if (symlinkTarget == null) {
            return null;
        }
        Path pathParent = path.parent();
        i.b(pathParent);
        return pathParent.resolve(symlinkTarget);
    }
}
