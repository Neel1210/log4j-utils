package in.org.nnm.log4j2.utils;

import org.apache.logging.log4j.core.Core;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.appender.rewrite.RewritePolicy;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.config.plugins.PluginElement;
import org.apache.logging.log4j.core.config.plugins.PluginFactory;
import org.apache.logging.log4j.core.impl.Log4jLogEvent;
import org.apache.logging.log4j.core.pattern.RegexReplacement;
import org.apache.logging.log4j.message.SimpleMessage;

@Plugin(
        name = "MessageRewritePolicy",
        category = Core.CATEGORY_NAME,
        elementType = "rewritePolicy",
        printObject = true
)
public class MessageRewritePolicy implements RewritePolicy {
    private final RegexReplacement[] replace;

    private MessageRewritePolicy(final RegexReplacement[] replace) {
        this.replace = replace;
    }

    @PluginFactory
    public static MessageRewritePolicy createPlugin(@PluginElement("Replace") final RegexReplacement[] replace) {
        return new MessageRewritePolicy(replace);
    }

    @Override
    public LogEvent rewrite(final LogEvent event) {
        String message = event.getMessage().getFormattedMessage();
        for (RegexReplacement r : replace) {
            message = r.format(message);
        }
        return new Log4jLogEvent.Builder(event)
                .setMessage(new SimpleMessage(message))
                .build();
    }
}