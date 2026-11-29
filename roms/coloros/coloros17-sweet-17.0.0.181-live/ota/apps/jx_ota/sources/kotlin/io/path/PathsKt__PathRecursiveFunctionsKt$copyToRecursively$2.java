package kotlin.io.path;

import com.oplus.ota.shelf.s;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/io/path/a;", "Ljava/nio/file/Path;", "src", "dst", "Lkotlin/io/path/CopyActionResult;", "invoke", "(Lkotlin/io/path/a;Ljava/nio/file/Path;Ljava/nio/file/Path;)Lkotlin/io/path/CopyActionResult;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2 extends Lambda implements sf.d {
    final /* synthetic */ boolean $followLinks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2(boolean z10) {
        super(3);
        this.$followLinks = z10;
    }

    @Override // sf.d
    public final CopyActionResult invoke(a copyToRecursively, Path src, Path dst) throws IllegalAccessException, FileSystemException, InvocationTargetException {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        j.g(copyToRecursively, "$this$copyToRecursively");
        j.g(src, "src");
        j.g(dst, "dst");
        LinkOption[] linkOptionArr = e.f10910a;
        LinkOption[] linkOptionArr2 = this.$followLinks ? e.f10911b : e.f10910a;
        boolean z10 = true;
        boolean zIsDirectory = Files.isDirectory(dst, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] linkOptionArr3 = (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length);
        if (!Files.isDirectory(src, (LinkOption[]) Arrays.copyOf(linkOptionArr3, linkOptionArr3.length)) || !zIsDirectory) {
            if (zIsDirectory) {
                c2.f fVar = new c2.f();
                Path parent = dst.getParent();
                if (parent != null) {
                    try {
                        directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
                    } catch (Throwable unused) {
                        directoryStreamNewDirectoryStream = null;
                    }
                    if (directoryStreamNewDirectoryStream != null) {
                        try {
                            if (directoryStreamNewDirectoryStream instanceof SecureDirectoryStream) {
                                fVar.d = parent;
                                Path fileName = dst.getFileName();
                                j.f(fileName, "getFileName(...)");
                                a.a.A((SecureDirectoryStream) directoryStreamNewDirectoryStream, fileName, null, fVar);
                                z10 = false;
                            }
                            kotlin.io.b.a(directoryStreamNewDirectoryStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                kotlin.io.b.a(directoryStreamNewDirectoryStream, th);
                                throw th2;
                            }
                        }
                    }
                }
                if (z10) {
                    a.a.D(dst, null, fVar);
                }
                ArrayList arrayList = fVar.c;
                if (!arrayList.isEmpty()) {
                    FileSystemException fileSystemException = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        hg.c.a(fileSystemException, (Exception) it.next());
                    }
                    throw fileSystemException;
                }
            }
            s sVar = new s(2);
            sVar.h(linkOptionArr2);
            sVar.g(StandardCopyOption.REPLACE_EXISTING);
            ArrayList arrayList2 = (ArrayList) sVar.f8189a;
            CopyOption[] copyOptionArr = (CopyOption[]) arrayList2.toArray(new CopyOption[arrayList2.size()]);
            j.f(Files.copy(src, dst, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return CopyActionResult.CONTINUE;
    }
}
