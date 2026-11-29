package org.apache.commons.io.monitor;

import java.io.File;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileEntry f12340b;

    public /* synthetic */ c(FileEntry fileEntry, int i9) {
        this.f12339a = i9;
        this.f12340b = fileEntry;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i9 = this.f12339a;
        androidx.view.e.y(obj);
        switch (i9) {
            case 0:
                if (!this.f12340b.isDirectory()) {
                    throw null;
                }
                throw null;
            case 1:
                FileEntry fileEntry = this.f12340b;
                if (fileEntry.isDirectory()) {
                    fileEntry.getFile();
                    throw null;
                }
                fileEntry.getFile();
                throw null;
            default:
                FileEntry fileEntry2 = this.f12340b;
                if (fileEntry2.isDirectory()) {
                    fileEntry2.getFile();
                    throw null;
                }
                fileEntry2.getFile();
                throw null;
        }
    }

    public /* synthetic */ c(FileEntry fileEntry, File file) {
        this.f12339a = 0;
        this.f12340b = fileEntry;
    }
}
