package net.nimbus.note.app;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import j0.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import q0.k;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class NotificationClient extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f552a = r.e("shell-runtime", "debug-install");

    public final File a(Uri uri) throws IOException {
        File cacheDir;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() < 2) {
            return null;
        }
        if (pathSegments.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        if (!f552a.contains(pathSegments.get(0)) || (cacheDir = context.getCacheDir()) == null) {
            return null;
        }
        Iterator<T> it = pathSegments.iterator();
        File file = cacheDir;
        while (it.hasNext()) {
            file = new File(file, (String) it.next());
        }
        String str = cacheDir.getCanonicalPath() + File.separator;
        String canonicalPath = file.getCanonicalPath();
        canonicalPath.getClass();
        if (canonicalPath.startsWith(str) && file.isFile()) {
            return file;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) throws IOException {
        String name;
        uri.getClass();
        File fileA = a(uri);
        if (fileA == null || (name = fileA.getName()) == null || !k.k0(name, ".apk")) {
            return null;
        }
        return "application/vnd.android.package-archive";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws IOException {
        uri.getClass();
        str.getClass();
        if (!str.equals("r")) {
            throw new FileNotFoundException("只允许读取：".concat(str));
        }
        File fileA = a(uri);
        if (fileA != null) {
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(fileA, 268435456);
            parcelFileDescriptorOpen.getClass();
            return parcelFileDescriptorOpen;
        }
        throw new FileNotFoundException("无法解析 URI：" + uri);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws IOException {
        uri.getClass();
        File fileA = a(uri);
        if (fileA == null) {
            return null;
        }
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size"};
        }
        int length = strArr.length;
        Object[] objArr = new Object[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = strArr[i2];
            objArr[i2] = g.a(str3, "_display_name") ? fileA.getName() : g.a(str3, "_size") ? Long.valueOf(fileA.length()) : null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }
}
