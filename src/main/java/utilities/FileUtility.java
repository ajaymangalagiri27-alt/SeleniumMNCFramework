package utilities;

import java.io.File;

public class FileUtility {

    public static boolean
    isFileDownloaded(String path) {

        File file =
                new File(path);

        return file.exists();
    }
}