package com.acme.tax.batch;

import com.acme.tax.invoice.InvoiceService;

public class InvoiceBatchJob {
    private final InvoiceService invoiceService;

    public InvoiceBatchJob(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    public int generateBatchInvoice(String region, int subtotalCents) {
        return invoiceService.generateInvoiceTotal(region, subtotalCents);
    }
}
