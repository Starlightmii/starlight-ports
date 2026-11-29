package com.oplus.systemui.plugins.r8;

import android.database.Cursor;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Xk extends Eg {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Xk(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // com.oplus.systemui.plugins.r8.Eg
    public final void a(C0509rb database) {
        int i = this.c;
        Intrinsics.checkNotNullParameter(database, "database");
        switch (i) {
            case 0:
                Ze.e("SeedlingDatabase", "Database migrate from 1 to 2");
                try {
                    database.g("ALTER TABLE `UpkEntity` ADD COLUMN `host_package_name` TEXT");
                    database.g("ALTER TABLE `UpkEntity` ADD COLUMN `host_component_name` TEXT");
                    Cursor cursor = database.z("SELECT _id,service_id,files_directory_path FROM UpkEntity");
                    try {
                        int columnIndex = cursor.getColumnIndex("_id");
                        int columnIndex2 = cursor.getColumnIndex("files_directory_path");
                        while (cursor.moveToNext()) {
                            Intrinsics.checkNotNullExpressionValue(cursor, "cursor");
                            Integer numValueOf = cursor.isNull(columnIndex) ? null : Integer.valueOf(cursor.getInt(columnIndex));
                            String string = cursor.isNull(columnIndex2) ? null : cursor.getString(columnIndex2);
                            if (numValueOf == null) {
                                Ze.g("SeedlingDatabase", "id is null, abandon this record, continue");
                            } else {
                                Pair pairA = Yk.a(SeedlingDatabase.Companion, string);
                                database.a("UPDATE `UpkEntity` SET `host_package_name` = ?, `host_component_name` = ?  WHERE `_id` = ? ", new Object[]{pairA == null ? null : (String) pairA.c(), pairA == null ? null : (String) pairA.d(), numValueOf});
                            }
                        }
                        Unit unit = Unit.a;
                        cursor.close();
                        Ze.e("SeedlingDatabase", "Database migrate from 1 to 2 success");
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0423o8.g(cursor, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Ze.c("SeedlingDatabase", Intrinsics.stringPlus("Database migrate from 1 to 2 error info:", th3.getMessage()));
                    return;
                }
            case 1:
                Ze.f("SeedlingDatabase", "Database migrate from 2 to 3");
                try {
                    database.g("ALTER TABLE `UpkEntity` ADD COLUMN `use_template` INTEGER NOT NULL DEFAULT -1");
                    Cursor cursor2 = database.z("SELECT _id,files_directory_path FROM UpkEntity");
                    try {
                        int columnIndex3 = cursor2.getColumnIndex("_id");
                        int columnIndex4 = cursor2.getColumnIndex("files_directory_path");
                        while (cursor2.moveToNext()) {
                            Intrinsics.checkNotNullExpressionValue(cursor2, "cursor");
                            Integer numValueOf2 = cursor2.isNull(columnIndex3) ? null : Integer.valueOf(cursor2.getInt(columnIndex3));
                            String string2 = cursor2.isNull(columnIndex4) ? null : cursor2.getString(columnIndex4);
                            Ze.a("SeedlingDatabase", "id:" + numValueOf2 + ", upkFilesPath:" + ((Object) string2));
                            if (numValueOf2 == null) {
                                Ze.g("SeedlingDatabase", "id is null, abandon this record, continue");
                            } else {
                                int iB = Yk.b(SeedlingDatabase.Companion, string2);
                                Ze.a("SeedlingDatabase", Intrinsics.stringPlus("useTemplate: ", Integer.valueOf(iB)));
                                database.a("UPDATE `UpkEntity` SET `use_template` = ?  WHERE `_id` = ? ", new Object[]{Integer.valueOf(iB), numValueOf2});
                            }
                        }
                        Unit unit2 = Unit.a;
                        cursor2.close();
                        Ze.e("SeedlingDatabase", "Database migrate from 2 to 3 success");
                        return;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC0423o8.g(cursor2, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    Ze.c("SeedlingDatabase", Intrinsics.stringPlus("Database migrate from 2 to 3 error info :", th6.getMessage()));
                    return;
                }
            default:
                Ze.a("SeedlingDatabase", "Database migrate from 3 to 4");
                try {
                    database.g("ALTER TABLE `UpkEntity` ADD COLUMN `need_delete` INTEGER NOT NULL DEFAULT -1");
                    Ze.a("SeedlingDatabase", "Database migrate from 3 to 4 success");
                    return;
                } catch (Throwable th7) {
                    Ze.c("SeedlingDatabase", Intrinsics.stringPlus("Database migrate from 3 to 4 error info:", th7.getMessage()));
                    return;
                }
        }
    }
}
