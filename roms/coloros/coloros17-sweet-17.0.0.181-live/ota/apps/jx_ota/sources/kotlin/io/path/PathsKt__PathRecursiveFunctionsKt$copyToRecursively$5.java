package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/io/path/d;", "Lkotlin/n;", "invoke", "(Lkotlin/io/path/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5 extends Lambda implements sf.b {
    final /* synthetic */ sf.d $copyAction;
    final /* synthetic */ Path $normalizedTarget;
    final /* synthetic */ sf.d $onError;
    final /* synthetic */ ArrayList<Path> $stack;
    final /* synthetic */ Path $target;
    final /* synthetic */ Path $this_copyToRecursively;

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements sf.c {
        final /* synthetic */ sf.d $copyAction;
        final /* synthetic */ Path $normalizedTarget;
        final /* synthetic */ sf.d $onError;
        final /* synthetic */ ArrayList<Path> $stack;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ArrayList<Path> arrayList, sf.d dVar, Path path, Path path2, Path path3, sf.d dVar2) {
            super(2, kotlin.jvm.internal.i.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
            this.$stack = arrayList;
            this.$copyAction = dVar;
            this.$this_copyToRecursively = path;
            this.$target = path2;
            this.$normalizedTarget = path3;
            this.$onError = dVar2;
        }

        @Override // sf.c
        public final FileVisitResult invoke(Path p1, BasicFileAttributes p6) {
            j.g(p1, "p0");
            j.g(p6, "p1");
            return a.a.a(this.$stack, this.$copyAction, this.$this_copyToRecursively, this.$target, this.$normalizedTarget, this.$onError, p1);
        }
    }

    /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements sf.c {
        final /* synthetic */ Path $normalizedTarget;
        final /* synthetic */ sf.d $onError;
        final /* synthetic */ Path $target;
        final /* synthetic */ Path $this_copyToRecursively;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(sf.d dVar, Path path, Path path2, Path path3) {
            super(2, kotlin.jvm.internal.i.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
            this.$onError = dVar;
            this.$this_copyToRecursively = path;
            this.$target = path2;
            this.$normalizedTarget = path3;
        }

        @Override // sf.c
        public final FileVisitResult invoke(Path p1, Exception p6) {
            j.g(p1, "p0");
            j.g(p6, "p1");
            return a.a.m(this.$onError, this.$this_copyToRecursively, this.$target, this.$normalizedTarget, p1, p6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5(ArrayList<Path> arrayList, sf.d dVar, Path path, Path path2, Path path3, sf.d dVar2) {
        super(1);
        this.$stack = arrayList;
        this.$copyAction = dVar;
        this.$this_copyToRecursively = path;
        this.$target = path2;
        this.$normalizedTarget = path3;
        this.$onError = dVar2;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        androidx.view.e.y(obj);
        invoke((d) null);
        return n.f10928a;
    }

    public final void invoke(d visitFileTree) {
        j.g(visitFileTree, "$this$visitFileTree");
        final ArrayList<Path> arrayList = this.$stack;
        final sf.d dVar = this.$copyAction;
        final Path path = this.$this_copyToRecursively;
        final Path path2 = this.$target;
        final Path path3 = this.$normalizedTarget;
        final sf.d dVar2 = this.$onError;
        new sf.c() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // sf.c
            public final FileVisitResult invoke(Path directory, BasicFileAttributes attributes) {
                j.g(directory, "directory");
                j.g(attributes, "attributes");
                FileVisitResult fileVisitResultA = a.a.a(arrayList, dVar, path, path2, path3, dVar2, directory);
                ArrayList<Path> arrayList2 = arrayList;
                if (fileVisitResultA == FileVisitResult.CONTINUE) {
                    arrayList2.add(directory);
                }
                return fileVisitResultA;
            }
        };
        visitFileTree.c();
        new AnonymousClass2(this.$stack, this.$copyAction, this.$this_copyToRecursively, this.$target, this.$normalizedTarget, this.$onError);
        visitFileTree.d();
        new AnonymousClass3(this.$onError, this.$this_copyToRecursively, this.$target, this.$normalizedTarget);
        visitFileTree.a();
        final ArrayList<Path> arrayList2 = this.$stack;
        final sf.d dVar3 = this.$onError;
        final Path path4 = this.$this_copyToRecursively;
        final Path path5 = this.$target;
        final Path path6 = this.$normalizedTarget;
        new sf.c() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // sf.c
            public final FileVisitResult invoke(Path directory, IOException iOException) {
                j.g(directory, "directory");
                ArrayList<Path> arrayList3 = arrayList2;
                j.g(arrayList3, "<this>");
                if (arrayList3.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                arrayList3.remove(o.r0(arrayList3));
                return iOException == null ? FileVisitResult.CONTINUE : a.a.m(dVar3, path4, path5, path6, directory, iOException);
            }
        };
        visitFileTree.b();
    }
}
