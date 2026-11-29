package okio.internal;

import aa.f;
import ba.a;
import ca.e;
import ca.h;
import ja.p;
import okio.FileSystem;
import okio.Path;
import ra.i;
import w9.k;

/* JADX INFO: renamed from: okio.internal.-FileSystem$commonDeleteRecursively$sequence$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
@e(c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", l = {75}, m = "invokeSuspend")
public final class FileSystem$commonDeleteRecursively$sequence$1 extends h implements p {
    final /* synthetic */ Path $fileOrDirectory;
    final /* synthetic */ FileSystem $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystem$commonDeleteRecursively$sequence$1(FileSystem fileSystem, Path path, f fVar) {
        super(fVar);
        this.$this_commonDeleteRecursively = fileSystem;
        this.$fileOrDirectory = path;
    }

    @Override // ca.a
    public final f create(Object obj, f fVar) {
        FileSystem$commonDeleteRecursively$sequence$1 fileSystem$commonDeleteRecursively$sequence$1 = new FileSystem$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, fVar);
        fileSystem$commonDeleteRecursively$sequence$1.L$0 = obj;
        return fileSystem$commonDeleteRecursively$sequence$1;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f2642a;
        int i7 = this.label;
        if (i7 == 0) {
            i.n(obj);
            ra.f fVar = (ra.f) this.L$0;
            FileSystem fileSystem = this.$this_commonDeleteRecursively;
            x9.i iVar = new x9.i();
            Path path = this.$fileOrDirectory;
            this.label = 1;
            if (FileSystem.collectRecursively(fVar, fileSystem, iVar, path, false, true, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i.n(obj);
        }
        return k.f10214a;
    }

    @Override // ja.p
    public final Object invoke(ra.f fVar, f fVar2) {
        return ((FileSystem$commonDeleteRecursively$sequence$1) create(fVar, fVar2)).invokeSuspend(k.f10214a);
    }
}
