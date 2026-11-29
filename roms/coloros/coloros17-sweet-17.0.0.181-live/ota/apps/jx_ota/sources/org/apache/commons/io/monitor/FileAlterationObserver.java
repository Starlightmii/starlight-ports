package org.apache.commons.io.monitor;

import com.oplus.account.netrequest.intercepter.g;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Stream;
import org.apache.commons.io.IOCase;
import org.apache.commons.io.comparator.NameFileComparator;
import org.apache.commons.io.filefilter.TrueFileFilter;

/* JADX INFO: loaded from: classes2.dex */
public class FileAlterationObserver implements Serializable {
    private static final long serialVersionUID = 1185122225658782848L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient CopyOnWriteArrayList f12335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient FileFilter f12336b;
    private final Comparator<File> comparator;
    private final FileEntry rootEntry;

    public FileAlterationObserver(e eVar, d dVar) {
        eVar.getClass();
        pg.a aVar = eVar.f12570i;
        if (aVar == null) {
            throw new IllegalStateException("origin == null");
        }
        String simpleName = pg.a.class.getSimpleName();
        InputStream inputStream = aVar.f12569i;
        throw new UnsupportedOperationException(String.format("%s#getFile() for %s origin %s", simpleName, inputStream.getClass().getSimpleName(), inputStream));
    }

    public static e builder() {
        return new e();
    }

    public final void a(FileEntry fileEntry, FileEntry[] fileEntryArr, File[] fileArr) {
        FileEntry[] fileEntryArr2 = fileArr.length > 0 ? new FileEntry[fileArr.length] : FileEntry.EMPTY_FILE_ENTRY_ARRAY;
        int i9 = 0;
        for (FileEntry fileEntry2 : fileEntryArr) {
            while (i9 < fileArr.length && this.comparator.compare(fileEntry2.getFile(), fileArr[i9]) > 0) {
                File file = fileArr[i9];
                FileEntry fileEntryNewChildInstance = fileEntry.newChildInstance(file);
                fileEntryNewChildInstance.refresh(file);
                fileEntryNewChildInstance.setChildren((FileEntry[]) Stream.of((Object[]) c(file)).map(new org.apache.commons.io.comparator.c(this, fileEntryNewChildInstance, 1)).toArray(new org.apache.commons.io.comparator.b(1)));
                fileEntryArr2[i9] = fileEntryNewChildInstance;
                b(fileEntryNewChildInstance);
                i9++;
            }
            int length = fileArr.length;
            CopyOnWriteArrayList copyOnWriteArrayList = this.f12335a;
            if (i9 >= length || this.comparator.compare(fileEntry2.getFile(), fileArr[i9]) != 0) {
                a(fileEntry2, fileEntry2.getChildren(), og.c.f12057a);
                copyOnWriteArrayList.forEach(new c(fileEntry2, 2));
            } else {
                File file2 = fileArr[i9];
                if (fileEntry2.refresh(file2)) {
                    copyOnWriteArrayList.forEach(new c(fileEntry2, file2));
                }
                a(fileEntry2, fileEntry2.getChildren(), c(fileArr[i9]));
                fileEntryArr2[i9] = fileEntry2;
                i9++;
            }
        }
        while (i9 < fileArr.length) {
            File file3 = fileArr[i9];
            FileEntry fileEntryNewChildInstance2 = fileEntry.newChildInstance(file3);
            fileEntryNewChildInstance2.refresh(file3);
            fileEntryNewChildInstance2.setChildren((FileEntry[]) Stream.of((Object[]) c(file3)).map(new org.apache.commons.io.comparator.c(this, fileEntryNewChildInstance2, 1)).toArray(new org.apache.commons.io.comparator.b(1)));
            fileEntryArr2[i9] = fileEntryNewChildInstance2;
            b(fileEntryNewChildInstance2);
            i9++;
        }
        fileEntry.setChildren(fileEntryArr2);
    }

    public void addListener(a aVar) {
        if (aVar != null) {
            this.f12335a.add(aVar);
        }
    }

    public final void b(FileEntry fileEntry) {
        this.f12335a.forEach(new c(fileEntry, 1));
        Stream.of((Object[]) fileEntry.getChildren()).forEach(new b(this, 2));
    }

    public final File[] c(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles(this.f12336b)) != null) {
            if (fileArrListFiles.length <= 1) {
                return fileArrListFiles;
            }
            Arrays.sort(fileArrListFiles, this.comparator);
            return fileArrListFiles;
        }
        return og.c.f12057a;
    }

    public void checkAndNotify() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f12335a;
        copyOnWriteArrayList.forEach(new b(this, 0));
        File file = this.rootEntry.getFile();
        if (file.exists()) {
            FileEntry fileEntry = this.rootEntry;
            a(fileEntry, fileEntry.getChildren(), c(file));
        } else if (this.rootEntry.isExists()) {
            FileEntry fileEntry2 = this.rootEntry;
            a(fileEntry2, fileEntry2.getChildren(), og.c.f12057a);
        }
        copyOnWriteArrayList.forEach(new b(this, 1));
    }

    public void destroy() throws Exception {
    }

    public Comparator<File> getComparator() {
        return this.comparator;
    }

    public File getDirectory() {
        return this.rootEntry.getFile();
    }

    public FileFilter getFileFilter() {
        return this.f12336b;
    }

    public Iterable<a> getListeners() {
        return new ArrayList(this.f12335a);
    }

    public void initialize() throws Exception {
        FileEntry fileEntry = this.rootEntry;
        fileEntry.refresh(fileEntry.getFile());
        FileEntry fileEntry2 = this.rootEntry;
        fileEntry2.setChildren((FileEntry[]) Stream.of((Object[]) c(fileEntry2.getFile())).map(new org.apache.commons.io.comparator.c(this, this.rootEntry, 1)).toArray(new org.apache.commons.io.comparator.b(1)));
    }

    public void removeListener(a aVar) {
        if (aVar != null) {
            this.f12335a.removeIf(new g(8));
        }
    }

    public String toString() {
        return getClass().getSimpleName() + "[file='" + getDirectory().getPath() + "', " + this.f12336b.toString() + ", listeners=" + this.f12335a.size() + "]";
    }

    public FileAlterationObserver(FileEntry fileEntry, FileFilter fileFilter, IOCase iOCase) {
        Comparator<File> comparator;
        int i9 = d.f12341a[IOCase.value(iOCase, IOCase.SYSTEM).ordinal()];
        if (i9 == 1) {
            comparator = NameFileComparator.NAME_SYSTEM_COMPARATOR;
        } else if (i9 != 2) {
            comparator = NameFileComparator.NAME_COMPARATOR;
        } else {
            comparator = NameFileComparator.NAME_INSENSITIVE_COMPARATOR;
        }
        this.f12335a = new CopyOnWriteArrayList();
        Objects.requireNonNull(fileEntry, "rootEntry");
        Objects.requireNonNull(fileEntry.getFile(), "rootEntry.getFile()");
        this.rootEntry = fileEntry;
        this.f12336b = fileFilter == null ? TrueFileFilter.INSTANCE : fileFilter;
        Objects.requireNonNull(comparator, "comparator");
        this.comparator = comparator;
    }

    @Deprecated
    public FileAlterationObserver(File file) {
        this(file, (FileFilter) null);
    }

    @Deprecated
    public FileAlterationObserver(File file, FileFilter fileFilter) {
        this(file, fileFilter, (IOCase) null);
    }

    @Deprecated
    public FileAlterationObserver(File file, FileFilter fileFilter, IOCase iOCase) {
        this(new FileEntry(file), fileFilter, iOCase);
    }

    @Deprecated
    public FileAlterationObserver(String str) {
        this(new File(str));
    }

    @Deprecated
    public FileAlterationObserver(String str, FileFilter fileFilter) {
        this(new File(str), fileFilter);
    }

    @Deprecated
    public FileAlterationObserver(String str, FileFilter fileFilter, IOCase iOCase) {
        this(new File(str), fileFilter, iOCase);
    }
}
