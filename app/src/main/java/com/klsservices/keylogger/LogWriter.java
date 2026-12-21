package com.klsservices.keylogger;

import android.content.Context;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogWriter {

    private static final String TAG = "LogWriter";
    private static final String LOG_DIR = "KLLogs";

    public static void saveLog(Context context, String content) {
        try {
            File dir = new File(context.getExternalFilesDir(null), LOG_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String filename = new SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.FRANCE)
                    .format(new Date()) + "_log.txt";

            File logFile = new File(dir, filename);
            FileOutputStream fos = new FileOutputStream(logFile, true);

            // Write timestamp header
            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.FRANCE)
                    .format(new Date());
            fos.write(("\n=== " + timestamp + " ===\n").getBytes());
            fos.write(content.getBytes("UTF-8"));
            fos.write("\n".getBytes());
            fos.close();

            Log.d(TAG, "Log saved to: " + logFile.getAbsolutePath());

        } catch (Exception e) {
            Log.e(TAG, "Failed to save log", e);
        }
    }

    public static String getLogDirectory(Context context) {
        File dir = new File(context.getExternalFilesDir(null), LOG_DIR);
        return dir.getAbsolutePath();
    }
}