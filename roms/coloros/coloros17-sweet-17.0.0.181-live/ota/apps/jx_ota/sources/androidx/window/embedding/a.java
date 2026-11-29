package androidx.window.embedding;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.appcompat.widget.c0;
import androidx.window.extensions.core.util.function.Consumer;
import com.heytap.mcssdk.mode.CommandMessage;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.stream.Stream;
import kotlin.jvm.internal.j;
import org.apache.commons.io.filefilter.AgeFileFilter;
import org.apache.commons.io.filefilter.EmptyFileFilter;
import org.apache.commons.io.filefilter.HiddenFileFilter;
import org.apache.commons.io.filefilter.SizeFileFilter;
import tg.e;
import v3.f;
import v3.g;
import v3.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer, e, w3.a, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2512b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i9, Object obj, Object obj2) {
        this.f2511a = i9;
        this.f2512b = obj;
        this.c = obj2;
    }

    @Override // androidx.window.extensions.core.util.function.Consumer
    public void accept(Object obj) {
        List splitInfoList = (List) obj;
        EmbeddingCompat.Companion companion = EmbeddingCompat.d;
        ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl = (ExtensionEmbeddingBackend.EmbeddingCallbackImpl) this.f2512b;
        EmbeddingCompat this$0 = (EmbeddingCompat) this.c;
        j.g(this$0, "this$0");
        j.f(splitInfoList, "splitInfoList");
        embeddingCallbackImpl.a(this$0.f2480b.b(splitInfoList));
    }

    @Override // v3.f
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        h hVar = (h) this.f2512b;
        hVar.getClass();
        ArrayList arrayList = new ArrayList();
        q3.b bVar = (q3.b) this.c;
        Long lB = h.b(sQLiteDatabase, bVar);
        if (lB != null) {
            Cursor cursorQuery = sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", CommandMessage.CODE, "inline"}, "context_id = ?", new String[]{lB.toString()}, null, null, null, String.valueOf(hVar.d.f13347b));
            try {
                new com.google.android.material.appbar.a(hVar, 3, arrayList, bVar).apply(cursorQuery);
                cursorQuery.close();
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            sb2.append(((v3.b) arrayList.get(i9)).f13349a);
            if (i9 < arrayList.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        Cursor cursorQuery2 = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null);
        try {
            Cursor cursor = cursorQuery2;
            while (cursor.moveToNext()) {
                long j2 = cursor.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j2));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j2), hashSet);
                }
                hashSet.add(new g(cursor.getString(1), cursor.getString(2)));
            }
            cursorQuery2.close();
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                v3.b bVar2 = (v3.b) listIterator.next();
                if (map.containsKey(Long.valueOf(bVar2.f13349a))) {
                    c0 c0VarC = bVar2.c.c();
                    long j3 = bVar2.f13349a;
                    for (g gVar : (Set) map.get(Long.valueOf(j3))) {
                        c0VarC.a(gVar.f13354a, gVar.f13355b);
                    }
                    listIterator.set(new v3.b(j3, bVar2.f13350b, c0VarC.f()));
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            cursorQuery2.close();
            throw th2;
        }
    }

    @Override // w3.a
    public Object execute() {
        h hVar = (h) ((u3.g) this.f2512b).c;
        hVar.getClass();
        Iterable iterable = (Iterable) this.c;
        if (!iterable.iterator().hasNext()) {
            return null;
        }
        hVar.a().compileStatement("DELETE FROM events WHERE _id in " + h.e(iterable)).execute();
        return null;
    }

    @Override // tg.e
    public Object get() throws IOException {
        boolean z10 = true;
        Object obj = this.c;
        Object obj2 = this.f2512b;
        switch (this.f2511a) {
            case 1:
                AgeFileFilter ageFileFilter = (AgeFileFilter) obj2;
                return ageFileFilter.toFileVisitResult(ageFileFilter.acceptOlder != qg.f.b((Path) obj, ageFileFilter.cutoffInstant, new LinkOption[0]));
            case 2:
                sg.e eVar = EmptyFileFilter.EMPTY;
                EmptyFileFilter emptyFileFilter = (EmptyFileFilter) obj2;
                emptyFileFilter.getClass();
                Path path = (Path) obj;
                if (!Files.isDirectory(path, new LinkOption[0])) {
                    return emptyFileFilter.toFileVisitResult(Files.size(path) == 0);
                }
                Stream<Path> list = Files.list(path);
                try {
                    FileVisitResult fileVisitResult = emptyFileFilter.toFileVisitResult(true ^ list.findFirst().isPresent());
                    list.close();
                    return fileVisitResult;
                } catch (Throwable th) {
                    if (list != null) {
                        try {
                            list.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        break;
                    }
                    throw th;
                }
            case 3:
                sg.e eVar2 = HiddenFileFilter.HIDDEN;
                HiddenFileFilter hiddenFileFilter = (HiddenFileFilter) obj2;
                Path path2 = (Path) obj;
                if (path2 != null) {
                    hiddenFileFilter.getClass();
                    if (!Files.isHidden(path2)) {
                        z10 = false;
                    }
                }
                return hiddenFileFilter.toFileVisitResult(z10);
            default:
                SizeFileFilter sizeFileFilter = (SizeFileFilter) obj2;
                sizeFileFilter.getClass();
                return sizeFileFilter.toFileVisitResult(sizeFileFilter.a(Files.size((Path) obj)));
        }
    }
}
