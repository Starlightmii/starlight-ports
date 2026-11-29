package org.apache.commons.compress.archivers.dump;

/* JADX INFO: loaded from: classes.dex */
final class Dirent {
    private final int ino;
    private final String name;
    private final int parentIno;
    private final int type;

    public Dirent(int i7, int i10, int i11, String str) {
        this.ino = i7;
        this.parentIno = i10;
        this.type = i11;
        this.name = str;
    }

    public int getIno() {
        return this.ino;
    }

    public String getName() {
        return this.name;
    }

    public int getParentIno() {
        return this.parentIno;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        return String.format("[%d]: %s", Integer.valueOf(this.ino), this.name);
    }
}
