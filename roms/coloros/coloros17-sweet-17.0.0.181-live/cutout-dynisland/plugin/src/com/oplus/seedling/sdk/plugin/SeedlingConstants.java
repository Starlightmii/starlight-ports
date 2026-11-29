package com.oplus.seedling.sdk.plugin;

import android.content.Context;
import com.heytap.log.a;
import com.oplus.pantanal.plugin.Constants;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class SeedlingConstants {
    public static final SeedlingConstants INSTANCE = new SeedlingConstants();

    public static final class PluginClassField {
        public static final PluginClassField INSTANCE = new PluginClassField();
        public static final String PACKAGE_PATH_SEEDLING_MANAGER = "com.oplus.seedling.framework.manager.SeedlingManager";
        public static final String PACKAGE_PATH_SEEDLING_SDK = "com.oplus.seedling.framework.manager.SeedlingSdkInternal";

        private PluginClassField() {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class PluginFilePath {
        public static final String FILE_PLUGIN = "SeedlingSdk.apk";
        public static final String FILE_SO = "libuleflutter.so";
        public static final String FOLDER_SDK = "seedlingsdk_plugin";
        private static final String FOLDER_SDK_CACHE = "seedlingsdk_plugin_cache";
        public static final String FOLDER_SDK_LITE = "lite";
        public static final String FOLDER_SDK_STANDARD = "standard";
        private static final String FOLDER_SO = "lib_so";
        public static final PluginFilePath INSTANCE = new PluginFilePath();
        private static final String PATH_REMOTE_CONFIG;
        private static final String PATH_REMOTE_SDK_LITE;
        private static final String PATH_REMOTE_SDK_STANDARD;
        private static final String PATH_REMOTE_SO_FOLDER_LITE;
        private static final String PATH_REMOTE_SO_FOLDER_STANDARD;
        private static final String PATH_REMOTE_SO_STANDARD;

        static {
            String str = File.separator;
            PATH_REMOTE_CONFIG = a.C(FOLDER_SDK, str, Constants.PluginFilePath.FILE_CONFIG);
            PATH_REMOTE_SDK_LITE = FOLDER_SDK + str + FOLDER_SDK_LITE + str + FILE_PLUGIN;
            PATH_REMOTE_SDK_STANDARD = FOLDER_SDK + str + FOLDER_SDK_STANDARD + str + FILE_PLUGIN;
            PATH_REMOTE_SO_STANDARD = a.j(AbstractC0517rj.m(FOLDER_SDK, str, FOLDER_SDK_STANDARD, str, FOLDER_SO), str, FILE_SO);
            PATH_REMOTE_SO_FOLDER_LITE = FOLDER_SDK + str + FOLDER_SDK_LITE + str + FOLDER_SO;
            PATH_REMOTE_SO_FOLDER_STANDARD = FOLDER_SDK + str + FOLDER_SDK_STANDARD + str + FOLDER_SO;
        }

        private PluginFilePath() {
        }

        @JvmStatic
        public static final String getPathFolderSdk(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return a.f(a.f(context.getFilesDir().getAbsolutePath(), File.separator), FOLDER_SDK);
        }

        @JvmStatic
        public static final String getPathFolderSdkCache(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return a.f(a.f(context.getFilesDir().getAbsolutePath(), File.separator), FOLDER_SDK_CACHE);
        }

        @JvmStatic
        public static final String getPathFolderSo(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return a.g(getPathFolderSdk(context), File.separator, FOLDER_SO);
        }

        @JvmStatic
        public static final String getPathFolderSoCache(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String absolutePath = context.getFilesDir().getAbsolutePath();
            String str = File.separator;
            return a.f(absolutePath, str) + FOLDER_SDK_CACHE + str + FOLDER_SO;
        }

        @JvmStatic
        public static final String getPathLocalConfig(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return a.g(getPathFolderSdk(context), File.separator, Constants.PluginFilePath.FILE_CONFIG);
        }

        @JvmStatic
        public static final String getPathPlugin(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return a.g(getPathFolderSdk(context), File.separator, FILE_PLUGIN);
        }

        public final String getPATH_REMOTE_CONFIG() {
            return PATH_REMOTE_CONFIG;
        }

        public final String getPATH_REMOTE_SDK_LITE() {
            return PATH_REMOTE_SDK_LITE;
        }

        public final String getPATH_REMOTE_SDK_STANDARD() {
            return PATH_REMOTE_SDK_STANDARD;
        }

        public final String getPATH_REMOTE_SO_FOLDER_LITE() {
            return PATH_REMOTE_SO_FOLDER_LITE;
        }

        public final String getPATH_REMOTE_SO_FOLDER_STANDARD() {
            return PATH_REMOTE_SO_FOLDER_STANDARD;
        }

        public final String getPATH_REMOTE_SO_STANDARD() {
            return PATH_REMOTE_SO_STANDARD;
        }
    }

    private SeedlingConstants() {
    }
}
