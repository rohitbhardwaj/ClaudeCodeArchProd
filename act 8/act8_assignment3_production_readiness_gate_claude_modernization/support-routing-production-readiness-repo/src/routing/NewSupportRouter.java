package com.enterprise.support.routing;

import com.enterprise.support.policy.RoutingPolicy;

public class NewSupportRouter {
    private final RoutingPolicy routingPolicy;

    public NewSupportRouter(RoutingPolicy routingPolicy) {
        this.routingPolicy = routingPolicy;
    }

    public String route(String reasonCode, boolean enterpriseCustomer) {
        return routingPolicy.route(reasonCode, enterpriseCustomer);
    }
}
