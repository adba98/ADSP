package org.adsp.patterns.behavioral.observer;

import org.adsp.utils.FileUtil;

import javax.swing.*;
import java.awt.*;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

public class DepartmentMonthlyReport extends JFrame implements Observer {

  private final JLabel lblTransactions;
  private final JTextArea taTransactions;
  private final ReportManager reportManager;

  public DepartmentMonthlyReport(ReportManager reportManager) {
    super("Observer Pattern - Example");
    this.reportManager = reportManager;
    JPanel panel = new JPanel();

    taTransactions = new JTextArea(5, 40);
    taTransactions.setFont(new Font("Serif", Font.PLAIN, 14));
    taTransactions.setLineWrap(true);
    taTransactions.setWrapStyleWord(true);

    lblTransactions = new JLabel("Current Month Transactions");

    panel.add(lblTransactions);
    panel.add(taTransactions);
    Container contentPane = getContentPane();
    contentPane.add(panel, BorderLayout.CENTER);

    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      SwingUtilities.updateComponentTreeUI(this);
    } catch (Exception ex) {
      System.out.println(ex);
    }

    setSize(400, 300);
    setVisible(true);
    reportManager.register(this);
  }

  @Override
  public void refreshData(Observable subject) {

    if (subject == reportManager) {
      String department = reportManager.getDepartment();
      lblTransactions.setText("Current Month Transactions - " + department);
      Vector<String> transactions = getCurrentMonthTransactions(department);
      StringBuilder content = new StringBuilder();
      for (String transaction : transactions) {
        content.append(transaction).append('\n');
      }
      taTransactions.setText(content.toString());
    }
  }

  private Vector<String> getCurrentMonthTransactions(String department) {
    Vector<String> transactions = new Vector<>();
    FileUtil fileUtil = new FileUtil();
    Vector<String> allRows = fileUtil.fileToVector("src/main/resources/Transactions.dat");
    Calendar calendar = Calendar.getInstance();
    calendar.setTime(new Date());
    int month = calendar.get(Calendar.MONTH) + 1;
    String searchStr = department + "," + month + ",";
    int index = 1;

    for (String row : allRows) {
      if (row.contains(searchStr)) {
        StringTokenizer st = new StringTokenizer(row, ",");
        st.nextToken();

        String transaction =
          " " + index + ". "
            + st.nextToken()
            + "/"
            + st.nextToken()
            + "~~~"
            + st.nextToken()
            + " Items"
            + "~~~"
            + st.nextToken()
            + " Dollars";

        transactions.add(transaction);
        index++;
      }
    }

    return transactions;
  }
}