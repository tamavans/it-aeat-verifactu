package es.gossan.it.aeat.verifactu.format;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTimeFormat {

    private DateTimeFormat() {
        // Constructor privado para evitar instanciación
    }

    private static final String PATTERN = "yyyy-MM-dd'T'HH:mm:ssXXX";

    public static String format(Date date) {
        if (date == null) {
            return null;
        }

        return new SimpleDateFormat(PATTERN).format(date);
    }

    public static Date parse(String value) throws ParseException {
        if (value == null) {
            return null;
        }

        return new SimpleDateFormat(PATTERN).parse(value);
    }
}