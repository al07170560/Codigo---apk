package com.reactnativecommunity.asyncstorage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public class AsyncStorageExpoMigration {
    static final String LOG_TAG = "AsyncStorageExpoMigration";

    public static void migrate(Context context) throws Throwable {
        if (isAsyncStorageDatabaseCreated(context)) {
            return;
        }
        ArrayList<File> expoDatabases = getExpoDatabases(context);
        File expoDatabase = getLastModifiedFile(expoDatabases);
        if (expoDatabase == null) {
            Log.v(LOG_TAG, "No scoped database found");
            return;
        }
        try {
            ReactDatabaseSupplier.getInstance(context).get();
            copyFile(new FileInputStream(expoDatabase), new FileOutputStream(context.getDatabasePath(ReactDatabaseSupplier.DATABASE_NAME)));
            Log.v(LOG_TAG, "Migrated most recently modified database " + expoDatabase.getName() + " to RKStorage");
            try {
                for (File file : expoDatabases) {
                    if (file.delete()) {
                        Log.v(LOG_TAG, "Deleted scoped database " + file.getName());
                    } else {
                        Log.v(LOG_TAG, "Failed to delete scoped database " + file.getName());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            Log.v(LOG_TAG, "Completed the scoped AsyncStorage migration");
        } catch (Exception e2) {
            Log.v(LOG_TAG, "Failed to migrate scoped database " + expoDatabase.getName());
            e2.printStackTrace();
        }
    }

    private static boolean isAsyncStorageDatabaseCreated(Context context) {
        return context.getDatabasePath(ReactDatabaseSupplier.DATABASE_NAME).exists();
    }

    private static ArrayList<File> getExpoDatabases(Context context) {
        ArrayList<File> scopedDatabases = new ArrayList<>();
        try {
            File databaseDirectory = context.getDatabasePath("noop").getParentFile();
            File[] directoryListing = databaseDirectory.listFiles();
            if (directoryListing != null) {
                for (File child : directoryListing) {
                    if (child.getName().startsWith("RKStorage-scoped-experience-") && !child.getName().endsWith("-journal")) {
                        scopedDatabases.add(child);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return scopedDatabases;
    }

    private static File getLastModifiedFile(ArrayList<File> files) {
        if (files.size() == 0) {
            return null;
        }
        long lastMod = -1;
        File lastModFile = null;
        for (File child : files) {
            long modTime = getLastModifiedTimeInMillis(child);
            if (modTime > lastMod) {
                lastMod = modTime;
                lastModFile = child;
            }
        }
        if (lastModFile != null) {
            return lastModFile;
        }
        return files.get(0);
    }

    private static long getLastModifiedTimeInMillis(File file) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return getLastModifiedTimeFromBasicFileAttrs(file);
            }
            return file.lastModified();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    private static long getLastModifiedTimeFromBasicFileAttrs(File file) {
        try {
            return Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]).creationTime().toMillis();
        } catch (Exception e) {
            return -1L;
        }
    }

    private static void copyFile(FileInputStream fromFile, FileOutputStream toFile) throws Throwable {
        FileChannel fromChannel = null;
        FileChannel toChannel = null;
        try {
            FileChannel fromChannel2 = fromFile.getChannel();
            try {
                FileChannel toChannel2 = toFile.getChannel();
                try {
                    fromChannel2.transferTo(0L, fromChannel2.size(), toChannel2);
                    if (fromChannel2 != null) {
                        try {
                            fromChannel2.close();
                        } finally {
                            if (toChannel2 != null) {
                                toChannel2.close();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fromChannel = fromChannel2;
                    toChannel = toChannel2;
                    if (fromChannel != null) {
                        try {
                            fromChannel.close();
                        } finally {
                            if (toChannel != null) {
                                toChannel.close();
                            }
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fromChannel = fromChannel2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
