package org.apache.commons.io;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collection;
import java.util.Objects;
import org.apache.commons.io.filefilter.FileFilterUtils;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class DirectoryWalker<T> {
    private final int depthLimit;
    private final FileFilter filter;

    public static class CancelException extends IOException {
        private static final long serialVersionUID = 1347339620135041008L;
        private final int depth;
        private final File file;

        public CancelException(File file, int i7) {
            this("Operation Cancelled", file, i7);
        }

        public int getDepth() {
            return this.depth;
        }

        public File getFile() {
            return this.file;
        }

        public CancelException(String str, File file, int i7) {
            super(str);
            this.file = file;
            this.depth = i7;
        }
    }

    public DirectoryWalker() {
        this(null, -1);
    }

    public final void checkIfCancelled(File file, int i7, Collection<T> collection) throws CancelException {
        if (handleIsCancelled(file, i7, collection)) {
            throw new CancelException(file, i7);
        }
    }

    public File[] filterDirectoryContents(File file, int i7, File... fileArr) {
        return fileArr;
    }

    public void handleCancelled(File file, Collection<T> collection, CancelException cancelException) throws CancelException {
        throw cancelException;
    }

    public boolean handleDirectory(File file, int i7, Collection<T> collection) {
        return true;
    }

    public void handleDirectoryEnd(File file, int i7, Collection<T> collection) {
    }

    public void handleDirectoryStart(File file, int i7, Collection<T> collection) {
    }

    public void handleEnd(Collection<T> collection) {
    }

    public void handleFile(File file, int i7, Collection<T> collection) {
    }

    public boolean handleIsCancelled(File file, int i7, Collection<T> collection) {
        return false;
    }

    public void handleRestricted(File file, int i7, Collection<T> collection) {
    }

    public void handleStart(File file, Collection<T> collection) {
    }

    public final void walk(File file, Collection<T> collection) throws CancelException {
        Objects.requireNonNull(file, "startDirectory");
        try {
            handleStart(file, collection);
            walk(file, 0, collection);
            handleEnd(collection);
        } catch (CancelException e10) {
            handleCancelled(file, collection, e10);
        }
    }

    public DirectoryWalker(FileFilter fileFilter, int i7) {
        this.filter = fileFilter;
        this.depthLimit = i7;
    }

    public DirectoryWalker(IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2, int i7) {
        if (iOFileFilter == null && iOFileFilter2 == null) {
            this.filter = null;
        } else {
            this.filter = FileFilterUtils.makeDirectoryOnly(iOFileFilter == null ? TrueFileFilter.TRUE : iOFileFilter).or(FileFilterUtils.makeFileOnly(iOFileFilter2 == null ? TrueFileFilter.TRUE : iOFileFilter2));
        }
        this.depthLimit = i7;
    }

    private void walk(File file, int i7, Collection<T> collection) throws CancelException {
        checkIfCancelled(file, i7, collection);
        if (handleDirectory(file, i7, collection)) {
            handleDirectoryStart(file, i7, collection);
            int i10 = i7 + 1;
            int i11 = this.depthLimit;
            if (i11 < 0 || i10 <= i11) {
                checkIfCancelled(file, i7, collection);
                FileFilter fileFilter = this.filter;
                File[] fileArrFilterDirectoryContents = filterDirectoryContents(file, i7, fileFilter == null ? file.listFiles() : file.listFiles(fileFilter));
                if (fileArrFilterDirectoryContents == null) {
                    handleRestricted(file, i10, collection);
                } else {
                    for (File file2 : fileArrFilterDirectoryContents) {
                        if (file2.isDirectory()) {
                            walk(file2, i10, collection);
                        } else {
                            checkIfCancelled(file2, i10, collection);
                            handleFile(file2, i10, collection);
                            checkIfCancelled(file2, i10, collection);
                        }
                    }
                }
            }
            handleDirectoryEnd(file, i7, collection);
        }
        checkIfCancelled(file, i7, collection);
    }
}
