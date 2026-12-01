package com.starlight.camera.debug;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.graphics.ImageFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Size;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class CameraDiagnostics {
    private static final String TAG = "StarlightCam";
    private static final String ACTION = "com.starlight.camera.DEBUG";
    private static final String FILE_NAME = "starlight-camera.log";
    private static final Object LOCK = new Object();
    private static final int MAX_LOG_BYTES = 4 * 1024 * 1024;
    private static final int MAX_READ_CHARS = 500000;
    private static final int COLOR_BG = 0xFF1B1B1B;
    private static final int COLOR_PANEL = 0xFF2A2A2A;
    private static final int COLOR_TEXT = 0xFFEDEDED;
    private static final int COLOR_MUTED = 0xFFB8B8B8;
    private static final int COLOR_ACCENT = 0xFF82D8FF;
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final Runnable HEARTBEAT = new Runnable() {
        @Override
        public void run() {
            log("heartbeat", "alive");
            MAIN.postDelayed(this, 60000L);
        }
    };

    private static Context sContext;
    private static File sLogFile;
    private static File sLogDir;
    private static boolean sInitialized;

    private CameraDiagnostics() {
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        synchronized (LOCK) {
            if (sInitialized) {
                return;
            }
            sContext = context.getApplicationContext();
            File dir = sContext.getExternalFilesDir("logs");
            if (dir == null) {
                dir = new File(sContext.getFilesDir(), "logs");
            }
            if (!dir.exists()) {
                dir.mkdirs();
            }
            sLogDir = dir;
            sLogFile = new File(dir, FILE_NAME);
            sInitialized = true;
            Thread.UncaughtExceptionHandler previous =
                    Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(
                    new CrashHandler(previous));
        }
        log("init", "Starlight Camera diagnostics initialized");
        log("init", "package=" + packageVersion(sContext)
                + " device=" + Build.MANUFACTURER + " " + Build.MODEL
                + " sdk=" + Build.VERSION.SDK_INT
                + " build=" + Build.DISPLAY);
        registerReceiver(sContext);
        log("init", "log file=" + sLogFile.getAbsolutePath());
        MAIN.removeCallbacks(HEARTBEAT);
        MAIN.postDelayed(HEARTBEAT, 60000L);
    }

    private static void registerReceiver(Context context) {
        try {
            android.content.BroadcastReceiver receiver =
                    new android.content.BroadcastReceiver() {
                        @Override
                        public void onReceive(Context c, Intent intent) {
                            if (intent == null || !ACTION.equals(intent.getAction())) {
                                return;
                            }
                            String cmd = intent.getStringExtra("cmd");
                            String msg = intent.getStringExtra("msg");
                            if ("selftest".equals(cmd)) {
                                runSelfTest(c);
                            } else if ("export".equals(cmd)) {
                                exportLogs(c);
                            } else if ("clear".equals(cmd)) {
                                clearLogs(c);
                            } else if ("copy".equals(cmd)) {
                                copyLogs(c);
                            } else if ("log".equals(cmd)) {
                                log("broadcast", msg == null ? "" : msg);
                            }
                        }
                    };
            android.content.IntentFilter filter =
                    new android.content.IntentFilter(ACTION);
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(receiver, filter,
                        Context.RECEIVER_EXPORTED);
            } else {
                context.registerReceiver(receiver, filter);
            }
        } catch (Throwable t) {
            Log.w(TAG, "receiver registration failed", t);
        }
    }

    public static void log(String message) {
        log("camera", message);
    }

    public static void log(String tag, String message) {
        if (message == null) {
            message = "";
        }
        Log.i(TAG, tag + ": " + message);
        writeLine("I", tag, message);
    }

    public static void logError(String message, Throwable throwable) {
        logError("camera", message, throwable);
    }

    public static void logError(String tag, String message, Throwable throwable) {
        Log.e(TAG, tag + ": " + message, throwable);
        StringBuilder sb = new StringBuilder();
        sb.append(message == null ? "" : message);
        if (throwable != null) {
            StringWriter sw = new StringWriter();
            throwable.printStackTrace(new PrintWriter(sw));
            sb.append('\n').append(sw.toString());
        }
        writeLine("E", tag, sb.toString());
    }

    private static void writeLine(String level, String tag, String message) {
        if (!sInitialized || sLogFile == null) {
            return;
        }
        String stamp = new SimpleDateFormat("MM-dd HH:mm:ss.SSS",
                Locale.US).format(new Date());
        String line = stamp + " " + level + "/" + tag + ": " + message + "\n";
        synchronized (LOCK) {
            try {
                if (sLogFile.length() > MAX_LOG_BYTES) {
                    File old = new File(sLogDir, FILE_NAME + ".1");
                    if (old.exists()) {
                        old.delete();
                    }
                    sLogFile.renameTo(old);
                }
                FileOutputStream fos = new FileOutputStream(sLogFile, true);
                OutputStreamWriter writer = new OutputStreamWriter(fos, "UTF-8");
                writer.write(line);
                writer.flush();
                writer.close();
            } catch (Throwable t) {
                Log.w(TAG, "file log failed", t);
            }
        }
    }

    public static String getLogs() {
        return getLogs(MAX_READ_CHARS);
    }

    public static String getLogs(int maxChars) {
        StringBuilder sb = new StringBuilder();
        sb.append("Starlight Camera diagnostics\n");
        sb.append("generated=").append(now()).append('\n');
        if (sContext != null) {
            sb.append("package=").append(packageVersion(sContext)).append('\n');
        }
        sb.append("device=").append(Build.MANUFACTURER).append(' ')
                .append(Build.MODEL).append(" sdk=")
                .append(Build.VERSION.SDK_INT).append('\n');
        if (sLogDir != null) {
            sb.append("diagnostics_dir=").append(sLogDir.getAbsolutePath())
                    .append('\n');
        }
        sb.append('\n');
        List<File> files = collectLogFiles();
        for (File file : files) {
            sb.append("===== ").append(file.getName()).append(" =====\n");
            sb.append(readTail(file, 262144));
            sb.append('\n');
        }
        if (sb.length() > maxChars) {
            return sb.substring(sb.length() - maxChars);
        }
        return sb.toString();
    }

    private static List<File> collectLogFiles() {
        List<File> files = new ArrayList<File>();
        synchronized (LOCK) {
            if (sLogFile != null && sLogFile.isFile()) {
                files.add(sLogFile);
            }
            File old = sLogDir == null ? null
                    : new File(sLogDir, FILE_NAME + ".1");
            if (old != null && old.isFile()) {
                files.add(old);
            }
            if (sContext != null) {
                File debugDir = new File(sContext.getCacheDir(), "debug_log");
                collect(debugDir, files, 0);
            }
        }
        Collections.sort(files, new Comparator<File>() {
            @Override
            public int compare(File a, File b) {
                return Long.compare(a.lastModified(), b.lastModified());
            }
        });
        return files;
    }

    private static void collect(File dir, List<File> out, int depth) {
        if (dir == null || depth > 3) {
            return;
        }
        File[] list = dir.listFiles();
        if (list == null) {
            return;
        }
        for (File file : list) {
            if (file.isDirectory()) {
                collect(file, out, depth + 1);
            } else if (file.isFile()) {
                out.add(file);
            }
        }
    }

    private static String readTail(File file, int maxBytes) {
        try {
            long length = file.length();
            long start = Math.max(0L, length - maxBytes);
            RandomAccessFile raf = new RandomAccessFile(file, "r");
            raf.seek(start);
            byte[] data = new byte[(int) (length - start)];
            raf.readFully(data);
            raf.close();
            String text = new String(data, "UTF-8");
            if (start > 0) {
                int cut = text.indexOf('\n');
                if (cut >= 0 && cut + 1 < text.length()) {
                    text = text.substring(cut + 1);
                }
            }
            return text;
        } catch (Throwable t) {
            return "read failed: " + t + "\n";
        }
    }

    public static void copyLogs(Context context) {
        try {
            String logs = getLogs();
            ClipboardManager cm = (ClipboardManager) context.getSystemService(
                    Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(ClipData.newPlainText(
                    "Starlight Camera logs", logs));
            toast(context, "Logs copied (" + logs.length() + " chars)");
        } catch (Throwable t) {
            logError("copy", "copy failed", t);
            toast(context, "Copy failed; see diagnostics log");
        }
    }

    public static void shareLogs(Context context) {
        try {
            String logs = getLogs();
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_SUBJECT, "Starlight Camera logs");
            intent.putExtra(Intent.EXTRA_TEXT, logs);
            Intent chooser = Intent.createChooser(intent, "Share camera logs");
            if (!(context instanceof android.app.Activity)) {
                chooser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            }
            context.startActivity(chooser);
        } catch (Throwable t) {
            logError("share", "share failed", t);
            toast(context, "Share failed; use Export");
        }
    }

    public static void exportLogs(Context context) {
        String name = "MiuiCamera-logs-" + new SimpleDateFormat(
                "yyyyMMdd-HHmmss", Locale.US).format(new Date()) + ".txt";
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentResolver resolver = context.getContentResolver();
                ContentValues values = new ContentValues();
                values.put(MediaStore.Downloads.DISPLAY_NAME, name);
                values.put(MediaStore.Downloads.MIME_TYPE, "text/plain");
                values.put(MediaStore.Downloads.RELATIVE_PATH,
                        Environment.DIRECTORY_DOWNLOADS + "/StarlightCamera");
                Uri uri = resolver.insert(
                        MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
                if (uri != null) {
                    OutputStream os = resolver.openOutputStream(uri);
                    os.write(getLogs().getBytes("UTF-8"));
                    os.flush();
                    os.close();
                    log("export", "exported to Downloads/StarlightCamera/"
                            + name);
                    toast(context, "Exported to Downloads/StarlightCamera/"
                            + name);
                    return;
                }
            }
        } catch (Throwable t) {
            logError("export", "MediaStore export failed", t);
        }
        try {
            File dir = context.getExternalFilesDir("exports");
            if (dir == null) {
                dir = new File(context.getFilesDir(), "exports");
            }
            dir.mkdirs();
            File out = new File(dir, name);
            FileOutputStream fos = new FileOutputStream(out);
            fos.write(getLogs().getBytes("UTF-8"));
            fos.flush();
            fos.close();
            log("export", "exported to " + out.getAbsolutePath());
            toast(context, "Exported to " + out.getAbsolutePath());
        } catch (Throwable t) {
            logError("export", "fallback export failed", t);
            toast(context, "Export failed");
        }
    }

    public static void clearLogs(Context context) {
        synchronized (LOCK) {
            try {
                if (sLogFile != null) {
                    sLogFile.delete();
                }
                File old = sLogDir == null ? null
                        : new File(sLogDir, FILE_NAME + ".1");
                if (old != null) {
                    old.delete();
                }
                if (sContext != null) {
                    File debugDir = new File(sContext.getCacheDir(),
                            "debug_log");
                    deleteChildren(debugDir);
                }
                log("clear", "diagnostics logs cleared");
                toast(context, "Camera logs cleared");
            } catch (Throwable t) {
                logError("clear", "clear failed", t);
            }
        }
    }

    private static void deleteChildren(File dir) {
        if (dir == null || !dir.exists()) {
            return;
        }
        File[] list = dir.listFiles();
        if (list == null) {
            return;
        }
        for (File file : list) {
            if (file.isDirectory()) {
                deleteChildren(file);
            } else {
                file.delete();
            }
        }
    }

    public static void runSelfTest(Context context) {
        String report = selfTest(context);
        log("selftest", report);
    }

    public static String selfTest(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELFTEST ").append(now()).append('\n');
        sb.append("credit=Starlight Ports\n");
        sb.append("package=").append(packageVersion(context)).append('\n');
        sb.append("build=").append(Build.MANUFACTURER).append(' ')
                .append(Build.MODEL).append(' ').append(Build.DEVICE)
                .append(" sdk=").append(Build.VERSION.SDK_INT).append('\n');
        sb.append("fingerprint=").append(Build.FINGERPRINT).append('\n');
        boolean cameraPermission = context.checkSelfPermission(
                android.Manifest.permission.CAMERA)
                == android.content.pm.PackageManager.PERMISSION_GRANTED;
        sb.append("camera_permission=").append(cameraPermission).append('\n');
        try {
            CameraManager cm = (CameraManager) context.getSystemService(
                    Context.CAMERA_SERVICE);
            String[] ids = cm.getCameraIdList();
            sb.append("camera_ids=").append(Arrays.toString(ids)).append('\n');
            for (String id : ids) {
                CameraCharacteristics c = cm.getCameraCharacteristics(id);
                sb.append("camera[").append(id).append("] facing=")
                        .append(c.get(CameraCharacteristics.LENS_FACING))
                        .append(" level=")
                        .append(c.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL))
                        .append(" flash=")
                        .append(c.get(CameraCharacteristics.FLASH_INFO_AVAILABLE))
                        .append('\n');
                sb.append("  pixel_array=")
                        .append(c.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE))
                        .append(" physical=")
                        .append(c.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE))
                        .append('\n');
                int[] af = c.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
                sb.append("  af_modes=").append(Arrays.toString(af)).append('\n');
                try {
                    android.hardware.camera2.params.StreamConfigurationMap map =
                            c.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                    if (map != null) {
                        Size[] sizes = map.getOutputSizes(ImageFormat.JPEG);
                        sb.append("  jpeg_sizes=").append(firstSizes(sizes, 8))
                                .append('\n');
                    }
                } catch (Throwable t) {
                    sb.append("  stream_config_error=").append(t).append('\n');
                }
            }
        } catch (Throwable t) {
            sb.append("camera_error=").append(t).append('\n');
        }
        sb.append("files_dir=").append(context.getFilesDir().getAbsolutePath())
                .append(" free=").append(formatBytes(
                        context.getFilesDir().getUsableSpace()))
                .append('\n');
        sb.append("cache_dir=").append(context.getCacheDir().getAbsolutePath())
                .append('\n');
        sb.append("external_dir=").append(context.getExternalFilesDir(null))
                .append('\n');
        appendFileState(sb, "/system/lib64/libmialgoengine.so");
        appendFileState(sb, "/vendor/lib64/libmialgoengine.so");
        appendFileState(sb, "/system/lib64/libmicampostproc_client.so");
        File debugDir = new File(context.getCacheDir(), "debug_log");
        sb.append("filelogger_dir=").append(debugDir.getAbsolutePath())
                .append(" files=").append(countFiles(debugDir)).append('\n');
        sb.append("SELFTEST END\n");
        return sb.toString();
    }

    private static String firstSizes(Size[] sizes, int max) {
        if (sizes == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        int n = Math.min(sizes.length, max);
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(sizes[i].getWidth()).append('x')
                    .append(sizes[i].getHeight());
        }
        if (sizes.length > max) {
            sb.append(",...");
        }
        return sb.toString();
    }

    private static void appendFileState(StringBuilder sb, String path) {
        File file = new File(path);
        sb.append("file[").append(path).append("] exists=")
                .append(file.exists()).append(" size=").append(file.length())
                .append('\n');
    }

    private static int countFiles(File dir) {
        if (dir == null || !dir.isDirectory()) {
            return 0;
        }
        File[] list = dir.listFiles();
        if (list == null) {
            return 0;
        }
        int n = 0;
        for (File file : list) {
            n += file.isDirectory() ? countFiles(file) : 1;
        }
        return n;
    }

    public static void showDialog(Context context) {
        if (context == null) {
            return;
        }
        try {
            final Context ctx = context;
            final Dialog dialog = new Dialog(ctx);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            final Handler handler = new Handler(Looper.getMainLooper());

            LinearLayout root = new LinearLayout(ctx);
            root.setOrientation(LinearLayout.VERTICAL);
            int pad = dp(ctx, 16);
            root.setPadding(pad, pad, pad, pad);
            root.setBackgroundColor(COLOR_BG);

            TextView title = new TextView(ctx);
            title.setText("Starlight Camera Debug");
            title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            title.setTextColor(COLOR_TEXT);
            title.setTypeface(Typeface.DEFAULT_BOLD);
            root.addView(title);

            TextView info = new TextView(ctx);
            info.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            info.setTextColor(COLOR_MUTED);
            info.setText("Starlight Ports\nBackground logs are active and "
                    + "refresh every 3s. Use Copy, Export or Share and send "
                    + "the file to the developer.\n"
                    + (sLogFile == null ? "" : sLogFile.getAbsolutePath()));
            root.addView(info);

            final TextView logsView = new TextView(ctx);
            logsView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 9);
            logsView.setTypeface(Typeface.MONOSPACE);
            logsView.setTextColor(COLOR_TEXT);
            logsView.setTextIsSelectable(true);
            logsView.setText(getLogs(150000));

            final ScrollView scroll = new ScrollView(ctx);
            scroll.setBackgroundColor(COLOR_BG);
            scroll.addView(logsView, new android.widget.FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT));
            root.addView(scroll, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(ctx, 230)));

            LinearLayout row1 = new LinearLayout(ctx);
            row1.setOrientation(LinearLayout.HORIZONTAL);
            Button selftest = debugButton(ctx, "Self-test");
            selftest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    runSelfTest(ctx);
                    logsView.setText(getLogs(150000));
                    toast(ctx, "Self-test logged");
                }
            });
            Button export = debugButton(ctx, "Export");
            export.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    exportLogs(ctx);
                    logsView.setText(getLogs(150000));
                }
            });
            Button clear = debugButton(ctx, "Clear");
            clear.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    clearLogs(ctx);
                    logsView.setText(getLogs(150000));
                }
            });
            addButton(ctx, row1, selftest);
            addButton(ctx, row1, export);
            addButton(ctx, row1, clear);
            root.addView(row1);

            LinearLayout row2 = new LinearLayout(ctx);
            row2.setOrientation(LinearLayout.HORIZONTAL);
            Button copy = debugButton(ctx, "Copy");
            copy.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    copyLogs(ctx);
                }
            });
            Button share = debugButton(ctx, "Share");
            share.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    shareLogs(ctx);
                }
            });
            Button close = debugButton(ctx, "Close");
            close.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });
            addButton(ctx, row2, copy);
            addButton(ctx, row2, share);
            addButton(ctx, row2, close);
            root.addView(row2);

            dialog.setContentView(root);
            dialog.setCanceledOnTouchOutside(true);
            final Runnable refresh = new Runnable() {
                @Override
                public void run() {
                    if (!dialog.isShowing()) {
                        return;
                    }
                    View child = scroll.getChildAt(0);
                    boolean atBottom = child == null
                            || scroll.getScrollY() + scroll.getHeight()
                            >= child.getHeight() - dp(ctx, 24);
                    logsView.setText(getLogs(150000));
                    if (atBottom) {
                        scroll.post(new Runnable() {
                            @Override
                            public void run() {
                                scroll.fullScroll(View.FOCUS_DOWN);
                            }
                        });
                    }
                    handler.postDelayed(this, 3000L);
                }
            };
            dialog.setOnDismissListener(
                    new android.content.DialogInterface.OnDismissListener() {
                        @Override
                        public void onDismiss(
                                android.content.DialogInterface d) {
                            handler.removeCallbacks(refresh);
                        }
                    });
            dialog.show();
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(COLOR_BG));
                window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
                WindowManager.LayoutParams lp = window.getAttributes();
                lp.width = (int) (ctx.getResources().getDisplayMetrics()
                        .widthPixels * 0.94f);
                lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
                lp.dimAmount = 0.7f;
                window.setAttributes(lp);
            }
            refresh.run();
        } catch (Throwable t) {
            logError("dialog", "show dialog failed", t);
            toast(context, "Unable to open debug logs");
        }
    }

    private static Button debugButton(Context context, String text) {
        Button button = new Button(context);
        button.setText(text);
        button.setAllCaps(false);
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        button.setTextColor(COLOR_ACCENT);
        button.setBackgroundColor(COLOR_PANEL);
        button.setPadding(dp(context, 4), dp(context, 2),
                dp(context, 4), dp(context, 2));
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
        return button;
    }

    private static void addButton(Context context, LinearLayout row,
            Button button) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(context, 2), dp(context, 2),
                dp(context, 2), dp(context, 2));
        row.addView(button, lp);
    }

    private static int dp(Context context, int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, value,
                context.getResources().getDisplayMetrics());
    }

    private static void toast(Context context, String message) {
        if (context == null) {
            return;
        }
        final Context ctx = context;
        final String msg = message;
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                try {
                    Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show();
                } catch (Throwable ignored) {
                }
            }
        });
    }

    private static String packageVersion(Context context) {
        try {
            PackageInfo info = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            return info.versionName + " (" + info.getLongVersionCode() + ")";
        } catch (Throwable t) {
            return "unknown";
        }
    }

    private static String now() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)
                .format(new Date());
    }

    private static String formatBytes(long bytes) {
        return String.format(Locale.US, "%.1fMB",
                bytes / (1024.0 * 1024.0));
    }

    private static final class CrashHandler
            implements Thread.UncaughtExceptionHandler {
        private final Thread.UncaughtExceptionHandler previous;

        CrashHandler(Thread.UncaughtExceptionHandler previous) {
            this.previous = previous;
        }

        @Override
        public void uncaughtException(Thread thread, Throwable throwable) {
            logError("fatal", "uncaught on " + thread.getName(), throwable);
            if (previous != null) {
                previous.uncaughtException(thread, throwable);
            }
        }
    }
}
