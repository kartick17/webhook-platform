package com.webhookplatform.util;

import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;

public class WebhookUrlValidator {

    public static void validate(String url) {
        URI uri = URI.create(url);

        if(!"https".equalsIgnoreCase(uri.getScheme())) {
            throw new IllegalArgumentException("Only HTTPS URLs are allowed");
        }

        if(uri.getHost() == null || uri.getUserInfo() != null) {
            throw new IllegalArgumentException("Invalid webhook url");
        }

        validateHost(uri.getHost());
    }

    private static void validateHost(String host) {
        try {
            InetAddress[] addresses = InetAddress.getAllByName(host);

            for (InetAddress address : addresses) {
                if (address.isAnyLocalAddress()
                        || address.isLoopbackAddress()
                        || address.isSiteLocalAddress()
                        || address.isLinkLocalAddress()
                        || address.isMulticastAddress()) {

                    throw new IllegalArgumentException(
                            "Internal network addresses are not allowed"
                    );
                }
            }
        }
        catch (UnknownHostException ex) {
            throw new IllegalArgumentException("Invalid hostname ", ex);
        }
    }
}
