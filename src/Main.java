import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main extends JFrame
{
    private JButton loadData;
    private JButton saveData;
    private JTextArea results;
    private JLabel yearsProcessedLabel;

    public Main()
    {
        setTitle("Product Sales Application");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,350);
        setLayout(new BorderLayout());
        setVisible(true);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Create buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");

        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);

        // Create text area
        results = new JTextArea(15, 40);
        results.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(results);

        // Create results panel
        JPanel resultsPanel = new JPanel(new GridLayout(0, 2, 5, 5));

        // Years processed label
        yearsProcessedLabel = new JLabel("Years Processed: 0");


        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(resultsPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
        add(yearsProcessedLabel, BorderLayout.SOUTH);


        JMenuBar menuBar = new JMenuBar();
       JMenu fileMenu = new JMenu("File");
       JMenuItem exit = new JMenuItem("Exit");

       exit.addActionListener(e ->
               System.exit(0));
       fileMenu.add(exit);

       JMenu toolsMenu = new JMenu("Tools");
       JMenuItem loadMenuItem = new JMenuItem("Load Product Data");
       JMenuItem saveMenuItem = new JMenuItem("Save Product Data");
       JMenuItem clearMenuItem = new JMenuItem("Clear");

        clearMenuItem.addActionListener(e ->
                {
                    results.setText("");
                    yearsProcessedLabel.setText("Years Processed: 0");
                });

        toolsMenu.add(loadMenuItem);
        toolsMenu.add(saveMenuItem);
        toolsMenu.add(clearMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);

        setJMenuBar(menuBar);




        loadData.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {

            }
        });

        saveData.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
                    ProductSales productSales = new ProductSales();
                    writer.write("DATA LOG\n\n");
                    writer.write("Total Sales: " + productSales.getTotalSales() + "\n");
                    writer.write("Average Sales: " + String.format("%.2f", productSales.getAverageSales()) + "\n");
                    writer.write("Sales Over Limit: " + productSales.getSalesOverLimit() + "\n");
                    writer.write("Sales Under Limit: " + productSales.getSalesUnderLimit() + "\n");

                    JOptionPane.showMessageDialog(null, "Data saved successfully to data.txt",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving file: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


    }
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}