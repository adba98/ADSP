package org.adsp.patterns.behavioral.observer;

import org.adsp.utils.FileUtil;

import javax.swing.*;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

public class DepartmentSalesChart extends JFrame implements Observer {

  private final ReportManager reportManager;

  private String department = "";
  private boolean fromRefresh;

  public DepartmentSalesChart(ReportManager reportManager) {
    super("Observer Pattern - Example");
    this.reportManager = reportManager;

    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      SwingUtilities.updateComponentTreeUI(this);
    } catch (Exception ex) {
      System.out.println(ex);
    }

    setSize(500, 500);
    setVisible(true);
    reportManager.register(this);
  }

  @Override
  public void refreshData(Observable subject) {
    if (subject == reportManager) {
      department = reportManager.getDepartment().trim();
      clear();
      fromRefresh = true;
      repaint();
    }
  }

  public void clear() {
    Graphics g = getGraphics();
    Dimension d = getSize();
    Color c = getBackground();
    g.setColor(c);
    g.fillRect(0, 0, d.width, d.height);
    repaint();
  }

  @Override
  public void paint(Graphics g) {
    super.paint(g);
    plotMonths(g);

    if (fromRefresh) {
      int x = 100;
      int y = 100;
      int width;
      int height = 20;

      int[] totals = getYTDTotals(department);

      Calendar cal = Calendar.getInstance();
      cal.setTime(new Date());

      int month = cal.get(Calendar.MONTH) + 1;

      for (int i = 0; i < month; i++) {
        g.setColor(Color.BLUE);
        if (totals[i] > 0) {
          width = totals[i] / 50;
          g.fillRect(x, y, width, height);
          g.drawString("$" + totals[i], x + width + 5, y + 15);
        }
        y += 30;
      }

      fromRefresh = false;
    }
  }

  private void plotMonths(Graphics g) {
    if (department != null && !department.trim().isEmpty()) {
      g.drawString(department + " YTD Report", 150, 50);
    } else {
      g.drawString("YTD Report", 150, 50);
    }

    String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    int x = 50;
    int y = 115;

    for (String month : months) {
      g.setColor(Color.BLUE);
      g.drawString(month, x, y);
      y += 30;
    }
  }

  private int[] getYTDTotals(String department) {
    int[] totals = new int[12];
    for (int i = 0; i < 12; i++) {
      totals[i] = getMonthlyTotal(i + 1, department);
    }
    return totals;
  }

  private int getMonthlyTotal(int month, String department) {
    FileUtil fileUtil = new FileUtil();
    Vector<String> allRows = fileUtil.fileToVector("src/main/resources/Transactions.dat");
    int total = 0;
    String searchStr = department + "," + month + ",";

    for (String row : allRows) {
      if (row.contains(searchStr)) {
        StringTokenizer st = new StringTokenizer(row, ",");

        st.nextToken();
        st.nextToken();
        st.nextToken();
        st.nextToken();

        String amount = st.nextToken();
        total += Integer.parseInt(amount);
      }
    }

    return total;
  }
}