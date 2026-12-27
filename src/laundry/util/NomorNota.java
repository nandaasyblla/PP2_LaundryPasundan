// util/NomorNota.java
package laundry.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class NomorNota {
    private NomorNota() { }

    public static String baru() {
        return "LP-" + LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
    }
}