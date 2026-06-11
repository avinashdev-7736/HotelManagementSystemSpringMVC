package com.hotelmanagement.async;

import java.time.LocalDateTime;

public class ReportGenerationTask
        implements Runnable, ReportTask {

    private final String reportType;

    public ReportGenerationTask(
            String reportType) {

        this.reportType = reportType;
    }

    @Override
    public void run() {

        generateReport();
    }

    @Override
    public void generateReport() {

        try {

            System.out.println(
                    "Generating "
                            + reportType
                            + " Report..."
            );

            Thread.sleep(5000);

            System.out.println(
                    reportType
                            + " Report Generated at "
                            + LocalDateTime.now()
            );

        } catch (InterruptedException e) {

            Thread.currentThread()
                    .interrupt();
        }
    }
}