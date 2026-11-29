package kotlin.io;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ljava/io/File;", "f", "Ljava/io/IOException;", "e", "Lkotlin/n;", "invoke", "(Ljava/io/File;Ljava/io/IOException;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class FilesKt__UtilsKt$copyRecursively$2 extends Lambda implements sf.c {
    final /* synthetic */ sf.c $onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilesKt__UtilsKt$copyRecursively$2(sf.c cVar) {
        super(2);
        this.$onError = cVar;
    }

    @Override // sf.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws TerminateException {
        invoke((File) obj, (IOException) obj2);
        return n.f10928a;
    }

    public final void invoke(File f3, IOException e3) throws TerminateException {
        j.g(f3, "f");
        j.g(e3, "e");
        if (this.$onError.invoke(f3, e3) == OnErrorAction.TERMINATE) {
            throw new TerminateException(f3);
        }
    }
}
