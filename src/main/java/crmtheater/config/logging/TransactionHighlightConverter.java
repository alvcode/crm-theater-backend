package crmtheater.config.logging;

import ch.qos.logback.classic.pattern.ClassicConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;
import org.springframework.boot.ansi.AnsiColor;
import org.springframework.boot.ansi.AnsiOutput;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TransactionHighlightConverter extends ClassicConverter {

    private static final Pattern BEGIN = Pattern.compile("(?i)Creating new transaction");
    private static final Pattern COMMIT = Pattern.compile("(?i)Initiating transaction commit");
    private static final Pattern ROLLBACK = Pattern.compile("(?i)Initiating transaction rollback");

    @Override
    public String convert(ILoggingEvent event) {
        String message = event.getFormattedMessage();
        message = highlight(message, BEGIN, AnsiColor.CYAN);
        message = highlight(message, COMMIT, AnsiColor.GREEN);
        message = highlight(message, ROLLBACK, AnsiColor.RED);
        return message;
    }

    private String highlight(String text, Pattern pattern, AnsiColor color) {
        Matcher matcher = pattern.matcher(text);
        if (!matcher.find()) {
            return text;
        }
        return matcher.replaceAll(
                result -> Matcher.quoteReplacement(
                        AnsiOutput.toString(color, result.group(), AnsiColor.DEFAULT)
                )
        );
    }
}
