package org.adsp;

import org.adsp.patterns.behavioral.observer.DepartmentMonthlyReport;
import org.adsp.patterns.behavioral.observer.ReportManager;
import org.adsp.patterns.behavioral.observer.DepartmentSalesChart;

public class Main {

  public static void main(String[] args) throws Exception {
    ReportManager objSubject = new ReportManager();
    new DepartmentMonthlyReport(objSubject);
    new DepartmentSalesChart(objSubject);
  }
}
