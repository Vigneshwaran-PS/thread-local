package com.threadlocal.learning.payment.decorator;

import org.slf4j.MDC;
import org.springframework.core.task.TaskDecorator;

import java.util.Map;

public class PaymentDecorator implements TaskDecorator {

        @Override
        public Runnable decorate(Runnable runnable) {

            Map<String, String> parentContext = MDC.getCopyOfContextMap();

            return () -> {
                Map<String, String> previousContext = MDC.getCopyOfContextMap();

                try {
                    MDC.setContextMap(parentContext);
                    runnable.run();
                } finally {
                    if (previousContext != null) {
                        MDC.setContextMap(previousContext);
                    } else {
                        MDC.clear();
                    }
                }
            };
        }
}
