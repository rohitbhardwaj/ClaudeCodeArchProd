package com.acme.tax.reporting;

import com.acme.tax.pricing.TaxPolicy;

public class TaxReportingExport {
    private final TaxPolicy taxPolicy;

    public TaxReportingExport(TaxPolicy taxPolicy) {
        this.taxPolicy = taxPolicy;
    }

    public String exportLine(String region, int subtotalCents) {
        return region + "," + taxPolicy.taxCents(region, subtotalCents);
    }
}
